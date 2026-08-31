package com.university.enrollment.controller;

import com.university.enrollment.model.Course;
import com.university.enrollment.model.Enrollment;
import com.university.enrollment.model.Student;
import com.university.enrollment.service.EnrollmentService;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

/**
 * Controller handling student course enrollment, drop actions, and roster inspection.
 */
public class EnrollmentServlet extends HttpServlet {

    private EnrollmentService enrollmentService;

    @Override
    public void init() {
        this.enrollmentService = new EnrollmentService();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        
        String path = req.getServletPath();

        if ("/roster".equals(path)) {
            handleRosterView(req, resp);
        } else {
            handleEnrollmentForm(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        
        String action = req.getParameter("action");

        if ("drop".equalsIgnoreCase(action)) {
            handleDropEnrollment(req, resp);
        } else {
            handleEnrollSubmit(req, resp);
        }
    }

    private void handleEnrollmentForm(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        
        List<Student> students = enrollmentService.getStudentDAO().findAll();
        List<Course> courses = enrollmentService.getCourseDAO().findAll();
        List<Enrollment> recentEnrollments = enrollmentService.getEnrollmentDAO().findAll();

        String preselectedCourseId = req.getParameter("courseId");
        String preselectedStudentId = req.getParameter("studentId");

        req.setAttribute("students", students);
        req.setAttribute("courses", courses);
        req.setAttribute("recentEnrollments", recentEnrollments);
        req.setAttribute("preselectedCourseId", preselectedCourseId);
        req.setAttribute("preselectedStudentId", preselectedStudentId);

        req.getRequestDispatcher("/WEB-INF/views/enroll.jsp").forward(req, resp);
    }

    private void handleEnrollSubmit(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        
        String studentIdStr = req.getParameter("studentId");
        String courseIdStr = req.getParameter("courseId");

        try {
            if (studentIdStr == null || courseIdStr == null || 
                studentIdStr.trim().isEmpty() || courseIdStr.trim().isEmpty()) {
                throw new IllegalArgumentException("Please select both a student and a course.");
            }

            Long studentId = Long.parseLong(studentIdStr.trim());
            Long courseId = Long.parseLong(courseIdStr.trim());

            Enrollment enrollment = enrollmentService.enrollStudent(studentId, courseId);

            req.getSession().setAttribute("flashSuccess", 
                    "Successfully enrolled " + enrollment.getStudentName() + 
                    " (" + enrollment.getStudentIdCode() + ") into " + 
                    enrollment.getCourseCode() + " - " + enrollment.getCourseTitle() + "!");

            resp.sendRedirect(req.getContextPath() + "/enroll");

        } catch (IllegalArgumentException | IllegalStateException e) {
            req.getSession().setAttribute("flashError", e.getMessage());
            resp.sendRedirect(req.getContextPath() + "/enroll");
        } catch (Exception e) {
            req.getSession().setAttribute("flashError", "Failed to process enrollment: " + e.getMessage());
            resp.sendRedirect(req.getContextPath() + "/enroll");
        }
    }

    private void handleDropEnrollment(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        
        String enrollmentIdStr = req.getParameter("enrollmentId");
        String redirectUrl = req.getParameter("redirectUrl");

        try {
            if (enrollmentIdStr != null && !enrollmentIdStr.trim().isEmpty()) {
                Long enrollmentId = Long.parseLong(enrollmentIdStr.trim());
                boolean dropped = enrollmentService.dropEnrollment(enrollmentId);
                if (dropped) {
                    req.getSession().setAttribute("flashSuccess", "Enrollment dropped successfully. Course seat freed.");
                } else {
                    req.getSession().setAttribute("flashError", "Enrollment record not found.");
                }
            }
        } catch (Exception e) {
            req.getSession().setAttribute("flashError", "Error dropping enrollment: " + e.getMessage());
        }

        if (redirectUrl != null && !redirectUrl.trim().isEmpty() && !redirectUrl.contains("://")) {
            resp.sendRedirect(req.getContextPath() + redirectUrl);
        } else {
            resp.sendRedirect(req.getContextPath() + "/enroll");
        }
    }

    private void handleRosterView(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        
        String courseIdStr = req.getParameter("courseId");
        String studentIdStr = req.getParameter("studentId");

        List<Course> courses = enrollmentService.getCourseDAO().findAll();
        List<Student> students = enrollmentService.getStudentDAO().findAll();

        req.setAttribute("courses", courses);
        req.setAttribute("students", students);

        if (courseIdStr != null && !courseIdStr.trim().isEmpty()) {
            try {
                Long courseId = Long.parseLong(courseIdStr.trim());
                Optional<Course> courseOpt = enrollmentService.getCourseDAO().findById(courseId);
                if (courseOpt.isPresent()) {
                    List<Enrollment> roster = enrollmentService.getEnrollmentDAO().findByCourseId(courseId);
                    req.setAttribute("selectedCourse", courseOpt.get());
                    req.setAttribute("roster", roster);
                }
            } catch (NumberFormatException ignored) {}
        } else if (studentIdStr != null && !studentIdStr.trim().isEmpty()) {
            try {
                Long studentId = Long.parseLong(studentIdStr.trim());
                Optional<Student> studentOpt = enrollmentService.getStudentDAO().findById(studentId);
                if (studentOpt.isPresent()) {
                    List<Enrollment> studentCourses = enrollmentService.getEnrollmentDAO().findByStudentId(studentId);
                    req.setAttribute("selectedStudent", studentOpt.get());
                    req.setAttribute("studentCourses", studentCourses);
                }
            } catch (NumberFormatException ignored) {}
        } else {
            // Default: show all enrollments
            req.setAttribute("allEnrollments", enrollmentService.getEnrollmentDAO().findAll());
        }

        req.getRequestDispatcher("/WEB-INF/views/roster.jsp").forward(req, resp);
    }
}
