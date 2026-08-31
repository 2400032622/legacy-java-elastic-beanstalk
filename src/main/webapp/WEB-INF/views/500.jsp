<%@ page contentType="text/html;charset=UTF-8" language="java" isErrorPage="true" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="pageTitle" value="Internal Server Error" scope="request"/>
<jsp:include page="common/header.jsp"/>

<div class="text-center py-5">
    <div class="display-1 fw-bold text-danger mb-2">500</div>
    <h3 class="fw-bold mb-3">Internal Processing Error</h3>
    <p class="text-muted mb-4">An unexpected server error occurred while handling your request.</p>
    <div class="card card-custom mx-auto mb-4 text-start" style="max-width: 600px;">
        <div class="card-body bg-light rounded">
            <h6 class="fw-bold text-danger mb-2">Error Details:</h6>
            <pre class="small text-muted mb-0"><code><c:out value="${pageContext.exception.message != null ? pageContext.exception.message : 'Unknown Server Exception'}"/></code></pre>
        </div>
    </div>
    <a href="${pageContext.request.contextPath}/home" class="btn btn-primary">
        <i class="bi bi-house-door me-1"></i> Return to Home
    </a>
</div>

<jsp:include page="common/footer.jsp"/>
