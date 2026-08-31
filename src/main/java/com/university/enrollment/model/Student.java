package com.university.enrollment.model;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

/**
 * Student entity representing a registered university student.
 */
public class Student implements Serializable {
    private static final long serialVersionUID = 1L;

    private Long id;
    private String studentId;     // e.g., "STU-2024-001"
    private String fullName;      // e.g., "Alice Johnson"
    private String email;         // e.g., "alice@university.edu"
    private String department;    // e.g., "Computer Science"
    private int yearLevel;        // 1, 2, 3, 4 (Freshman, Sophomore, Junior, Senior)
    private LocalDate registeredDate;

    public Student() {
        this.registeredDate = LocalDate.now();
    }

    public Student(Long id, String studentId, String fullName, String email, 
                   String department, int yearLevel) {
        this.id = id;
        this.studentId = studentId;
        this.fullName = fullName;
        this.email = email;
        this.department = department;
        this.yearLevel = yearLevel;
        this.registeredDate = LocalDate.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public int getYearLevel() {
        return yearLevel;
    }

    public void setYearLevel(int yearLevel) {
        this.yearLevel = yearLevel;
    }

    public LocalDate getRegisteredDate() {
        return registeredDate;
    }

    public void setRegisteredDate(LocalDate registeredDate) {
        this.registeredDate = registeredDate;
    }

    public String getYearLevelDisplay() {
        switch (yearLevel) {
            case 1: return "1st Year (Freshman)";
            case 2: return "2nd Year (Sophomore)";
            case 3: return "3rd Year (Junior)";
            case 4: return "4th Year (Senior)";
            default: return yearLevel + "th Year";
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Student)) return false;
        Student student = (Student) o;
        return Objects.equals(id, student.id) || Objects.equals(studentId, student.studentId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, studentId);
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", studentId='" + studentId + '\'' +
                ", fullName='" + fullName + '\'' +
                ", email='" + email + '\'' +
                ", department='" + department + '\'' +
                '}';
    }
}
