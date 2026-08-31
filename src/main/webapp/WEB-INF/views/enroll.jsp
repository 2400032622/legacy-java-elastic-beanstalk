<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="pageTitle" value="Course Enrollment" scope="request"/>
<jsp:include page="common/header.jsp"/>

<div class="mb-4">
    <h2 class="fw-bold mb-1"><i class="bi bi-person-plus-fill text-success me-2"></i>Course Enrollment</h2>
    <p class="text-muted mb-0">Enroll registered students into academic courses with automated capacity checking.</p>
</div>

<div class="row g-4 mb-4">
    <!-- Enrollment Form -->
    <div class="col-lg-5">
        <div class="card card-custom">
            <div class="card-header bg-white py-3">
                <h5 class="mb-0 fw-bold"><i class="bi bi-pencil-square text-primary me-2"></i>Enrollment Form</h5>
            </div>
            <div class="card-body">
                <form method="POST" action="${pageContext.request.contextPath}/enroll">
                    <!-- Student Selection -->
                    <div class="mb-3">
                        <label class="form-label fw-semibold">Select Student <span class="text-danger">*</span></label>
                        <select name="studentId" class="form-select" required>
                            <option value="">-- Choose a Student --</option>
                            <c:forEach items="${students}" var="s">
                                <option value="${s.id}" ${preselectedStudentId == s.id ? 'selected' : ''}>
                                    ${s.fullName} (${s.studentId}) - ${s.department}
                                </option>
                            </c:forEach>
                        </select>
                    </div>

                    <!-- Course Selection -->
                    <div class="mb-4">
                        <label class="form-label fw-semibold">Select Course <span class="text-danger">*</span></label>
                        <select name="courseId" class="form-select" required>
                            <option value="">-- Choose a Course --</option>
                            <c:forEach items="${courses}" var="c">
                                <option value="${c.id}" ${preselectedCourseId == c.id ? 'selected' : ''} ${c.full ? 'disabled' : ''}>
                                    ${c.code} - ${c.title} (${c.availableSeats} seats left) ${c.full ? '[FULL]' : ''}
                                </option>
                            </c:forEach>
                        </select>
                    </div>

                    <div class="d-grid">
                        <button type="submit" class="btn btn-success btn-lg fw-semibold">
                            <i class="bi bi-check-circle me-2"></i>Confirm Enrollment
                        </button>
                    </div>
                </form>
            </div>
            <div class="card-footer bg-light small text-muted">
                <i class="bi bi-info-circle me-1"></i>System automatically prevents double enrollments and respects seat limits.
            </div>
        </div>
    </div>

    <!-- Recent Enrollments -->
    <div class="col-lg-7">
        <div class="card card-custom">
            <div class="card-header bg-white py-3 d-flex justify-content-between align-items-center">
                <h5 class="mb-0 fw-bold"><i class="bi bi-clock-history text-secondary me-2"></i>Active Enrollments</h5>
                <span class="badge bg-secondary">${recentEnrollments.size()} Total</span>
            </div>
            <div class="card-body p-0">
                <c:choose>
                    <c:when test="${empty recentEnrollments}">
                        <div class="text-center py-5 text-muted">
                            <p class="mb-0">No active enrollments recorded yet.</p>
                        </div>
                    </c:when>
                    <c:otherwise>
                        <div class="table-responsive" style="max-height: 450px; overflow-y: auto;">
                            <table class="table table-hover align-middle mb-0">
                                <thead class="table-light sticky-top">
                                    <tr>
                                        <th>Student</th>
                                        <th>Course</th>
                                        <th>Date</th>
                                        <th>Status</th>
                                        <th class="text-end">Action</th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <c:forEach items="${recentEnrollments}" var="e">
                                        <tr>
                                            <td>
                                                <div class="fw-semibold"><c:out value="${e.studentName}"/></div>
                                                <div class="small text-muted">${e.studentIdCode}</div>
                                            </td>
                                            <td>
                                                <span class="badge bg-primary me-1">${e.courseCode}</span>
                                                <span class="small"><c:out value="${e.courseTitle}"/></span>
                                            </td>
                                            <td class="small text-muted">${e.formattedEnrollmentDate}</td>
                                            <td><span class="badge bg-success">${e.status}</span></td>
                                            <td class="text-end">
                                                <form method="POST" action="${pageContext.request.contextPath}/drop-enrollment" 
                                                      onsubmit="return confirm('Are you sure you want to drop this enrollment?');" 
                                                      class="d-inline">
                                                    <input type="hidden" name="enrollmentId" value="${e.id}">
                                                    <input type="hidden" name="action" value="drop">
                                                    <input type="hidden" name="redirectUrl" value="/enroll">
                                                    <button type="submit" class="btn btn-outline-danger btn-sm" title="Drop Course">
                                                        <i class="bi bi-trash"></i> Drop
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
