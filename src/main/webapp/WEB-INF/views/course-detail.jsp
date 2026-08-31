<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="pageTitle" value="${course.code} - ${course.title}" scope="request"/>
<jsp:include page="common/header.jsp"/>

<div class="mb-4">
    <a href="${pageContext.request.contextPath}/courses" class="btn btn-outline-secondary btn-sm mb-3">
        <i class="bi bi-arrow-left me-1"></i> Back to Course Directory
    </a>
    <div class="d-flex flex-wrap justify-content-between align-items-center">
        <div>
            <span class="badge bg-primary fs-6 mb-2">${course.code}</span>
            <span class="badge badge-dept mb-2">${course.department}</span>
            <h2 class="fw-bold mb-1"><c:out value="${course.title}"/></h2>
        </div>
        <div>
            <c:if test="${!course.full}">
                <a href="${pageContext.request.contextPath}/enroll?courseId=${course.id}" class="btn btn-success">
                    <i class="bi bi-person-plus-fill me-1"></i> Enroll Student
                </a>
            </c:if>
        </div>
    </div>
</div>

<div class="row g-4 mb-4">
    <!-- Course Info Card -->
    <div class="col-lg-4">
        <div class="card card-custom mb-4">
            <div class="card-header bg-white py-3">
                <h5 class="mb-0 fw-bold"><i class="bi bi-info-circle text-primary me-2"></i>Course Specifications</h5>
            </div>
            <div class="card-body">
                <ul class="list-group list-group-flush">
                    <li class="list-group-item d-flex justify-content-between px-0">
                        <span class="text-muted">Instructor:</span>
                        <span class="fw-semibold"><c:out value="${course.instructor}"/></span>
                    </li>
                    <li class="list-group-item d-flex justify-content-between px-0">
                        <span class="text-muted">Department:</span>
                        <span class="fw-semibold"><c:out value="${course.department}"/></span>
                    </li>
                    <li class="list-group-item d-flex justify-content-between px-0">
                        <span class="text-muted">Credits:</span>
                        <span class="fw-semibold">${course.credits} Credits</span>
                    </li>
                    <li class="list-group-item d-flex justify-content-between px-0">
                        <span class="text-muted">Max Capacity:</span>
                        <span class="fw-semibold">${course.capacity} Students</span>
                    </li>
                    <li class="list-group-item d-flex justify-content-between px-0">
                        <span class="text-muted">Seats Available:</span>
                        <span class="fw-bold ${course.availableSeats == 0 ? 'text-danger' : 'text-success'}">
                            ${course.availableSeats} Seats
                        </span>
                    </li>
                </ul>

                <div class="mt-3">
                    <div class="small text-muted mb-1">Capacity Utilization</div>
                    <div class="progress progress-thin">
                        <c:set var="pct" value="${(course.enrolledCount * 100) / course.capacity}"/>
                        <div class="progress-bar ${pct >= 100 ? 'bg-danger' : (pct >= 70 ? 'bg-warning' : 'bg-success')}" 
                             role="progressbar" style="width: ${pct}%;"></div>
                    </div>
                </div>
            </div>
        </div>

        <div class="card card-custom">
            <div class="card-header bg-white py-3">
                <h5 class="mb-0 fw-bold"><i class="bi bi-card-text text-secondary me-2"></i>Description</h5>
            </div>
            <div class="card-body">
                <p class="text-muted mb-0 small"><c:out value="${course.description}"/></p>
            </div>
        </div>
    </div>

    <!-- Enrolled Students Roster -->
    <div class="col-lg-8">
        <div class="card card-custom">
            <div class="card-header bg-white py-3 d-flex justify-content-between align-items-center">
                <h5 class="mb-0 fw-bold">
                    <i class="bi bi-people-fill text-success me-2"></i>Enrolled Students Roster
                    <span class="badge bg-secondary ms-2">${roster.size()} Enrolled</span>
                </h5>
            </div>
            <div class="card-body p-0">
                <c:choose>
                    <c:when test="${empty roster}">
                        <div class="text-center py-5 text-muted">
                            <i class="bi bi-inbox fs-1 d-block mb-2"></i>
                            <p class="mb-0">No students are currently enrolled in this course.</p>
                        </div>
                    </c:when>
                    <c:otherwise>
                        <div class="table-responsive">
                            <table class="table table-hover align-middle mb-0">
                                <thead class="table-light">
                                    <tr>
                                        <th>#</th>
                                        <th>Student ID</th>
                                        <th>Student Name</th>
                                        <th>Enrolled Date</th>
                                        <th>Status</th>
                                        <th class="text-end">Actions</th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <c:forEach items="${roster}" var="e" varStatus="status">
                                        <tr>
                                            <td>${status.index + 1}</td>
                                            <td><span class="badge bg-light text-dark border">${e.studentIdCode}</span></td>
                                            <td class="fw-semibold"><c:out value="${e.studentName}"/></td>
                                            <td class="small text-muted">${e.formattedEnrollmentDate}</td>
                                            <td><span class="badge bg-success">${e.status}</span></td>
                                            <td class="text-end">
                                                <form method="POST" action="${pageContext.request.contextPath}/drop-enrollment" 
                                                      onsubmit="return confirm('Are you sure you want to drop this enrollment?');" 
                                                      class="d-inline">
                                                    <input type="hidden" name="enrollmentId" value="${e.id}">
                                                    <input type="hidden" name="action" value="drop">
                                                    <input type="hidden" name="redirectUrl" value="/course-detail?id=${course.id}">
                                                    <button type="submit" class="btn btn-outline-danger btn-sm" title="Drop Enrollment">
                                                        <i class="bi bi-x-circle"></i> Drop
                                                    </button>
                                                </form>
                                            </td>
                                        </tr>
                                    </c:forEach>
                                </tbody>
                            </table>
                        </div>
                    </c:otherwise>
                </c:choose>
            </div>
        </div>
    </div>
</div>

<jsp:include page="common/footer.jsp"/>
