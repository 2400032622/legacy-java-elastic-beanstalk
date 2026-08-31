package com.university.enrollment.controller;

import com.university.enrollment.service.EnrollmentService;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Map;

/**
 * Controller handling landing page and portal overview.
 */
public class HomeServlet extends HttpServlet {

    private EnrollmentService enrollmentService;

    @Override
    public void init() {
        this.enrollmentService = new EnrollmentService();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        
        Map<String, Object> stats = enrollmentService.getDashboardStats();
        req.setAttribute("stats", stats);
        req.setAttribute("featuredCourses", enrollmentService.getCourseDAO().findAll().stream().limit(4).toArray());
        
        req.getRequestDispatcher("/WEB-INF/views/home.jsp").forward(req, resp);
    }
}
