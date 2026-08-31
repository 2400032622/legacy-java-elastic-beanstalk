package com.university.enrollment.dao;

import com.university.enrollment.model.Student;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Data Access Object for Student entity.
 */
public class StudentDAO {

    private final InMemoryDatabase db = InMemoryDatabase.getInstance();

    public List<Student> findAll() {
        return db.getStudents().values().stream()
                .sorted(Comparator.comparing(Student::getStudentId))
                .collect(Collectors.toList());
    }

    public Optional<Student> findById(Long id) {
        if (id == null) return Optional.empty();
        return Optional.ofNullable(db.getStudents().get(id));
    }

    public Optional<Student> findByStudentId(String studentId) {
        if (studentId == null || studentId.trim().isEmpty()) return Optional.empty();
        return db.getStudents().values().stream()
                .filter(s -> s.getStudentId().equalsIgnoreCase(studentId.trim()))
                .findFirst();
    }

    public Optional<Student> findByEmail(String email) {
        if (email == null || email.trim().isEmpty()) return Optional.empty();
        return db.getStudents().values().stream()
                .filter(s -> s.getEmail().equalsIgnoreCase(email.trim()))
                .findFirst();
    }

    public List<Student> search(String query) {
        if (query == null || query.trim().isEmpty()) {
            return findAll();
        }
        String q = query.trim().toLowerCase();
        return db.getStudents().values().stream()
                .filter(s -> s.getStudentId().toLowerCase().contains(q) ||
                             s.getFullName().toLowerCase().contains(q) ||
                             s.getEmail().toLowerCase().contains(q) ||
                             s.getDepartment().toLowerCase().contains(q))
                .sorted(Comparator.comparing(Student::getStudentId))
                .collect(Collectors.toList());
    }

    public Student save(Student student) {
        if (student.getId() == null) {
            student.setId(db.nextStudentId());
        }
        db.getStudents().put(student.getId(), student);
        return student;
    }

    public void update(Student student) {
        if (student != null && student.getId() != null) {
            db.getStudents().put(student.getId(), student);
        }
    }

    public boolean delete(Long id) {
        if (id == null) return false;
        return db.getStudents().remove(id) != null;
    }

    public int count() {
        return db.getStudents().size();
    }

    public List<String> getDistinctDepartments() {
        return db.getStudents().values().stream()
                .map(Student::getDepartment)
                .filter(Objects::nonNull)
                .distinct()
                .sorted()
                .collect(Collectors.toList());
    }
}
