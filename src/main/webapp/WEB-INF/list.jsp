<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="org.example.videoshareweb01.model.Video" %>
<!DOCTYPE html>
<html>
<head><title>Videos</title></head>
<body>
<h1>Public Videos</h1>
<ul>
<% for (Object o : (java.util.Collection)request.getAttribute("videos")) { Video v = (Video)o; %>
    <li>
        <a href="<%=request.getContextPath()%>/video?id=<%=v.getId()%>"><%=v.getTitle()%></a>
        by <%=v.getOwner()%>
    </li>
<% } %>
</ul>
<a href="<%=request.getContextPath()%>/">Home</a>
</body>
</html>

