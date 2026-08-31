package com.university.enrollment.dao;

import com.university.enrollment.model.Course;
import com.university.enrollment.model.Enrollment;
import com.university.enrollment.model.Student;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Thread-safe In-Memory Database store with realistic seed data.
 * Ideal for running self-contained on AWS Elastic Beanstalk without requiring an external database setup.
 */
public class InMemoryDatabase {

    private static final InMemoryDatabase INSTANCE = new InMemoryDatabase();

    private final Map<Long, Course> courses = new ConcurrentHashMap<>();
    private final Map<Long, Student> students = new ConcurrentHashMap<>();
    private final Map<Long, Enrollment> enrollments = new ConcurrentHashMap<>();

    private final AtomicLong courseIdCounter = new AtomicLong(100);
    private final AtomicLong studentIdCounter = new AtomicLong(200);
    private final AtomicLong enrollmentIdCounter = new AtomicLong(500);

    private InMemoryDatabase() {
        initSeedData();
    }

    public static InMemoryDatabase getInstance() {
        return INSTANCE;
    }

    public Map<Long, Course> getCourses() {
        return courses;
    }

    public Map<Long, Student> getStudents() {
        return students;
    }

    public Map<Long, Enrollment> getEnrollments() {
        return enrollments;
    }

    public long nextCourseId() {
        return courseIdCounter.incrementAndGet();
    }

    public long nextStudentId() {
        return studentIdCounter.incrementAndGet();
    }

    public long nextEnrollmentId() {
        return enrollmentIdCounter.incrementAndGet();
    }

    /**
     * Initializes realistic seed data for university courses, students, and enrollments.
     */
    public synchronized void initSeedData() {
        courses.clear();
        students.clear();
        enrollments.clear();

        // 1. Seed Courses
        addSeedCourse(new Course(1L, "CS101", "Introduction to Computer Science", "Computer Science", "Dr. Alan Turing", 4, 30, "Foundational principles of algorithms, problem solving, and programming concepts."));
        addSeedCourse(new Course(2L, "CS301", "Data Structures & Algorithms", "Computer Science", "Prof. Donald Knuth", 4, 25, "Abstract data types, trees, graphs, sorting, complexity analysis, and optimization."));
        addSeedCourse(new Course(3L, "CS450", "Cloud Computing & AWS Architecture", "Computer Science", "Dr. Werner Vogels", 3, 20, "Virtualization, distributed systems, Elastic Beanstalk, IAM, and cloud native architectures."));
        addSeedCourse(new Course(4L, "MATH201", "Linear Algebra & Applications", "Mathematics", "Dr. Gilbert Strang", 3, 35, "Vector spaces, matrices, eigenvalues, singular value decomposition, and computational applications."));
        addSeedCourse(new Course(5L, "MATH305", "Probability & Applied Statistics", "Mathematics", "Dr. John Venn", 3, 30, "Random variables, probability distributions, hypothesis testing, and regression analysis."));
        addSeedCourse(new Course(6L, "PHYS101", "Classical Mechanics & Thermodynamics", "Physics", "Dr. Richard Feynman", 4, 25, "Newtonian mechanics, work-energy theorem, gravitation, and laws of thermodynamics."));
        addSeedCourse(new Course(7L, "BUS210", "Principles of Management & Leadership", "Business", "Prof. Peter Drucker", 3, 40, "Organizational behavior, strategic planning, team management, and business communication."));
        addSeedCourse(new Course(8L, "CYBER320", "Network Security & Cryptography", "Computer Science", "Dr. Bruce Schneier", 3, 15, "Symmetric/asymmetric encryption, PKI, firewall design, network defense, and threat modeling."));

        // 2. Seed Students
        Student s1 = new Student(1L, "STU-2024-001", "Alice Johnson", "alice.johnson@university.edu", "Computer Science", 3);
        Student s2 = new Student(2L, "STU-2024-002", "Bob Smith", "bob.smith@university.edu", "Computer Science", 2);
        Student s3 = new Student(3L, "STU-2024-003", "Catherine Davis", "catherine.davis@university.edu", "Mathematics", 4);
        Student s4 = new Student(4L, "STU-2024-004", "David Miller", "david.miller@university.edu", "Physics", 1);
        Student s5 = new Student(5L, "STU-2024-005", "Elena Rodriguez", "elena.rodriguez@university.edu", "Business", 2);
        Student s6 = new Student(6L, "STU-2024-006", "Franklin Zhao", "franklin.zhao@university.edu", "Computer Science", 4);

        addSeedStudent(s1);
        addSeedStudent(s2);
        addSeedStudent(s3);
        addSeedStudent(s4);
        addSeedStudent(s5);
        addSeedStudent(s6);

        // 3. Seed Initial Enrollments
        enrollStudent(s1, courses.get(1L)); // Alice in CS101
        enrollStudent(s1, courses.get(3L)); // Alice in CS450 (Cloud Computing)
        enrollStudent(s2, courses.get(1L)); // Bob in CS101
        enrollStudent(s2, courses.get(2L)); // Bob in CS301
        enrollStudent(s3, courses.get(4L)); // Catherine in MATH201
        enrollStudent(s3, courses.get(5L)); // Catherine in MATH305
        enrollStudent(s4, courses.get(6L)); // David in PHYS101
        enrollStudent(s5, courses.get(7L)); // Elena in BUS210
        enrollStudent(s6, courses.get(3L)); // Franklin in CS450
        enrollStudent(s6, courses.get(8L)); // Franklin in CYBER320
    }

    private void addSeedCourse(Course course) {
        courses.put(course.getId(), course);
    }

    private void addSeedStudent(Student student) {
        students.put(student.getId(), student);
    }

    private void enrollStudent(Student s, Course c) {
        if (s == null || c == null) return;
        long eid = nextEnrollmentId();
        Enrollment e = new Enrollment(eid, s.getId(), c.getId(), s.getStudentId(), s.getFullName(), c.getCode(), c.getTitle());
        enrollments.put(eid, e);
        c.setEnrolledCount(c.getEnrolledCount() + 1);
    }
}
