package com.university.enrollment.controller;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.university.enrollment.service.EnrollmentService;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.management.ManagementFactory;
import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Health check endpoint (/health) designed specifically for AWS Elastic Beanstalk
 * Application Load Balancers and automated uptime monitors.
 */
public class HealthServlet extends HttpServlet {

    private final Gson gson = new GsonBuilder().setPrettyPrinting().create();
    private EnrollmentService enrollmentService;

    @Override
    public void init() {
        this.enrollmentService = new EnrollmentService();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");
        resp.setStatus(HttpServletResponse.SC_OK);

        Runtime runtime = Runtime.getRuntime();
        long maxMemMB = runtime.maxMemory() / (1024 * 1024);
        long totalMemMB = runtime.totalMemory() / (1024 * 1024);
        long freeMemMB = runtime.freeMemory() / (1024 * 1024);
        long usedMemMB = totalMemMB - freeMemMB;
        long uptimeMs = ManagementFactory.getRuntimeMXBean().getUptime();

        Map<String, Object> health = new LinkedHashMap<>();
        health.put("status", "UP");
        health.put("service", "Legacy Java University Portal");
        health.put("projectId", "24CC3014-P037");
        health.put("teamId", "Y24-SAA-Team178");
        health.put("targetPlatform", "AWS Elastic Beanstalk (Apache Tomcat)");
        health.put("timestamp", Instant.now().toString());
        health.put("uptimeSeconds", uptimeMs / 1000);

        Map<String, Object> appStats = new LinkedHashMap<>();
        appStats.put("coursesLoaded", enrollmentService.getCourseDAO().count());
        appStats.put("studentsRegistered", enrollmentService.getStudentDAO().count());
        appStats.put("activeEnrollments", enrollmentService.getEnrollmentDAO().count());
        health.put("applicationData", appStats);

        Map<String, Object> jvm = new LinkedHashMap<>();
        jvm.put("javaVersion", System.getProperty("java.version"));
        jvm.put("usedMemoryMB", usedMemMB);
        jvm.put("totalMemoryMB", totalMemMB);
        jvm.put("maxMemoryMB", maxMemMB);
        health.put("jvmMetrics", jvm);

        try (PrintWriter out = resp.getWriter()) {
            out.print(gson.toJson(health));
            out.flush();
        }
    }
}
