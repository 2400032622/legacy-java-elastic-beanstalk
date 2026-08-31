package com.university.enrollment.dao;

import com.university.enrollment.model.Course;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Data Access Object for Course entity.
 */
public class CourseDAO {

    private final InMemoryDatabase db = InMemoryDatabase.getInstance();

    public List<Course> findAll() {
        return db.getCourses().values().stream()
                .sorted(Comparator.comparing(Course::getCode))
                .collect(Collectors.toList());
    }

    public Optional<Course> findById(Long id) {
        if (id == null) return Optional.empty();
        return Optional.ofNullable(db.getCourses().get(id));
    }

    public Optional<Course> findByCode(String code) {
        if (code == null || code.trim().isEmpty()) return Optional.empty();
        return db.getCourses().values().stream()
                .filter(c -> c.getCode().equalsIgnoreCase(code.trim()))
                .findFirst();
    }

    public List<Course> findByDepartment(String department) {
        if (department == null || department.trim().isEmpty() || "ALL".equalsIgnoreCase(department)) {
            return findAll();
        }
        return db.getCourses().values().stream()
                .filter(c -> c.getDepartment().equalsIgnoreCase(department.trim()))
                .sorted(Comparator.comparing(Course::getCode))
                .collect(Collectors.toList());
    }

    public List<Course> search(String query, String department) {
        List<Course> baseList = findByDepartment(department);
        if (query == null || query.trim().isEmpty()) {
            return baseList;
        }
        String q = query.trim().toLowerCase();
        return baseList.stream()
                .filter(c -> c.getCode().toLowerCase().contains(q) ||
                             c.getTitle().toLowerCase().contains(q) ||
                             c.getInstructor().toLowerCase().contains(q) ||
                             (c.getDescription() != null && c.getDescription().toLowerCase().contains(q)))
                .collect(Collectors.toList());
    }

    public List<String> getDistinctDepartments() {
        return db.getCourses().values().stream()
                .map(Course::getDepartment)
                .filter(Objects::nonNull)
                .distinct()
                .sorted()
                .collect(Collectors.toList());
    }

    public Course save(Course course) {
        if (course.getId() == null) {
            course.setId(db.nextCourseId());
        }
        db.getCourses().put(course.getId(), course);
        return course;
    }

    public void update(Course course) {
        if (course != null && course.getId() != null) {
            db.getCourses().put(course.getId(), course);
        }
    }

    public boolean delete(Long id) {
        if (id == null) return false;
        return db.getCourses().remove(id) != null;
    }

    public int count() {
        return db.getCourses().size();
    }
}
