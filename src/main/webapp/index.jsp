<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>VideoShare - Home</title>
</head>
<body>
<%
    String user = (String)session.getAttribute("user");
%>
<h1>Welcome to VideoShare</h1>
<p>
    <% if (user == null) { %>
        <a href="<%=request.getContextPath()%>/login">Login</a> |
        <a href="<%=request.getContextPath()%>/register">Register</a>
    <% } else { %>
        Logged in as <b><%=user%></b> |
        <a href="<%=request.getContextPath()%>/upload">Upload Video</a> |
        <a href="<%=request.getContextPath()%>/logout">Logout</a>
    <% } %>
</p>
<p>
    <a href="<%=request.getContextPath()%>/list">Browse Public Videos</a>
</p>
</body>
</html>