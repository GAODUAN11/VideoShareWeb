<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="org.example.videoshareweb01.model.Video" %>
<!DOCTYPE html>
<html>
<head><title>View Video</title></head>
<body>
<%
    Video v = (Video)request.getAttribute("video");
    String adSlot = (String)request.getAttribute("adSlot");
%>
<h1><%=v.getTitle()%></h1>
<p>By <%=v.getOwner()%></p>
<p><%=v.getDescription()%></p>
<!-- Video player (served from /uploaded) -->
<video width="640" controls>
    <source src="<%=request.getContextPath()%>/uploaded/<%=v.getFilename()%>" type="video/mp4">
    Your browser does not support the video tag.
</video>

<!-- Advertisement placeholder: integrates with ad platform later -->
<div id="ad-container">
    <%=adSlot%>
</div>

<a href="<%=request.getContextPath()%>/list">Back to list</a>
</body>
</html>
