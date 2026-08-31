package com.university.enrollment.controller;

import com.university.enrollment.model.Enrollment;
import com.university.enrollment.model.Student;
import com.university.enrollment.service.EnrollmentService;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Controller handling Student management (listing, registration, deletion, and searching).
 */
public class StudentServlet extends HttpServlet {

    private EnrollmentService enrollmentService;

    @Override
    public void init() {
        this.enrollmentService = new EnrollmentService();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        
        String query = req.getParameter("q");
        List<Student> students = enrollmentService.getStudentDAO().search(query);
        List<String> departments = enrollmentService.getCourseDAO().getDistinctDepartments();

        // Calculate student course counts
        Map<Long, Integer> studentEnrollmentCounts = new HashMap<>();
        for (Student s : students) {
            List<Enrollment> list = enrollmentService.getEnrollmentDAO().findByStudentId(s.getId());
            studentEnrollmentCounts.put(s.getId(), list.size());
        }

        req.setAttribute("students", students);
        req.setAttribute("departments", departments);
        req.setAttribute("studentEnrollmentCounts", studentEnrollmentCounts);
        req.setAttribute("searchQuery", query != null ? query : "");

        req.getRequestDispatcher("/WEB-INF/views/students.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        
        String action = req.getParameter("action");

        if ("delete".equalsIgnoreCase(action)) {
            handleDeleteStudent(req, resp);
        } else {
            handleAddStudent(req, resp);
        }
    }

    private void handleAddStudent(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        
        String fullName = req.getParameter("fullName");
        String studentId = req.getParameter("studentId");
        String email = req.getParameter("email");
        String department = req.getParameter("department");
        String yearLevelStr = req.getParameter("yearLevel");

        try {
            int yearLevel = Integer.parseInt(yearLevelStr != null ? yearLevelStr.trim() : "1");
            Student student = new Student(null, studentId != null ? studentId.trim() : "",
                    fullName != null ? fullName.trim() : "",
                    email != null ? email.trim() : "",
                    department != null ? department.trim() : "General",
                    yearLevel);

            enrollmentService.registerStudent(student);
            req.getSession().setAttribute("flashSuccess", "Student " + student.getFullName() + " (" + student.getStudentId() + ") registered successfully!");
            resp.sendRedirect(req.getContextPath() + "/students");

        } catch (IllegalArgumentException | IllegalStateException e) {
            req.getSession().setAttribute("flashError", e.getMessage());
            resp.sendRedirect(req.getContextPath() + "/students");
        } catch (Exception e) {
            req.getSession().setAttribute("flashError", "An unexpected error occurred: " + e.getMessage());
            resp.sendRedirect(req.getContextPath() + "/students");
        }
    }

    private void handleDeleteStudent(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        
        String idParam = req.getParameter("id");
        if (idParam != null && !idParam.trim().isEmpty()) {
            try {
                Long studentId = Long.parseLong(idParam.trim());
                boolean deleted = enrollmentService.deleteStudent(studentId);
                if (deleted) {
                    req.getSession().setAttribute("flashSuccess", "Student and associated enrollments were deleted successfully.");
                } else {
                    req.getSession().setAttribute("flashError", "Failed to delete student. Student not found.");
                }
            } catch (Exception e) {
                req.getSession().setAttribute("flashError", "Error deleting student: " + e.getMessage());
            }
        }
        resp.sendRedirect(req.getContextPath() + "/students");
    }
}
