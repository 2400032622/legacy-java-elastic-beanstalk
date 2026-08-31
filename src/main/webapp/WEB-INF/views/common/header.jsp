<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%
    String currentPath = request.getServletPath();
    request.setAttribute("currentPath", currentPath);
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${pageTitle != null ? pageTitle : "University Course Portal"} | AWS Elastic Beanstalk</title>
    
    <!-- Bootstrap 5 CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <!-- Bootstrap Icons -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css" rel="stylesheet">
    <!-- Custom Application CSS -->
    <link href="${pageContext.request.contextPath}/static/css/style.css" rel="stylesheet">
</head>
<body>

<!-- Navigation Bar -->
<nav class="navbar navbar-expand-lg navbar-dark bg-dark sticky-top shadow-sm">
    <div class="container">
        <a class="navbar-brand d-flex align-items-center" href="${pageContext.request.contextPath}/home">
            <i class="bi bi-mortarboard-fill text-warning me-2 fs-4"></i>
            <span class="fw-bold">UniEnroll</span>
            <span class="navbar-brand-badge">AWS Elastic Beanstalk</span>
        </a>
        <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarMain" 
                aria-controls="navbarMain" aria-expanded="false" aria-label="Toggle navigation">
            <span class="navbar-toggler-icon"></span>
        </button>

        <div class="collapse navbar-collapse" id="navbarMain">
            <ul class="navbar-nav me-auto mb-2 mb-lg-0">
                <li class="nav-item">
                    <a class="nav-link ${currentPath == '/home' || currentPath == '/index' ? 'active' : ''}" 
                       href="${pageContext.request.contextPath}/home">
                        <i class="bi bi-house-door me-1"></i> Home
                    </a>
                </li>
                <li class="nav-item">
                    <a class="nav-link ${currentPath == '/courses' || currentPath == '/course-detail' ? 'active' : ''}" 
                       href="${pageContext.request.contextPath}/courses">
                        <i class="bi bi-journal-bookmark me-1"></i> Courses
                    </a>
                </li>
                <li class="nav-item">
                    <a class="nav-link ${currentPath == '/students' ? 'active' : ''}" 
                       href="${pageContext.request.contextPath}/students">
                        <i class="bi bi-people me-1"></i> Students
                    </a>
                </li>
                <li class="nav-item">
                    <a class="nav-link ${currentPath == '/enroll' ? 'active' : ''}" 
                       href="${pageContext.request.contextPath}/enroll">
                        <i class="bi bi-plus-circle me-1"></i> Enroll
                    </a>
                </li>
                <li class="nav-item">
                    <a class="nav-link ${currentPath == '/roster' ? 'active' : ''}" 
                       href="${pageContext.request.contextPath}/roster">
                        <i class="bi bi-table me-1"></i> Class Roster
                    </a>
                </li>
                <li class="nav-item">
                    <a class="nav-link ${currentPath == '/dashboard' ? 'active' : ''}" 
                       href="${pageContext.request.contextPath}/dashboard">
                        <i class="bi bi-speedometer2 me-1"></i> Dashboard
                    </a>
                </li>
            </ul>

            <div class="d-flex align-items-center gap-2">
                <a href="${pageContext.request.contextPath}/health" target="_blank" class="btn btn-outline-info btn-sm">
                    <i class="bi bi-activity me-1"></i> /health Check
                </a>
            </div>
        </div>
    </div>
</nav>

<main class="py-4">
    <div class="container">
        <!-- Flash Success Notification -->
        <c:if test="${not empty sessionScope.flashSuccess}">
            <div class="alert alert-success alert-dismissible fade show shadow-sm" role="alert">
                <i class="bi bi-check-circle-fill me-2"></i>
                <c:out value="${sessionScope.flashSuccess}"/>
                <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
            </div>
            <% session.removeAttribute("flashSuccess"); %>
        </c:if>

        <!-- Flash Error Notification -->
        <c:if test="${not empty sessionScope.flashError}">
            <div class="alert alert-danger alert-dismissible fade show shadow-sm" role="alert">
                <i class="bi bi-exclamation-triangle-fill me-2"></i>
                <c:out value="${sessionScope.flashError}"/>
                <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
            </div>
            <% session.removeAttribute("flashError"); %>
        </c:if>
