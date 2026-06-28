
<%
	/**
	 * @author Abbie.Ai
	 * @version 1.0
	 * @Create Date：2004/10

	 * @check username whether be used
	 */
%>
<%@ page contentType="text/html; charset=UTF-8"%>
<%@ page import="MSS.Query.M1100.CheckUser"%>
<%@ page import="com.mitac.utils.NullTranslator"%>
<html>
<head>
<title>M1100 Add Company</title>
</head>
<%
	String com_id = NullTranslator.avoidNull(request.getParameter("comid"));
	com.mitac.db.DBBean db = com.mitac.db.DBBean.createInstance();
	db.getConnection();
	String username = NullTranslator.avoidNull(request.getParameter("username"));
	String useroldname = NullTranslator.avoidNull( request.getParameter("useroldname"));
	CheckUser checkUser = new CheckUser(db);
	checkUser.setCom_id(com_id);
	String flag = checkUser.checkName(username);
	String flag_emp = checkUser.checkEmpName(username);
	db.closeConnection();
%>
<SCRIPT type="text/javaScript">
parent.document.all.iframe1.src="";
<%if (flag.compareTo("1") == 0 || flag_emp.compareTo("1") == 0) {%>
  alert("Sorry!This User Name has existed!Please input again!");
  parent.document.forms[0].username.value="<%=useroldname%>";
	parent.document.forms[0].username.focus();
<%}%>
	
</SCRIPT>
</html>
