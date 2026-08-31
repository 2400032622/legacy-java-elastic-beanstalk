<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="pageTitle" value="Student Management" scope="request"/>
<jsp:include page="common/header.jsp"/>

<div class="d-flex flex-wrap justify-content-between align-items-center mb-4">
    <div>
        <h2 class="fw-bold mb-1"><i class="bi bi-people-fill text-primary me-2"></i>Student Management</h2>
        <p class="text-muted mb-0">Manage registered students, view academic profiles, and register new candidates.</p>
    </div>
    <div>
        <button type="button" class="btn btn-primary" data-bs-toggle="modal" data-bs-target="#addStudentModal">
            <i class="bi bi-person-plus-fill me-1"></i> Register New Student
        </button>
    </div>
</div>

<!-- Search Input -->
<div class="card card-custom mb-4">
    <div class="card-body">
        <form method="GET" action="${pageContext.request.contextPath}/students" class="row g-3">
            <div class="col-md-10">
                <div class="input-group">
                    <span class="input-group-text bg-light"><i class="bi bi-search"></i></span>
                    <input type="text" name="q" class="form-control" placeholder="Search by student name, ID, email, or department..." 
                           value="<c:out value='${searchQuery}'/>">
                </div>
            </div>
            <div class="col-md-2 d-grid">
                <button type="submit" class="btn btn-dark">Search</button>
            </div>
        </form>
    </div>
</div>

<!-- Student Records Table -->
<div class="card card-custom">
    <div class="card-header bg-white py-3 d-flex justify-content-between align-items-center">
        <h5 class="mb-0 fw-bold">Student Directory</h5>
        <span class="badge bg-primary">${students.size()} Students</span>
    </div>
    <div class="card-body p-0">
        <c:choose>
            <c:when test="${empty students}">
                <div class="text-center py-5 text-muted">
                    <i class="bi bi-person-x fs-1 d-block mb-2"></i>
                    <p class="mb-0">No students found. Try clearing your search query or register a new student.</p>
                </div>
            </c:when>
            <c:otherwise>
                <div class="table-responsive">
                    <table class="table table-hover align-middle mb-0">
                        <thead class="table-light">
                            <tr>
                                <th>#</th>
                                <th>Student ID</th>
                                <th>Full Name</th>
                                <th>Email</th>
                                <th>Department</th>
                                <th>Year Level</th>
                                <th>Enrolled Courses</th>
                                <th class="text-end">Actions</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach items="${students}" var="s" varStatus="status">
                                <tr>
                                    <td>${status.index + 1}</td>
                                    <td><span class="badge bg-light text-dark border fw-bold">${s.studentId}</span></td>
                                    <td class="fw-semibold"><c:out value="${s.fullName}"/></td>
                                    <td class="text-muted"><c:out value="${s.email}"/></td>
                                    <td><span class="badge badge-dept">${s.department}</span></td>
                                    <td><span class="small text-muted">${s.yearLevelDisplay}</span></td>
                                    <td>
                                        <a href="${pageContext.request.contextPath}/roster?studentId=${s.id}" class="badge bg-info text-dark text-decoration-none">
                                            ${studentEnrollmentCounts[s.id]} Active
                                        </a>
                                    </td>
                                    <td class="text-end">
                                        <div class="btn-group btn-group-sm">
                                            <a href="${pageContext.request.contextPath}/enroll?studentId=${s.id}" class="btn btn-outline-success" title="Enroll in course">
                                                <i class="bi bi-plus-circle"></i>
                                            </a>
                                            <a href="${pageContext.request.contextPath}/roster?studentId=${s.id}" class="btn btn-outline-info" title="View Schedule">
                                                <i class="bi bi-eye"></i>
                                            </a>
                                            <form method="POST" action="${pageContext.request.contextPath}/student-delete" 
                                                  onsubmit="return confirm('Are you sure you want to delete ${s.fullName}? This will also remove their course enrollments.');" 
                                                  class="d-inline">
                                                <input type="hidden" name="id" value="${s.id}">
                                                <input type="hidden" name="action" value="delete">
                                                <button type="submit" class="btn btn-outline-danger btn-sm" title="Delete Student">
                                                    <i class="bi bi-trash"></i>
                                                </button>
                                            </form>
                                        </div>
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

<!-- Modal: Register New Student -->
<div class="modal fade" id="addStudentModal" tabindex="-1" aria-labelledby="addStudentModalLabel" aria-hidden="true">
    <div class="modal-dialog">
        <div class="modal-content">
            <form method="POST" action="${pageContext.request.contextPath}/student-add">
                <div class="modal-header">
                    <h5 class="modal-title fw-bold" id="addStudentModalLabel">
                        <i class="bi bi-person-plus-fill text-primary me-2"></i>Register New Student
                    </h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                </div>
                <div class="modal-body">
                    <div class="mb-3">
                        <label class="form-label fw-semibold">Student ID Code <span class="text-danger">*</span></label>
                        <input type="text" name="studentId" class="form-control" placeholder="e.g. STU-2024-009" required>
                        <div class="form-text">Must be unique across the institution.</div>
                    </div>
                    <div class="mb-3">
                        <label class="form-label fw-semibold">Full Name <span class="text-danger">*</span></label>
                        <input type="text" name="fullName" class="form-control" placeholder="e.g. Maya Lin" required>
                    </div>
                    <div class="mb-3">
                        <label class="form-label fw-semibold">Email Address <span class="text-danger">*</span></label>
                        <input type="email" name="email" class="form-control" placeholder="e.g. maya.lin@university.edu" required>
                    </div>
                    <div class="mb-3">
                        <label class="form-label fw-semibold">Department <span class="text-danger">*</span></label>
                        <select name="department" class="form-select" required>
                            <option value="Computer Science">Computer Science</option>
                            <option value="Mathematics">Mathematics</option>
                            <option value="Physics">Physics</option>
                            <option value="Business">Business</option>
                            <option value="Engineering">Engineering</option>
                        </select>
                    </div>
                    <div class="mb-3">
                        <label class="form-label fw-semibold">Academic Year Level <span class="text-danger">*</span></label>
                        <select name="yearLevel" class="form-select" required>
                            <option value="1">1st Year (Freshman)</option>
                            <option value="2">2nd Year (Sophomore)</option>
                            <option value="3">3rd Year (Junior)</option>
                            <option value="4">4th Year (Senior)</option>
                        </select>
                    </div>
                </div>
                <div class="modal-footer">
                    <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cancel</button>
                    <button type="submit" class="btn btn-primary">Register Student</button>
                </div>
            </form>
        </div>
    </div>
</div>

<jsp:include page="common/footer.jsp"/>
