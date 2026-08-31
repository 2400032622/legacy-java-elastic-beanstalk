package com.university.enrollment.model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

/**
 * Enrollment entity representing a student's active registration in a course.
 */
public class Enrollment implements Serializable {
    private static final long serialVersionUID = 1L;

    private Long id;
    private Long studentId;
    private Long courseId;
    
    // Denormalized fields for quick legacy view display
    private String studentIdCode;  // e.g. "STU-2024-001"
    private String studentName;    // e.g. "Alice Johnson"
    private String courseCode;     // e.g. "CS101"
    private String courseTitle;    // e.g. "Introduction to Computer Science"
    
    private LocalDateTime enrolledAt;
    private String status;         // "ENROLLED", "COMPLETED", "DROPPED"
    private String grade;          // e.g. "A", "B+", "IN_PROGRESS"

    public Enrollment() {
        this.enrolledAt = LocalDateTime.now();
        this.status = "ENROLLED";
        this.grade = "IN_PROGRESS";
    }

    public Enrollment(Long id, Long studentId, Long courseId, 
                      String studentIdCode, String studentName, 
                      String courseCode, String courseTitle) {
        this.id = id;
        this.studentId = studentId;
        this.courseId = courseId;
        this.studentIdCode = studentIdCode;
        this.studentName = studentName;
        this.courseCode = courseCode;
        this.courseTitle = courseTitle;
        this.enrolledAt = LocalDateTime.now();
        this.status = "ENROLLED";
        this.grade = "IN_PROGRESS";
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }

    public Long getCourseId() {
        return courseId;
    }

    public void setCourseId(Long courseId) {
        this.courseId = courseId;
    }

    public String getStudentIdCode() {
        return studentIdCode;
    }

    public void setStudentIdCode(String studentIdCode) {
        this.studentIdCode = studentIdCode;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }

    public String getCourseTitle() {
        return courseTitle;
    }

    public void setCourseTitle(String courseTitle) {
        this.courseTitle = courseTitle;
    }

    public LocalDateTime getEnrolledAt() {
        return enrolledAt;
    }

    public void setEnrolledAt(LocalDateTime enrolledAt) {
        this.enrolledAt = enrolledAt;
    }

    public String getFormattedEnrollmentDate() {
        if (enrolledAt == null) return "";
        return enrolledAt.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Enrollment)) return false;
        Enrollment that = (Enrollment) o;
        return Objects.equals(id, that.id) || 
               (Objects.equals(studentId, that.studentId) && Objects.equals(courseId, that.courseId));
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, studentId, courseId);
    }

    @Override
    public String toString() {
        return "Enrollment{" +
                "id=" + id +
                ", studentName='" + studentName + '\'' +
                ", courseCode='" + courseCode + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}
