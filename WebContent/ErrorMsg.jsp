<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import ="com.mitac.utils.NullTranslator" %>
<html>
<head>
<title>
Error Message
</title>
</head>
<body bgcolor="#ffffff">
<%=NullTranslator.avoidNull((String)request.getAttribute("message"))%>
</body>
</html>
