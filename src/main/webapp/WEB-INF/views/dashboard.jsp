<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="pageTitle" value="Dashboard & Telemetry" scope="request"/>
<jsp:include page="common/header.jsp"/>

<div class="d-flex flex-wrap justify-content-between align-items-center mb-4">
    <div>
        <h2 class="fw-bold mb-1"><i class="bi bi-speedometer2 text-primary me-2"></i>Academic Analytics &amp; Cloud Telemetry</h2>
        <p class="text-muted mb-0">System performance metrics, department analytics, and runtime diagnostic telemetry.</p>
    </div>
    <div>
        <a href="${pageContext.request.contextPath}/health" target="_blank" class="btn btn-outline-success">
            <i class="bi bi-heart-pulse-fill me-1"></i> View Live /health JSON
        </a>
    </div>
</div>

<!-- Key Performance Indicators -->
<div class="row g-4 mb-4">
    <div class="col-md-3 col-sm-6">
        <div class="card card-custom p-3 stat-card">
            <div class="text-muted small text-uppercase fw-bold">Total Courses</div>
            <div class="fs-2 fw-bold text-primary">${stats.totalCourses}</div>
            <div class="small text-muted mt-1">Catalog items</div>
        </div>
    </div>
    <div class="col-md-3 col-sm-6">
        <div class="card card-custom p-3 stat-card success">
            <div class="text-muted small text-uppercase fw-bold">Active Students</div>
            <div class="fs-2 fw-bold text-success">${stats.totalStudents}</div>
            <div class="small text-muted mt-1">Enrolled across departments</div>
        </div>
    </div>
    <div class="col-md-3 col-sm-6">
        <div class="card card-custom p-3 stat-card warning">
            <div class="text-muted small text-uppercase fw-bold">Active Registrations</div>
            <div class="fs-2 fw-bold text-warning">${stats.totalEnrollments}</div>
            <div class="small text-muted mt-1">Course enrollments</div>
        </div>
    </div>
    <div class="col-md-3 col-sm-6">
        <div class="card card-custom p-3 stat-card info">
            <div class="text-muted small text-uppercase fw-bold">Seat Capacity</div>
            <div class="fs-2 fw-bold text-info">${stats.utilizationPercentage}%</div>
            <div class="small text-muted mt-1">${stats.totalEnrolledSeats} / ${stats.totalCapacity} seats</div>
        </div>
    </div>
</div>

<!-- Department Distribution & Top Courses -->
<div class="row g-4 mb-4">
    <div class="col-lg-6">
        <div class="card card-custom h-100">
            <div class="card-header bg-white py-3">
                <h5 class="mb-0 fw-bold"><i class="bi bi-pie-chart-fill text-primary me-2"></i>Department Distribution</h5>
            </div>
            <div class="card-body p-0">
                <table class="table table-hover align-middle mb-0">
                    <thead class="table-light">
                        <tr>
                            <th>Department</th>
                            <th class="text-center">Courses Offered</th>
                            <th class="text-center">Students Registered</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach items="${stats.coursesByDept}" var="entry">
                            <tr>
                                <td class="fw-semibold"><c:out value="${entry.key}"/></td>
                                <td class="text-center"><span class="badge bg-primary">${entry.value}</span></td>
                                <td class="text-center"><span class="badge bg-success">${stats.studentsByDept[entry.key] != null ? stats.studentsByDept[entry.key] : 0}</span></td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </div>
        </div>
    </div>

    <div class="col-lg-6">
        <div class="card card-custom h-100">
            <div class="card-header bg-white py-3">
                <h5 class="mb-0 fw-bold"><i class="bi bi-trophy-fill text-warning me-2"></i>Top Enrolled Courses</h5>
            </div>
            <div class="card-body p-0">
                <table class="table table-hover align-middle mb-0">
                    <thead class="table-light">
                        <tr>
                            <th>Course</th>
                            <th>Instructor</th>
                            <th>Enrolled</th>
                            <th>Utilization</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach items="${stats.topCourses}" var="c">
                            <tr>
                                <td>
                                    <span class="badge bg-primary me-1">${c.code}</span>
                                    <span class="small fw-semibold">${c.title}</span>
                                </td>
                                <td class="small text-muted">${c.instructor}</td>
                                <td>${c.enrolledCount} / ${c.capacity}</td>
                                <td>
                                    <c:set var="pct" value="${(c.enrolledCount * 100) / c.capacity}"/>
                                    <div class="progress progress-thin" style="width: 80px;">
                                        <div class="progress-bar ${pct >= 100 ? 'bg-danger' : 'bg-success'}" style="width: ${pct}%;"></div>
                                    </div>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </div>
        </div>
    </div>
</div>

<!-- AWS Elastic Beanstalk & Runtime Telemetry -->
<div class="card card-custom mb-4">
    <div class="card-header bg-white py-3 d-flex justify-content-between align-items-center">
        <h5 class="mb-0 fw-bold"><i class="bi bi-cpu-fill text-dark me-2"></i>AWS Elastic Beanstalk &amp; JVM Environment</h5>
        <span class="badge bg-success">Status: Healthy (UP)</span>
    </div>
    <div class="card-body">
        <div class="row g-3">
            <div class="col-md-4">
                <div class="p-3 bg-light rounded-3">
                    <div class="text-muted small">Target Platform</div>
                    <div class="fw-bold">Apache Tomcat / Amazon Linux</div>
                    <div class="small text-muted mt-1">AWS Elastic Beanstalk Managed</div>
                </div>
            </div>
            <div class="col-md-4">
                <div class="p-3 bg-light rounded-3">
                    <div class="text-muted small">Java Runtime</div>
                    <div class="fw-bold">${systemInfo.javaVersion} (${systemInfo.javaVendor})</div>
                    <div class="small text-muted mt-1">OS: ${systemInfo.osName} (${systemInfo.osArch})</div>
                </div>
            </div>
            <div class="col-md-4">
                <div class="p-3 bg-light rounded-3">
                    <div class="text-muted small">Application Uptime</div>
                    <div class="fw-bold text-success">${systemInfo.uptimeFormatted}</div>
                    <div class="small text-muted mt-1">Container: ${systemInfo.serverInfo}</div>
                </div>
            </div>
        </div>

        <div class="mt-4">
            <div class="d-flex justify-content-between small mb-1">
                <span>JVM Memory Allocation</span>
                <span class="fw-bold">${systemInfo.usedMemoryMB} MB Used / ${systemInfo.maxMemoryMB} MB Max</span>
            </div>
            <div class="progress" style="height: 12px;">
                <c:set var="memPct" value="${(systemInfo.usedMemoryMB * 100) / (systemInfo.maxMemoryMB > 0 ? systemInfo.maxMemoryMB : 1)}"/>
                <div class="progress-bar bg-info" role="progressbar" style="width: ${memPct}%;"></div>
            </div>
        </div>
    </div>
</div>

<jsp:include page="common/footer.jsp"/>
