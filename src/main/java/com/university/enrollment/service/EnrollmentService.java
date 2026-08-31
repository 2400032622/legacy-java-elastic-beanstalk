package com.university.enrollment.service;

import com.university.enrollment.dao.CourseDAO;
import com.university.enrollment.dao.EnrollmentDAO;
import com.university.enrollment.dao.StudentDAO;
import com.university.enrollment.model.Course;
import com.university.enrollment.model.Enrollment;
import com.university.enrollment.model.Student;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Service layer encapsulating university enrollment business logic,
 * validation rules, and statistical aggregations.
 */
public class EnrollmentService {

    private final CourseDAO courseDAO;
    private final StudentDAO studentDAO;
    private final EnrollmentDAO enrollmentDAO;

    public EnrollmentService() {
        this.courseDAO = new CourseDAO();
        this.studentDAO = new StudentDAO();
        this.enrollmentDAO = new EnrollmentDAO();
    }

    // Constructor injection for unit testing
    public EnrollmentService(CourseDAO courseDAO, StudentDAO studentDAO, EnrollmentDAO enrollmentDAO) {
        this.courseDAO = courseDAO;
        this.studentDAO = studentDAO;
        this.enrollmentDAO = enrollmentDAO;
    }

    /**
     * Enrolls a student in a course after checking capacity and duplicate prevention rules.
     */
    public synchronized Enrollment enrollStudent(Long studentId, Long courseId) {
        if (studentId == null || courseId == null) {
            throw new IllegalArgumentException("Student ID and Course ID must not be null.");
        }

        Student student = studentDAO.findById(studentId)
                .orElseThrow(() -> new IllegalArgumentException("Student with ID " + studentId + " not found."));

        Course course = courseDAO.findById(courseId)
                .orElseThrow(() -> new IllegalArgumentException("Course with ID " + courseId + " not found."));

        if (enrollmentDAO.isAlreadyEnrolled(studentId, courseId)) {
            throw new IllegalStateException("Student " + student.getFullName() + 
                    " is already enrolled in " + course.getCode() + " - " + course.getTitle());
        }

        if (course.isFull()) {
            throw new IllegalStateException("Course " + course.getCode() + 
                    " has reached maximum capacity (" + course.getCapacity() + " seats).");
        }

        Enrollment enrollment = new Enrollment(
                null,
                student.getId(),
                course.getId(),
                student.getStudentId(),
                student.getFullName(),
                course.getCode(),
                course.getTitle()
        );

        Enrollment saved = enrollmentDAO.save(enrollment);

        // Increment course enrolled count
        course.setEnrolledCount(course.getEnrolledCount() + 1);
        courseDAO.update(course);

        return saved;
    }

    /**
     * Drops an enrollment and updates course seat availability.
     */
    public synchronized boolean dropEnrollment(Long enrollmentId) {
        if (enrollmentId == null) return false;

        Optional<Enrollment> enrollmentOpt = enrollmentDAO.findById(enrollmentId);
        if (enrollmentOpt.isEmpty()) {
            return false;
        }

        Enrollment enrollment = enrollmentOpt.get();
        Optional<Course> courseOpt = courseDAO.findById(enrollment.getCourseId());
        
        if (courseOpt.isPresent()) {
            Course course = courseOpt.get();
            course.setEnrolledCount(Math.max(0, course.getEnrolledCount() - 1));
            courseDAO.update(course);
        }

        return enrollmentDAO.delete(enrollmentId);
    }

    /**
     * Registers a new student after validating unique constraints.
     */
    public synchronized Student registerStudent(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Student object cannot be null.");
        }
        if (student.getFullName() == null || student.getFullName().trim().isEmpty()) {
            throw new IllegalArgumentException("Student full name is required.");
        }
        if (student.getStudentId() == null || student.getStudentId().trim().isEmpty()) {
            throw new IllegalArgumentException("Student ID code is required.");
        }
        if (student.getEmail() == null || student.getEmail().trim().isEmpty() || !student.getEmail().contains("@")) {
            throw new IllegalArgumentException("Valid student email is required.");
        }

        if (studentDAO.findByStudentId(student.getStudentId()).isPresent()) {
            throw new IllegalStateException("Student ID code '" + student.getStudentId() + "' is already registered.");
        }

        if (studentDAO.findByEmail(student.getEmail()).isPresent()) {
            throw new IllegalStateException("Email '" + student.getEmail() + "' is already in use by another student.");
        }

        return studentDAO.save(student);
    }

    /**
     * Deletes a student, freeing up seats in all courses they were enrolled in.
     */
    public synchronized boolean deleteStudent(Long studentId) {
        if (studentId == null) return false;

        List<Enrollment> studentEnrollments = enrollmentDAO.findByStudentId(studentId);
        for (Enrollment e : studentEnrollments) {
            Optional<Course> courseOpt = courseDAO.findById(e.getCourseId());
            if (courseOpt.isPresent()) {
                Course c = courseOpt.get();
                c.setEnrolledCount(Math.max(0, c.getEnrolledCount() - 1));
                courseDAO.update(c);
            }
        }

        enrollmentDAO.deleteByStudentId(studentId);
        return studentDAO.delete(studentId);
    }

    /**
     * Aggregates statistical metrics for the dashboard view.
     */
    public Map<String, Object> getDashboardStats() {
        Map<String, Object> stats = new HashMap<>();

        List<Course> courses = courseDAO.findAll();
        List<Student> students = studentDAO.findAll();
        List<Enrollment> enrollments = enrollmentDAO.findAll();

        int totalCourses = courses.size();
        int totalStudents = students.size();
        int totalEnrollments = enrollments.size();
        int totalCapacity = courses.stream().mapToInt(Course::getCapacity).sum();
        int totalEnrolledSeats = courses.stream().mapToInt(Course::getEnrolledCount).sum();

        double utilizationPercentage = totalCapacity > 0 
                ? ((double) totalEnrolledSeats / totalCapacity) * 100.0 
                : 0.0;

        // Department distributions
        Map<String, Long> coursesByDept = courses.stream()
                .collect(Collectors.groupingBy(Course::getDepartment, Collectors.counting()));

        Map<String, Long> studentsByDept = students.stream()
                .collect(Collectors.groupingBy(Student::getDepartment, Collectors.counting()));

        // Most popular courses
        List<Course> topCourses = courses.stream()
                .sorted(Comparator.comparing(Course::getEnrolledCount).reversed())
                .limit(5)
                .collect(Collectors.toList());

        stats.put("totalCourses", totalCourses);
        stats.put("totalStudents", totalStudents);
        stats.put("totalEnrollments", totalEnrollments);
        stats.put("totalCapacity", totalCapacity);
        stats.put("totalEnrolledSeats", totalEnrolledSeats);
        stats.put("utilizationPercentage", Math.round(utilizationPercentage * 10.0) / 10.0);
        stats.put("coursesByDept", coursesByDept);
        stats.put("studentsByDept", studentsByDept);
        stats.put("topCourses", topCourses);

        return stats;
    }

    public CourseDAO getCourseDAO() {
        return courseDAO;
    }

    public StudentDAO getStudentDAO() {
        return studentDAO;
    }

    public EnrollmentDAO getEnrollmentDAO() {
        return enrollmentDAO;
    }
}
