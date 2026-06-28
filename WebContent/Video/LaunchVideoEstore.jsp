<%@ page import="com.mitac.utils.*"%>
<!DOCTYPE HTML>
<html>
<head>
</head>
<body onload="document.forms[0].submit();">
<%
	request.setAttribute("GVS_ID",  new ConfigSet().getConfig("GVS_SYS_ID"));
%>
<form  action="/eShop/items.html" method="post">
<input type="hidden" name="home" value="home" />
<input type="hidden" name="MERCHANT_ID" value="${GVS_ID}" />
<input type="hidden" name="CUSTOMER_ID" value="${com_sys_id}"/>
<input type="hidden" name="EMP_SYS_ID" value="${emp_sys_id}"/>
</form>
</body>
</html>