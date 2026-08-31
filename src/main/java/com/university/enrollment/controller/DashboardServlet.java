package com.university.enrollment.controller;

import com.university.enrollment.service.EnrollmentService;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.lang.management.ManagementFactory;
import java.lang.management.RuntimeMXBean;
import java.util.HashMap;
import java.util.Map;

/**
 * Controller providing academic analytics and server environment telemetry.
 */
public class DashboardServlet extends HttpServlet {

    private EnrollmentService enrollmentService;

    @Override
    public void init() {
        this.enrollmentService = new EnrollmentService();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        
        Map<String, Object> stats = enrollmentService.getDashboardStats();

        // System telemetry
        Runtime runtime = Runtime.getRuntime();
        long maxMemory = runtime.maxMemory() / (1024 * 1024);
        long totalMemory = runtime.totalMemory() / (1024 * 1024);
        long freeMemory = runtime.freeMemory() / (1024 * 1024);
        long usedMemory = totalMemory - freeMemory;

        RuntimeMXBean rb = ManagementFactory.getRuntimeMXBean();
        long uptimeSeconds = rb.getUptime() / 1000;

        Map<String, Object> systemInfo = new HashMap<>();
        systemInfo.put("javaVersion", System.getProperty("java.version"));
        systemInfo.put("javaVendor", System.getProperty("java.vendor"));
        systemInfo.put("osName", System.getProperty("os.name"));
        systemInfo.put("osArch", System.getProperty("os.arch"));
        systemInfo.put("serverInfo", getServletContext().getServerInfo());
        systemInfo.put("usedMemoryMB", usedMemory);
        systemInfo.put("maxMemoryMB", maxMemory);
        systemInfo.put("uptimeFormatted", formatUptime(uptimeSeconds));

        req.setAttribute("stats", stats);
        req.setAttribute("systemInfo", systemInfo);

        req.getRequestDispatcher("/WEB-INF/views/dashboard.jsp").forward(req, resp);
    }

    private String formatUptime(long totalSeconds) {
        long hours = totalSeconds / 3600;
        long minutes = (totalSeconds % 3600) / 60;
        long seconds = totalSeconds % 60;
        return String.format("%d hr, %d min, %d sec", hours, minutes, seconds);
    }
}
