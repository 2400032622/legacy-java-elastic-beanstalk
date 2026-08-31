<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="pageTitle" value="Course Directory" scope="request"/>
<jsp:include page="common/header.jsp"/>

<div class="d-flex flex-wrap justify-content-between align-items-center mb-4">
    <div>
        <h2 class="fw-bold mb-1"><i class="bi bi-journal-bookmark-fill text-primary me-2"></i>Academic Course Directory</h2>
        <p class="text-muted mb-0">Browse university courses, check live seat availability, and view rosters.</p>
    </div>
    <div>
        <a href="${pageContext.request.contextPath}/enroll" class="btn btn-primary">
            <i class="bi bi-plus-circle me-1"></i> Enroll in Course
        </a>
    </div>
</div>

<!-- Search & Department Filters -->
<div class="card card-custom mb-4">
    <div class="card-body">
        <form method="GET" action="${pageContext.request.contextPath}/courses" class="row g-3">
            <div class="col-md-7">
                <div class="input-group">
                    <span class="input-group-text bg-light"><i class="bi bi-search"></i></span>
                    <input type="text" name="q" class="form-control" placeholder="Search by course code, title, or instructor..." 
                           value="<c:out value='${searchQuery}'/>">
                </div>
            </div>
            <div class="col-md-3">
                <select name="dept" class="form-select">
                    <option value="ALL" ${selectedDept == 'ALL' ? 'selected' : ''}>All Departments</option>
                    <c:forEach items="${departments}" var="d">
                        <option value="${d}" ${selectedDept == d ? 'selected' : ''}>${d}</option>
                    </c:forEach>
                </select>
            </div>
            <div class="col-md-2 d-grid">
                <button type="submit" class="btn btn-dark">Filter</button>
            </div>
        </form>
    </div>
</div>

<!-- Course Cards Grid -->
<c:choose>
    <c:when test="${empty courses}">
        <div class="alert alert-info text-center py-5 shadow-sm">
            <i class="bi bi-search fs-1 d-block mb-3 text-muted"></i>
            <h5>No courses found matching your criteria.</h5>
            <p class="text-muted mb-3">Try adjusting your search terms or department filter.</p>
            <a href="${pageContext.request.contextPath}/courses" class="btn btn-outline-primary btn-sm">Clear Filters</a>
        </div>
    </c:when>
    <c:otherwise>
        <div class="row g-4">
            <c:forEach items="${courses}" var="c">
                <div class="col-lg-4 col-md-6">
                    <div class="card card-custom h-100 d-flex flex-column">
                        <div class="card-body">
                            <div class="d-flex justify-content-between align-items-start mb-2">
                                <span class="badge bg-primary fs-6">${c.code}</span>
                                <span class="badge badge-dept">${c.department}</span>
                            </div>
                            <h5 class="card-title fw-bold mb-2">
                                <a href="${pageContext.request.contextPath}/course-detail?id=${c.id}" class="text-decoration-none text-dark">
                                    <c:out value="${c.title}"/>
                                </a>
                            </h5>
                            <p class="card-text text-muted small mb-3">
                                <c:out value="${c.description}"/>
                            </p>

                            <div class="small mb-3">
                                <div class="text-secondary mb-1">
                                    <i class="bi bi-person-badge me-1"></i><strong>Instructor:</strong> <c:out value="${c.instructor}"/>
                                </div>
                                <div class="text-secondary">
                                    <i class="bi bi-award me-1"></i><strong>Credits:</strong> ${c.credits} credit hours
                                </div>
                            </div>

                            <!-- Seat Capacity Progress Bar -->
                            <div class="mb-2">
                                <div class="d-flex justify-content-between small text-muted mb-1">
                                    <span>Capacity</span>
                                    <span class="fw-semibold">${c.enrolledCount} / ${c.capacity} (${c.availableSeats} seats left)</span>
                                </div>
                                <div class="progress progress-thin">
                                    <c:set var="pct" value="${(c.enrolledCount * 100) / c.capacity}"/>
                                    <div class="progress-bar ${pct >= 100 ? 'bg-danger' : (pct >= 70 ? 'bg-warning' : 'bg-success')}" 
                                         role="progressbar" style="width: ${pct}%;" aria-valuenow="${pct}" aria-valuemin="0" aria-valuemax="100">
                                    </div>
                                </div>
                            </div>
                        </div>

                        <div class="card-footer bg-white border-top-0 d-flex justify-content-between align-items-center pt-0 pb-3">
                            <a href="${pageContext.request.contextPath}/course-detail?id=${c.id}" class="btn btn-outline-secondary btn-sm">
                                <i class="bi bi-info-circle me-1"></i> Details
                            </a>
                            <c:choose>
                                <c:when test="${c.full}">
                                    <span class="badge bg-danger">Full</span>
                                </c:when>
                                <c:otherwise>
                                    <a href="${pageContext.request.contextPath}/enroll?courseId=${c.id}" class="btn btn-success btn-sm">
                                        <i class="bi bi-person-plus me-1"></i> Enroll
                                    </a>
                                </c:otherwise>
                            </c:choose>
                        </div>
                    </div>
                </div>
            </c:forEach>
        </div>
    </c:otherwise>
</c:choose>

<jsp:include page="common/footer.jsp"/>
