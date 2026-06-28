<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="com.mitac.utils.ConfigSet" %>
<%@ page import="com.mitac.utils.ConfigSetfile" %>
<%
ConfigSet.clearList();
ConfigSetfile.DB_UserName= new ConfigSet().getConfig("DB_UserName");
ConfigSetfile.DB_PassWord=new ConfigSet().getConfig("DB_PassWord");
ConfigSetfile.DB_URL= new ConfigSet().getConfig("DB_URL");
out.println("DB_URL="+ConfigSetfile.DB_URL);
%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
<title>GSS</title>
</head>
<body>
Config files Reloaded.
</body>
</html>
