<%@ page contentType="text/html;charset=UTF-8" language="java" isErrorPage="true" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="pageTitle" value="Page Not Found" scope="request"/>
<jsp:include page="common/header.jsp"/>

<div class="text-center py-5">
    <div class="display-1 fw-bold text-muted mb-2">404</div>
    <h3 class="fw-bold mb-3">Resource or Page Not Found</h3>
    <p class="text-muted mb-4">The requested page or endpoint could not be located on the server.</p>
    <a href="${pageContext.request.contextPath}/home" class="btn btn-primary">
        <i class="bi bi-house-door me-1"></i> Return to Home
    </a>
</div>

<jsp:include page="common/footer.jsp"/>
