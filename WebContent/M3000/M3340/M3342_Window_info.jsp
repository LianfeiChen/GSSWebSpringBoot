<%@ page contentType="text/html; charset=UTF-8"%>
<%
	/**
	 * <p>Title:M3342 Submit RMA </p>
	 * <p>Description: M3343 Web RMA Apply</p>
	 * <p>Copyright: Copyright (c) 2010-4-8</p>
	 * <p>Company: </p>
	 * @author willy
	 * @version 1.0
	 */
%>
<html>
<head>
<%@ include file="/Header.jsp"%>
<link href="${ctx}/scripts/epstyle.css" rel="stylesheet" type="text/css">
</head>
<body bgcolor="#ffffff">



	<table border="1" style="border-spacing: 0px; width: 760px; margin-right: auto; margin-left: auto;" class="normal">
		<tr>
			<td align="left">RMA warranty will be calculated by SN <span style="text-decoration: underline;">${M3342ActionForm.serialNumber}</span>.<br>
			<br> RMA Application result:<br> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; Your RMA: ${M3342ActionForm.rmaNo} was
				registered in the system, Please wait Getac Service Window to process your RMA.
			</td>
		</tr>
	</table>
</body>
</html>
