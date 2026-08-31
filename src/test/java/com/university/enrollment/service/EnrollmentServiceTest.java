package com.university.enrollment.service;

import com.university.enrollment.dao.CourseDAO;
import com.university.enrollment.dao.EnrollmentDAO;
import com.university.enrollment.dao.InMemoryDatabase;
import com.university.enrollment.dao.StudentDAO;
import com.university.enrollment.model.Course;
import com.university.enrollment.model.Enrollment;
import com.university.enrollment.model.Student;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit & Integration tests for university enrollment business rules.
 */
class EnrollmentServiceTest {

    private EnrollmentService enrollmentService;
    private CourseDAO courseDAO;
    private StudentDAO studentDAO;
    private EnrollmentDAO enrollmentDAO;

    @BeforeEach
    void setUp() {
        // Reset database seed state before each test
        InMemoryDatabase.getInstance().initSeedData();
        
        courseDAO = new CourseDAO();
        studentDAO = new StudentDAO();
        enrollmentDAO = new EnrollmentDAO();
        enrollmentService = new EnrollmentService(courseDAO, studentDAO, enrollmentDAO);
    }

    @Test
    @DisplayName("Should successfully enroll a student into an available course")
    void testSuccessfulEnrollment() {
        // Find a student not yet in Math 201 (courseId = 4)
        Student student = studentDAO.findByStudentId("STU-2024-001").orElseThrow();
        Course course = courseDAO.findById(4L).orElseThrow();

        int initialCount = course.getEnrolledCount();
        int initialSeats = course.getAvailableSeats();

        Enrollment enrollment = enrollmentService.enrollStudent(student.getId(), course.getId());

        assertNotNull(enrollment);
        assertNotNull(enrollment.getId());
        assertEquals("STU-2024-001", enrollment.getStudentIdCode());
        assertEquals("MATH201", enrollment.getCourseCode());

        // Verify course capacity updated
        Course updatedCourse = courseDAO.findById(4L).orElseThrow();
        assertEquals(initialCount + 1, updatedCourse.getEnrolledCount());
        assertEquals(initialSeats - 1, updatedCourse.getAvailableSeats());
    }

    @Test
    @DisplayName("Should reject duplicate enrollment in the same course")
    void testDuplicateEnrollmentPrevention() {
        // Alice (STU-2024-001) is seeded in CS101 (courseId = 1)
        Student student = studentDAO.findByStudentId("STU-2024-001").orElseThrow();
        Course course = courseDAO.findById(1L).orElseThrow();

        IllegalStateException exception = assertThrows(IllegalStateException.class, () -> {
            enrollmentService.enrollStudent(student.getId(), course.getId());
        });

        assertTrue(exception.getMessage().contains("already enrolled"));
    }

    @Test
    @DisplayName("Should reject enrollment when course capacity is reached")
    void testCapacityEnforcement() {
        // Create a full course with capacity 1
        Course microCourse = new Course(null, "TEST999", "Specialized Seminar", "Computer Science", "Dr. Test", 1, 1, "Testing");
        Course savedCourse = courseDAO.save(microCourse);

        Student s1 = studentDAO.findByStudentId("STU-2024-001").orElseThrow();
        Student s2 = studentDAO.findByStudentId("STU-2024-002").orElseThrow();

        // First student enrolls -> success
        enrollmentService.enrollStudent(s1.getId(), savedCourse.getId());
        assertTrue(savedCourse.isFull());

        // Second student enrolls -> must fail
        IllegalStateException exception = assertThrows(IllegalStateException.class, () -> {
            enrollmentService.enrollStudent(s2.getId(), savedCourse.getId());
        });

        assertTrue(exception.getMessage().contains("maximum capacity"));
    }

    @Test
    @DisplayName("Should successfully drop an enrollment and restore course seat")
    void testDropEnrollment() {
        Student student = studentDAO.findByStudentId("STU-2024-002").orElseThrow();
        Course course = courseDAO.findById(1L).orElseThrow(); // CS101

        int initialCount = course.getEnrolledCount();
        Enrollment enrollment = enrollmentDAO.findByStudentId(student.getId()).stream()
                .filter(e -> e.getCourseId().equals(course.getId()))
                .findFirst()
                .orElseThrow();

        boolean dropped = enrollmentService.dropEnrollment(enrollment.getId());
        assertTrue(dropped);

        // Verify course seat count decremented
        Course updatedCourse = courseDAO.findById(course.getId()).orElseThrow();
        assertEquals(initialCount - 1, updatedCourse.getEnrolledCount());

        // Verify enrollment is removed
        assertFalse(enrollmentDAO.isAlreadyEnrolled(student.getId(), course.getId()));
    }

    @Test
    @DisplayName("Should register a new student with validation")
    void testRegisterStudent() {
        Student newStudent = new Student(null, "STU-2024-999", "Grace Hopper", "grace.hopper@navy.mil", "Computer Science", 1);
        Student registered = enrollmentService.registerStudent(newStudent);

        assertNotNull(registered.getId());
        assertEquals("Grace Hopper", registered.getFullName());

        Optional<Student> found = studentDAO.findByStudentId("STU-2024-999");
        assertTrue(found.isPresent());
    }

    @Test
    @DisplayName("Should reject student registration with duplicate ID")
    void testDuplicateStudentIdRejection() {
        Student duplicate = new Student(null, "STU-2024-001", "Imposter Alice", "different@univ.edu", "Physics", 2);

        IllegalStateException exception = assertThrows(IllegalStateException.class, () -> {
            enrollmentService.registerStudent(duplicate);
        });

        assertTrue(exception.getMessage().contains("already registered"));
    }

    @Test
    @DisplayName("Should delete a student and automatically remove all course enrollments")
    void testDeleteStudentWithCascade() {
        Student student = studentDAO.findByStudentId("STU-2024-001").orElseThrow();
        Long studentId = student.getId();

        int enrollmentsCount = enrollmentDAO.findByStudentId(studentId).size();
        assertTrue(enrollmentsCount > 0);

        boolean deleted = enrollmentService.deleteStudent(studentId);
        assertTrue(deleted);

        // Student should not exist
        assertTrue(studentDAO.findById(studentId).isEmpty());

        // Enrollments should be wiped
        assertTrue(enrollmentDAO.findByStudentId(studentId).isEmpty());
    }

    @Test
    @DisplayName("Should calculate correct dashboard KPIs and distributions")
    void testDashboardStats() {
        Map<String, Object> stats = enrollmentService.getDashboardStats();

        assertNotNull(stats);
        assertTrue((int) stats.get("totalCourses") > 0);
        assertTrue((int) stats.get("totalStudents") > 0);
        assertTrue((int) stats.get("totalEnrollments") > 0);
        assertTrue((double) stats.get("utilizationPercentage") > 0);
    }
}
