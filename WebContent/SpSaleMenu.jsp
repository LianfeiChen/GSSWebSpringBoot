<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="/WEB-INF/mitac-tag.tld" prefix="mtag"%>

<html>
<head>
<title>
MenuInstruction
</title>
<%@ include file="/Header.jsp"%>
<!--css -->
<%@ include file="/Header/StyleJSHeader.jsp"%>


 <style>
 table{
 	margin-left:auto;
 	margin-right:auto;
 	border-width: 0px;
 }
 </style>
</head>
<body>
<!-- add header  -->
<%@ include file="/Header/cssBodyHeader.inc"%>
<div class="support_menu">

<table  id="MenuInstruction"   class="normal">
	<tr>
     <td height="35" style="border-style: none; border-width: medium"><h2><b style="text-decoration: underline;"><mtag:message key="WEB.MenuItem"/></b></h2></td>
	</tr>

   <tr>
     <td height="35" style="border-style: none; border-width: medium"><font face="Arial" size=2 ><a  href="/WEB/m7490Action.do?sub=Web"><mtag:message key="WEB.SPORDERINQUIRY"/></a></font></td>
   </tr>
 
 </table>

</div>
<!-- add footer -->
 <%@ include file="/Header/cssBodyFooter.inc"%>        

</body>
</html>
