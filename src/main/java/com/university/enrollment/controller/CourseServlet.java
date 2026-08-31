package com.university.enrollment.controller;

import com.university.enrollment.model.Course;
import com.university.enrollment.model.Enrollment;
import com.university.enrollment.service.EnrollmentService;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

/**
 * Controller handling Course listing, searching, filtering, and course details.
 */
public class CourseServlet extends HttpServlet {

    private EnrollmentService enrollmentService;

    @Override
    public void init() {
        this.enrollmentService = new EnrollmentService();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        
        String path = req.getServletPath();

        if ("/course-detail".equals(path)) {
            handleCourseDetail(req, resp);
        } else {
            handleCourseList(req, resp);
        }
    }

    private void handleCourseList(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        
        String query = req.getParameter("q");
        String department = req.getParameter("dept");

        List<Course> courseList = enrollmentService.getCourseDAO().search(query, department);
        List<String> departments = enrollmentService.getCourseDAO().getDistinctDepartments();

        req.setAttribute("courses", courseList);
        req.setAttribute("departments", departments);
        req.setAttribute("selectedDept", department != null ? department : "ALL");
        req.setAttribute("searchQuery", query != null ? query : "");

        req.getRequestDispatcher("/WEB-INF/views/courses.jsp").forward(req, resp);
    }

    private void handleCourseDetail(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        
        String idParam = req.getParameter("id");
        if (idParam == null || idParam.trim().isEmpty()) {
            resp.sendRedirect(req.getContextPath() + "/courses");
            return;
        }

        try {
            Long courseId = Long.parseLong(idParam.trim());
            Optional<Course> courseOpt = enrollmentService.getCourseDAO().findById(courseId);

            if (courseOpt.isEmpty()) {
                req.setAttribute("errorMessage", "Course not found for ID: " + courseId);
                resp.sendRedirect(req.getContextPath() + "/courses");
                return;
            }

            Course course = courseOpt.get();
            List<Enrollment> roster = enrollmentService.getEnrollmentDAO().findByCourseId(courseId);

            req.setAttribute("course", course);
            req.setAttribute("roster", roster);
            req.getRequestDispatcher("/WEB-INF/views/course-detail.jsp").forward(req, resp);

        } catch (NumberFormatException e) {
            resp.sendRedirect(req.getContextPath() + "/courses");
        }
    }
}
