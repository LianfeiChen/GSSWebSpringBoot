<%@page contentType="text/html;charset=UTF-8" language="java" %>
<%@page import="org.apache.struts.util.LabelValueBean"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.*"%>
<%@page import="org.apache.struts.*"%>



<html>
<head>
  <title>Reload Struts</title>
</head>
<body bgcolor="white">
<%
//org.apache.struts.actions.ac


ActionServlet as = (ActionServlet)request.getSession().getServletContext().getAttribute(Globals.ACTION_SERVLET_KEY);

as.destroy();

request.getSession().getServletContext().removeAttribute(Globals.REQUEST_PROCESSOR_KEY);
as.init();
out.print("Reloaded successfully");
//new PrintStream(response.getOutputStream()).println("Reload ok.");

%>

</body>
</html>
