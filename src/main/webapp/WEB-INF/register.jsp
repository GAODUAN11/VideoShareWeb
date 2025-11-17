<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head><title>Register</title></head>
<body>
<h1>Register</h1>
<% if (request.getAttribute("error") != null) { %>
    <div style="color:red"><%=request.getAttribute("error")%></div>
<% } %>
<form method="post" action="<%=request.getContextPath()%>/register">
    <label>Username: <input name="username"/></label><br/>
    <label>Password: <input type="password" name="password"/></label><br/>
    <button type="submit">Register</button>
</form>
<a href="<%=request.getContextPath()%>/login">Login</a>
</body>
</html>

