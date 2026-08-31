package com.university.enrollment.dao;

import com.university.enrollment.model.Course;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class CourseDAOTest {

    private CourseDAO courseDAO;

    @BeforeEach
    void setUp() {
        InMemoryDatabase.getInstance().initSeedData();
        courseDAO = new CourseDAO();
    }

    @Test
    @DisplayName("Should find all seeded courses")
    void testFindAll() {
        List<Course> courses = courseDAO.findAll();
        assertFalse(courses.isEmpty());
        assertTrue(courses.size() >= 8);
    }

    @Test
    @DisplayName("Should find course by code")
    void testFindByCode() {
        Optional<Course> course = courseDAO.findByCode("CS101");
        assertTrue(course.isPresent());
        assertEquals("Introduction to Computer Science", course.get().getTitle());
    }

    @Test
    @DisplayName("Should filter courses by department")
    void testFindByDepartment() {
        List<Course> csCourses = courseDAO.findByDepartment("Computer Science");
        assertFalse(csCourses.isEmpty());
        for (Course c : csCourses) {
            assertEquals("Computer Science", c.getDepartment());
        }
    }

    @Test
    @DisplayName("Should search courses by keyword across code, title, and description")
    void testSearch() {
        List<Course> results = courseDAO.search("algorithms", "ALL");
        assertFalse(results.isEmpty());
        assertTrue(results.stream().anyMatch(c -> c.getCode().equals("CS301") && c.getTitle().contains("Algorithms")));
        assertTrue(results.stream().anyMatch(c -> c.getCode().equals("CS101")));
    }
}
