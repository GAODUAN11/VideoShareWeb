<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head><title>Upload Video</title></head>
<body>
<h1>Upload Video</h1>
<% if (request.getAttribute("error") != null) { %>
    <div style="color:red"><%=request.getAttribute("error")%></div>
<% } %>
<form method="post" action="<%=request.getContextPath()%>/upload" enctype="multipart/form-data">
    <label>Title: <input name="title"/></label><br/>
    <label>Description:<br/><textarea name="description" rows="4" cols="50"></textarea></label><br/>
    <label>Visibility: <select name="visibility"><option value="public">Public</option><option value="private">Private</option></select></label><br/>
    <label>File: <input type="file" name="file" accept="video/*"/></label><br/>
    <button type="submit">Upload</button>
</form>
<a href="<%=request.getContextPath()%>/">Home</a>
</body>
</html>

