package com.university.enrollment.dao;

import com.university.enrollment.model.Student;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class StudentDAOTest {

    private StudentDAO studentDAO;

    @BeforeEach
    void setUp() {
        InMemoryDatabase.getInstance().initSeedData();
        studentDAO = new StudentDAO();
    }

    @Test
    @DisplayName("Should find all seeded students")
    void testFindAll() {
        List<Student> students = studentDAO.findAll();
        assertFalse(students.isEmpty());
        assertTrue(students.size() >= 6);
    }

    @Test
    @DisplayName("Should find student by student ID code")
    void testFindByStudentId() {
        Optional<Student> student = studentDAO.findByStudentId("STU-2024-001");
        assertTrue(student.isPresent());
        assertEquals("Alice Johnson", student.get().getFullName());
    }

    @Test
    @DisplayName("Should search students by partial name or email")
    void testSearch() {
        List<Student> results = studentDAO.search("smith");
        assertEquals(1, results.size());
        assertEquals("Bob Smith", results.get(0).getFullName());
    }
}
