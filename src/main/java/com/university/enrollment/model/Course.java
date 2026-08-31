package com.university.enrollment.model;

import java.io.Serializable;
import java.util.Objects;

/**
 * Course entity representing an academic course in the university system.
 */
public class Course implements Serializable {
    private static final long serialVersionUID = 1L;

    private Long id;
    private String code;            // e.g., "CS101", "MATH201"
    private String title;           // e.g., "Introduction to Computer Science"
    private String department;      // e.g., "Computer Science", "Mathematics"
    private String instructor;      // e.g., "Dr. Alan Turing"
    private int credits;            // e.g., 3 or 4
    private int capacity;           // Maximum number of students
    private int enrolledCount;      // Current enrolled students
    private String description;     // Course overview

    public Course() {
    }

    public Course(Long id, String code, String title, String department, 
                  String instructor, int credits, int capacity, String description) {
        this.id = id;
        this.code = code;
        this.title = title;
        this.department = department;
        this.instructor = instructor;
        this.credits = credits;
        this.capacity = capacity;
        this.enrolledCount = 0;
        this.description = description;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getInstructor() {
        return instructor;
    }

    public void setInstructor(String instructor) {
        this.instructor = instructor;
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public int getEnrolledCount() {
        return enrolledCount;
    }

    public void setEnrolledCount(int enrolledCount) {
        this.enrolledCount = enrolledCount;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getAvailableSeats() {
        return Math.max(0, capacity - enrolledCount);
    }

    public boolean isFull() {
        return enrolledCount >= capacity;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Course)) return false;
        Course course = (Course) o;
        return Objects.equals(id, course.id) || Objects.equals(code, course.code);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, code);
    }

    @Override
    public String toString() {
        return "Course{" +
                "id=" + id +
                ", code='" + code + '\'' +
                ", title='" + title + '\'' +
                ", department='" + department + '\'' +
                ", capacity=" + capacity +
                ", enrolledCount=" + enrolledCount +
                '}';
    }
}
