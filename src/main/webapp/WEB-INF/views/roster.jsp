<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="pageTitle" value="Class Rosters" scope="request"/>
<jsp:include page="common/header.jsp"/>

<div class="mb-4">
    <h2 class="fw-bold mb-1"><i class="bi bi-table text-primary me-2"></i>Class Rosters &amp; Schedules</h2>
    <p class="text-muted mb-0">Inspect class rosters by specific course or view enrolled course schedules per student.</p>
</div>

<!-- Filters by Course and Student -->
<div class="card card-custom mb-4">
    <div class="card-body">
        <div class="row g-3">
            <!-- Filter by Course -->
            <div class="col-md-6">
                <label class="form-label fw-semibold small text-muted">Filter by Course:</label>
                <form method="GET" action="${pageContext.request.contextPath}/roster" class="d-flex gap-2">
                    <select name="courseId" class="form-select">
                        <option value="">-- Select Course Roster --</option>
                        <c:forEach items="${courses}" var="c">
                            <option value="${c.id}" ${selectedCourse.id == c.id ? 'selected' : ''}>
                                ${c.code} - ${c.title} (${c.enrolledCount} Enrolled)
                            </option>
                        </c:forEach>
                    </select>
                    <button type="submit" class="btn btn-outline-primary">View</button>
                </form>
            </div>

            <!-- Filter by Student -->
            <div class="col-md-6">
                <label class="form-label fw-semibold small text-muted">Filter by Student Schedule:</label>
                <form method="GET" action="${pageContext.request.contextPath}/roster" class="d-flex gap-2">
                    <select name="studentId" class="form-select">
                        <option value="">-- Select Student Schedule --</option>
                        <c:forEach items="${students}" var="s">
                            <option value="${s.id}" ${selectedStudent.id == s.id ? 'selected' : ''}>
                                ${s.fullName} (${s.studentId})
                            </option>
                        </c:forEach>
                    </select>
                    <button type="submit" class="btn btn-outline-info">View</button>
                </form>
            </div>
        </div>
    </div>
</div>

<c:choose>
    <c:when test="${not empty selectedCourse}">
        <%-- 1. Course Roster View --%>
        <div class="card card-custom mb-4">
            <div class="card-header bg-white py-3 d-flex justify-content-between align-items-center">
                <div>
                    <span class="badge bg-primary fs-6 me-2">${selectedCourse.code}</span>
                    <strong class="fs-5">${selectedCourse.title}</strong>
                    <div class="small text-muted mt-1">Instructor: ${selectedCourse.instructor} | Department: ${selectedCourse.department}</div>
                </div>
                <a href="${pageContext.request.contextPath}/roster" class="btn btn-sm btn-outline-secondary">Show All</a>
            </div>
            <div class="card-body p-0">
                <c:choose>
                    <c:when test="${empty roster}">
                        <div class="text-center py-5 text-muted">No students currently enrolled in this course.</div>
                    </c:when>
                    <c:otherwise>
                        <table class="table table-hover align-middle mb-0">
                            <thead class="table-light">
                                <tr>
                                    <th>#</th>
                                    <th>Student ID</th>
                                    <th>Full Name</th>
                                    <th>Enrollment Timestamp</th>
                                    <th>Status</th>
                                    <th class="text-end">Action</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach items="${roster}" var="e" varStatus="st">
                                    <tr>
                                        <td>${st.index + 1}</td>
                                        <td><span class="badge bg-light text-dark border">${e.studentIdCode}</span></td>
                                        <td class="fw-semibold">${e.studentName}</td>
                                        <td class="small text-muted">${e.formattedEnrollmentDate}</td>
                                        <td><span class="badge bg-success">${e.status}</span></td>
                                        <td class="text-end">
                                            <form method="POST" action="${pageContext.request.contextPath}/drop-enrollment" 
                                                  onsubmit="return confirm('Drop student enrollment?');" class="d-inline">
                                                <input type="hidden" name="enrollmentId" value="${e.id}">
                                                <input type="hidden" name="action" value="drop">
                                                <input type="hidden" name="redirectUrl" value="/roster?courseId=${selectedCourse.id}">
                                                <button type="submit" class="btn btn-outline-danger btn-sm">Drop</button>
                                            </form>
                                        </td>
                                    </tr>
                                </c:forEach>
                            </tbody>
                        </table>
                    </c:otherwise>
                </c:choose>
            </div>
        </div>
    </c:when>

    <c:when test="${not empty selectedStudent}">
        <%-- 2. Student Schedule View --%>
        <div class="card card-custom mb-4">
            <div class="card-header bg-white py-3 d-flex justify-content-between align-items-center">
                <div>
                    <span class="badge bg-success fs-6 me-2">${selectedStudent.studentId}</span>
                    <strong class="fs-5">${selectedStudent.fullName}</strong>
                    <div class="small text-muted mt-1">Email: ${selectedStudent.email} | Department: ${selectedStudent.department}</div>
                </div>
                <a href="${pageContext.request.contextPath}/roster" class="btn btn-sm btn-outline-secondary">Show All</a>
            </div>
            <div class="card-body p-0">
                <c:choose>
                    <c:when test="${empty studentCourses}">
                        <div class="text-center py-5 text-muted">This student is not currently enrolled in any courses.</div>
                    </c:when>
                    <c:otherwise>
                        <table class="table table-hover align-middle mb-0">
                            <thead class="table-light">
                                <tr>
                                    <th>#</th>
                                    <th>Course Code</th>
                                    <th>Course Title</th>
                                    <th>Enrolled Date</th>
                                    <th>Grade Status</th>
                                    <th class="text-end">Action</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach items="${studentCourses}" var="e" varStatus="st">
                                    <tr>
                                        <td>${st.index + 1}</td>
                                        <td><span class="badge bg-primary">${e.courseCode}</span></td>
                                        <td class="fw-semibold">${e.courseTitle}</td>
                                        <td class="small text-muted">${e.formattedEnrollmentDate}</td>
                                        <td><span class="badge bg-info text-dark">${e.grade}</span></td>
                                        <td class="text-end">
                                            <form method="POST" action="${pageContext.request.contextPath}/drop-enrollment" 
                                                  onsubmit="return confirm('Drop this course?');" class="d-inline">
                                                <input type="hidden" name="enrollmentId" value="${e.id}">
                                                <input type="hidden" name="action" value="drop">
                                                <input type="hidden" name="redirectUrl" value="/roster?studentId=${selectedStudent.id}">
                                                <button type="submit" class="btn btn-outline-danger btn-sm">Drop</button>
                                            </form>
                                        </td>
                                    </tr>
                                </c:forEach>
                            </tbody>
                        </table>
                    </c:otherwise>
                </c:choose>
            </div>
        </div>
    </c:when>

    <c:otherwise>
        <%-- 3. Global All Enrollments View --%>
        <div class="card card-custom">
            <div class="card-header bg-white py-3 d-flex justify-content-between align-items-center">
                <h5 class="mb-0 fw-bold">All University Enrollments</h5>
                <div class="w-25">
                    <input type="text" id="tableSearchInput" class="form-control form-control-sm" placeholder="Quick filter...">
                </div>
            </div>
            <div class="card-body p-0">
                <table class="table table-hover align-middle mb-0 searchable-table">
                    <thead class="table-light">
                        <tr>
                            <th>#</th>
                            <th>Student ID</th>
                            <th>Student Name</th>
                            <th>Course Code</th>
                            <th>Course Title</th>
                            <th>Enrolled Date</th>
                            <th>Status</th>
                            <th class="text-end">Action</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach items="${allEnrollments}" var="e" varStatus="st">
                            <tr>
                                <td>${st.index + 1}</td>
                                <td><span class="badge bg-light text-dark border">${e.studentIdCode}</span></td>
                                <td class="fw-semibold">${e.studentName}</td>
                                <td><span class="badge bg-primary">${e.courseCode}</span></td>
                                <td>${e.courseTitle}</td>
                                <td class="small text-muted">${e.formattedEnrollmentDate}</td>
                                <td><span class="badge bg-success">${e.status}</span></td>
                                <td class="text-end">
                                    <form method="POST" action="${pageContext.request.contextPath}/drop-enrollment" 
                                          onsubmit="return confirm('Drop enrollment?');" class="d-inline">
                                        <input type="hidden" name="enrollmentId" value="${e.id}">
                                        <input type="hidden" name="action" value="drop">
                                        <input type="hidden" name="redirectUrl" value="/roster">
                                        <button type="submit" class="btn btn-outline-danger btn-sm">
                                            <i class="bi bi-trash"></i> Drop
                                        </button>
                                    </form>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </div>
        </div>
    </c:otherwise>
</c:choose>

<jsp:include page="common/footer.jsp"/>
