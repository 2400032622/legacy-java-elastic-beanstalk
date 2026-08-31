<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="pageTitle" value="Home" scope="request"/>
<jsp:include page="common/header.jsp"/>

<!-- Hero Section with Academic & Cloud Architecture Badges -->
<div class="hero-section px-4 py-5 mb-4 shadow">
    <div class="row align-items-center">
        <div class="col-lg-8">
            <div class="d-flex flex-wrap gap-2 mb-3">
                <span class="meta-pill"><i class="bi bi-tag-fill text-warning me-1"></i>Project: 24CC3014-P037</span>
                <span class="meta-pill"><i class="bi bi-people-fill text-info me-1"></i>Team: Y24-SAA-Team178</span>
                <span class="meta-pill"><i class="bi bi-cloud-check-fill text-success me-1"></i>AWS Elastic Beanstalk</span>
            </div>
            <h1 class="display-5 fw-bold mb-2">University Course &amp; Enrollment Portal</h1>
            <p class="lead mb-4 text-light opacity-90">
                A legacy-style Java EE web application engineered with standard <strong>Java Servlets, JSP, JSTL, and Maven</strong>. 
                Packaged as a standard <code>ROOT.war</code> archive for deployment onto <strong>AWS Elastic Beanstalk (Tomcat)</strong>.
            </p>
            <div class="d-flex flex-wrap gap-3">
                <a href="${pageContext.request.contextPath}/courses" class="btn btn-warning btn-lg fw-semibold">
                    <i class="bi bi-search me-2"></i>Browse Courses
                </a>
                <a href="${pageContext.request.contextPath}/enroll" class="btn btn-outline-light btn-lg">
                    <i class="bi bi-person-plus-fill me-2"></i>Quick Enrollment
                </a>
                <a href="${pageContext.request.contextPath}/dashboard" class="btn btn-outline-info btn-lg">
                    <i class="bi bi-graph-up me-2"></i>System Analytics
                </a>
            </div>
        </div>
        <div class="col-lg-4 d-none d-lg-block text-center">
            <div class="p-4 bg-white bg-opacity-10 rounded-4 border border-light border-opacity-25 shadow-sm text-start">
                <h6 class="text-warning fw-bold text-uppercase small mb-3">
                    <i class="bi bi-layers-fill me-1"></i>Deployment Highlights
                </h6>
                <ul class="list-unstyled mb-0 small text-light space-y-2">
                    <li class="mb-2"><i class="bi bi-check2-circle text-success me-2"></i>Target: <strong>Tomcat / Amazon Linux</strong></li>
                    <li class="mb-2"><i class="bi bi-check2-circle text-success me-2"></i>Health Check: <code>/health</code> JSON probe</li>
                    <li class="mb-2"><i class="bi bi-check2-circle text-success me-2"></i>Artifact: <code>ROOT.war</code> (Root context)</li>
                    <li><i class="bi bi-check2-circle text-success me-2"></i>Architecture: Pure MVC (No SPA bloat)</li>
                </ul>
            </div>
        </div>
    </div>
</div>

<!-- KPI Cards -->
<div class="row g-4 mb-4">
    <div class="col-md-3 col-sm-6">
        <div class="card card-custom stat-card p-3">
            <div class="d-flex justify-content-between align-items-center">
                <div>
                    <div class="text-muted small text-uppercase fw-bold">Active Courses</div>
                    <div class="fs-3 fw-bold text-primary">${stats.totalCourses}</div>
                </div>
                <div class="bg-primary bg-opacity-10 p-3 rounded-circle text-primary">
                    <i class="bi bi-book fs-3"></i>
                </div>
            </div>
            <div class="mt-2 small text-muted">Across 4+ departments</div>
        </div>
    </div>

    <div class="col-md-3 col-sm-6">
        <div class="card card-custom stat-card success p-3">
            <div class="d-flex justify-content-between align-items-center">
                <div>
                    <div class="text-muted small text-uppercase fw-bold">Registered Students</div>
                    <div class="fs-3 fw-bold text-success">${stats.totalStudents}</div>
                </div>
                <div class="bg-success bg-opacity-10 p-3 rounded-circle text-success">
                    <i class="bi bi-people fs-3"></i>
                </div>
            </div>
            <div class="mt-2 small text-muted">Ready for enrollment</div>
        </div>
    </div>

    <div class="col-md-3 col-sm-6">
        <div class="card card-custom stat-card warning p-3">
            <div class="d-flex justify-content-between align-items-center">
                <div>
                    <div class="text-muted small text-uppercase fw-bold">Total Enrollments</div>
                    <div class="fs-3 fw-bold text-warning">${stats.totalEnrollments}</div>
                </div>
                <div class="bg-warning bg-opacity-10 p-3 rounded-circle text-warning">
                    <i class="bi bi-check2-square fs-3"></i>
                </div>
            </div>
            <div class="mt-2 small text-muted">Active course registrations</div>
        </div>
    </div>

    <div class="col-md-3 col-sm-6">
        <div class="card card-custom stat-card info p-3">
            <div class="d-flex justify-content-between align-items-center">
                <div>
                    <div class="text-muted small text-uppercase fw-bold">Seat Utilization</div>
                    <div class="fs-3 fw-bold text-info">${stats.utilizationPercentage}%</div>
                </div>
                <div class="bg-info bg-opacity-10 p-3 rounded-circle text-info">
                    <i class="bi bi-pie-chart fs-3"></i>
                </div>
            </div>
            <div class="mt-2 small text-muted">${stats.totalEnrolledSeats} of ${stats.totalCapacity} seats filled</div>
        </div>
    </div>
</div>

<!-- Quick Navigation & Operations -->
<div class="row g-4 mb-4">
    <div class="col-lg-8">
        <div class="card card-custom">
            <div class="card-header bg-white py-3 d-flex justify-content-between align-items-center">
                <h5 class="mb-0 fw-bold"><i class="bi bi-lightning-charge-fill text-warning me-2"></i>Quick Operations</h5>
                <span class="badge bg-secondary">Legacy MVC</span>
            </div>
            <div class="card-body">
                <div class="row g-3">
                    <div class="col-md-6">
                        <div class="p-3 border rounded-3 bg-light h-100">
                            <div class="d-flex align-items-center mb-2">
                                <i class="bi bi-person-plus text-primary fs-4 me-2"></i>
                                <h6 class="mb-0 fw-bold">Student Management</h6>
                            </div>
                            <p class="small text-muted mb-3">Register new students, update records, and view academic profiles.</p>
                            <a href="${pageContext.request.contextPath}/students" class="btn btn-outline-primary btn-sm">
                                Manage Students <i class="bi bi-arrow-right"></i>
                            </a>
                        </div>
                    </div>

                    <div class="col-md-6">
                        <div class="p-3 border rounded-3 bg-light h-100">
                            <div class="d-flex align-items-center mb-2">
                                <i class="bi bi-bookmark-check text-success fs-4 me-2"></i>
                                <h6 class="mb-0 fw-bold">Course Registration</h6>
                            </div>
                            <p class="small text-muted mb-3">Enroll students with real-time seat validation and conflict checking.</p>
                            <a href="${pageContext.request.contextPath}/enroll" class="btn btn-outline-success btn-sm">
                                Open Enrollment <i class="bi bi-arrow-right"></i>
                            </a>
                        </div>
                    </div>

                    <div class="col-md-6">
                        <div class="p-3 border rounded-3 bg-light h-100">
                            <div class="d-flex align-items-center mb-2">
                                <i class="bi bi-card-checklist text-info fs-4 me-2"></i>
                                <h6 class="mb-0 fw-bold">Class Rosters</h6>
                            </div>
                            <p class="small text-muted mb-3">Inspect class rosters by course or view full schedules per student.</p>
                            <a href="${pageContext.request.contextPath}/roster" class="btn btn-outline-info btn-sm">
                                View Rosters <i class="bi bi-arrow-right"></i>
                            </a>
                        </div>
                    </div>

                    <div class="col-md-6">
                        <div class="p-3 border rounded-3 bg-light h-100">
                            <div class="d-flex align-items-center mb-2">
                                <i class="bi bi-hdd-network text-warning fs-4 me-2"></i>
                                <h6 class="mb-0 fw-bold">Cloud Health Check</h6>
                            </div>
                            <p class="small text-muted mb-3">Inspect live JSON telemetry used by AWS Elastic Beanstalk ALB.</p>
                            <a href="${pageContext.request.contextPath}/health" target="_blank" class="btn btn-outline-warning btn-sm">
                                Open /health JSON <i class="bi bi-box-arrow-up-right"></i>
                            </a>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>

    <!-- Featured Courses Sidebar -->
    <div class="col-lg-4">
        <div class="card card-custom h-100">
            <div class="card-header bg-white py-3">
                <h5 class="mb-0 fw-bold"><i class="bi bi-star-fill text-warning me-2"></i>Popular Courses</h5>
            </div>
            <div class="card-body p-0">
                <ul class="list-group list-group-flush">
                    <c:forEach items="${featuredCourses}" var="c">
                        <li class="list-group-item p-3">
                            <div class="d-flex justify-content-between align-items-start mb-1">
                                <span class="badge bg-primary">${c.code}</span>
                                <span class="badge ${c.full ? 'bg-danger' : 'bg-success'}">
                                    ${c.enrolledCount} / ${c.capacity} enrolled
                                </span>
                            </div>
                            <div class="fw-semibold text-dark mb-1">${c.title}</div>
                            <div class="small text-muted d-flex justify-content-between">
                                <span><i class="bi bi-person me-1"></i>${c.instructor}</span>
                                <span>${c.credits} Credits</span>
                            </div>
                        </li>
                    </c:forEach>
                </ul>
            </div>
            <div class="card-footer bg-light text-center py-2">
                <a href="${pageContext.request.contextPath}/courses" class="small text-decoration-none fw-bold">
                    View all courses <i class="bi bi-chevron-right"></i>
                </a>
            </div>
        </div>
    </div>
</div>

<jsp:include page="common/footer.jsp"/>
