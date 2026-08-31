<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    </div><!-- /.container -->
</main>

<footer class="text-center py-4 border-top">
    <div class="container">
        <div class="row align-items-center">
            <div class="col-md-6 text-md-start mb-2 mb-md-0">
                <span class="fw-bold text-white">Project ID:</span> 24CC3014-P037 | 
                <span class="fw-bold text-white">Team ID:</span> Y24-SAA-Team178
                <div class="small text-muted mt-1">
                    Elastic Beanstalk Deployment of a Legacy Java Application (Apache Tomcat)
                </div>
            </div>
            <div class="col-md-6 text-md-end">
                <div class="d-inline-flex gap-3 small">
                    <a href="${pageContext.request.contextPath}/health" target="_blank">
                        <i class="bi bi-heart-pulse me-1"></i>System Health
                    </a>
                    <a href="${pageContext.request.contextPath}/dashboard">
                        <i class="bi bi-cpu me-1"></i>Telemetry
                    </a>
                    <span class="text-muted">Java SE 11+ / Servlet 4.0</span>
                </div>
            </div>
        </div>
    </div>
</footer>

<!-- Bootstrap 5 Bundle with Popper -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
<!-- Application JS -->
<script src="${pageContext.request.contextPath}/static/js/main.js"></script>
</body>
</html>
