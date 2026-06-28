<%@ page contentType="text/html; charset=UTF-8" %>
<%@ include file="/Header/TagHeader.jsp"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<html>
<head>
<title>
DB_error
</title>
<body bgcolor="#ffffff">
<h1>
</h1>
 
<form method="post">
<table style="margin-left:auto;  	margin-right:auto; width: 60%"  border="1" class="thin"  >
  <tr align = "center">
    <td class="heading">
      <div align="center"><bean:message key="error.syserrortitle"/> </div>
  </tr>
  <tr align = "center">
    <td class="oddfield"><div align="center"><bean:message key="${error_type}"/>&nbsp;</div></td>
  </tr>
 
  <tr  align = "center">
      <td class="evenfield"><div align="center"><bean:message key="${DB_message}"/>&nbsp; </div></td>
 </tr>
  <tr  align = "center">
      <td class="evenfield"><div align="center"><bean:message key="error.sys_hint"/>&nbsp; </div></td>
 </tr>
   <tr  align = "center"><td class="oddfield">
     <div align="center"><a href = "#" onClick = "history.back();">BACK</a> </div>
    </tr>
       <tr align = "center"><td class="footer">&nbsp;</tr>
     </table>
</form>
</body>
</html>
