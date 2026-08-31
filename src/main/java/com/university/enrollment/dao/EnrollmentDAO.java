package com.university.enrollment.dao;

import com.university.enrollment.model.Enrollment;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Data Access Object for Enrollment entity.
 */
public class EnrollmentDAO {

    private final InMemoryDatabase db = InMemoryDatabase.getInstance();

    public List<Enrollment> findAll() {
        return db.getEnrollments().values().stream()
                .sorted(Comparator.comparing(Enrollment::getEnrolledAt).reversed())
                .collect(Collectors.toList());
    }

    public Optional<Enrollment> findById(Long id) {
        if (id == null) return Optional.empty();
        return Optional.ofNullable(db.getEnrollments().get(id));
    }

    public List<Enrollment> findByStudentId(Long studentId) {
        if (studentId == null) return Collections.emptyList();
        return db.getEnrollments().values().stream()
                .filter(e -> Objects.equals(e.getStudentId(), studentId))
                .sorted(Comparator.comparing(Enrollment::getEnrolledAt).reversed())
                .collect(Collectors.toList());
    }

    public List<Enrollment> findByCourseId(Long courseId) {
        if (courseId == null) return Collections.emptyList();
        return db.getEnrollments().values().stream()
                .filter(e -> Objects.equals(e.getCourseId(), courseId))
                .sorted(Comparator.comparing(Enrollment::getStudentName))
                .collect(Collectors.toList());
    }

    public boolean isAlreadyEnrolled(Long studentId, Long courseId) {
        if (studentId == null || courseId == null) return false;
        return db.getEnrollments().values().stream()
                .anyMatch(e -> Objects.equals(e.getStudentId(), studentId) &&
                               Objects.equals(e.getCourseId(), courseId) &&
                               "ENROLLED".equalsIgnoreCase(e.getStatus()));
    }

    public Enrollment save(Enrollment enrollment) {
        if (enrollment.getId() == null) {
            enrollment.setId(db.nextEnrollmentId());
        }
        db.getEnrollments().put(enrollment.getId(), enrollment);
        return enrollment;
    }

    public boolean delete(Long id) {
        if (id == null) return false;
        return db.getEnrollments().remove(id) != null;
    }

    public void deleteByStudentId(Long studentId) {
        if (studentId == null) return;
        List<Long> idsToRemove = db.getEnrollments().values().stream()
                .filter(e -> Objects.equals(e.getStudentId(), studentId))
                .map(Enrollment::getId)
                .collect(Collectors.toList());
        idsToRemove.forEach(db.getEnrollments()::remove);
    }

    public void deleteByCourseId(Long courseId) {
        if (courseId == null) return;
        List<Long> idsToRemove = db.getEnrollments().values().stream()
                .filter(e -> Objects.equals(e.getCourseId(), courseId))
                .map(Enrollment::getId)
                .collect(Collectors.toList());
        idsToRemove.forEach(db.getEnrollments()::remove);
    }

    public int count() {
        return (int) db.getEnrollments().values().stream()
                .filter(e -> "ENROLLED".equalsIgnoreCase(e.getStatus()))
                .count();
    }
}
