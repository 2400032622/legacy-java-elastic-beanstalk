<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    // Redirect root requests to the /home servlet controller
    response.sendRedirect(request.getContextPath() + "/home");
%>
