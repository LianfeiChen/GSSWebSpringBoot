<%@ include file="/Header/TagHeader.jsp"%>
<html>
<head>
<title>M3345 Register BMW RMA </title>
<%@ include file="/Header/StyleJSHeader.jsp"%>
<%
	/**
	 * <p>Title:M3345 Register BMW RMA </p> 
	 * <p>Description: M3345 BMW Web RMA Apply</p>
	 * <p>Copyright: Copyright (c) 2004-9-21</p> <p>Company: </p>
	 *
	 * @author Kelvin
	 * @version 1.0
	 * @update date 01/21
	 */
%>



</head>
<BODY>
	<html:form action="/m3345Action" method="POST">
	<div align="center">
		<div style="width: 800px; text-align: left;">
			<FONT face=Arial size=2 color="blue"><mtag:message key="WEB.M3343RMASubmit.1" />&nbsp;&nbsp;<B>Customer</B>,</FONT><BR>
			<BR> <FONT face=Arial size=2>&nbsp;&nbsp;RMA#&nbsp;<B>${M3345ActionForm.rma_line_sys_id}</B>&nbsp; is
				created and Getac will send out a good ${M3345ActionForm.userCategoryName} to you soon.
			</FONT> <Br>
			<FONT face=Arial size=2>&nbsp;&nbsp;After you receive the good ${M3345ActionForm.userCategoryName}, Getac will
				arrange to collect the faulty one. </FONT><BR>
			<br> <Br> <FONT face=Arial size=2>&nbsp;&nbsp;Please feel free to contact our customer service
				hotline for any further questions. </FONT> <Br> <BR> <FONT face=Arial size=2>&nbsp;&nbsp;<mtag:message
					key="WEB.Approve.Department" /></FONT> <Br> <FONT face=Arial size=2>&nbsp;&nbsp;<mtag:message
					key="WEB.Approve.Hotline" />: ${M3345ActionForm.phone}
			</FONT> <Br> <FONT face=Arial size=2>&nbsp;&nbsp;<mtag:message key="WEB.Email" />: ${M3345ActionForm.email}
			</FONT><Br> <Br> <FONT face=Arial size=2>&nbsp;&nbsp;${M3345ActionForm.emailMessage} </FONT> <br />
			<br /> <FONT face=Arial size=3 color="blue"><B>RMA Detail:</B></FONT><BR>
			<br>

			<c:if test="${not empty M3345ActionForm.tableRMAInfo}">
				<c:set var="RMAInfo" value="${M3345ActionForm.tableRMAInfo}" />

				<table style="width: 600px; border: 1px solid black">
					<tr>
						<td align="left" width="25%">RMA No.</td>
						<td align="left" width="25%">${RMAInfo.RMA_LINE_SYS_ID}</td>
						<td align="left" width="25%">Getac Category</td>
						<td align="left" width="25%">${RMAInfo.BMW_CATEGORY}</td>
					</tr>
					<tr>
						<td align="left" width="25%">Getac Serial Number</td>
						<td align="left" width="75%" colspan="3">${RMAInfo.SERIAL_NUMBER}</td>
					</tr>
					<tr>
						<td align="left" width="25%">Symptom</td>
						<td align="left" width="75%" colspan="3">${RMAInfo.SYMPTOM_CODE}<br>${RMAInfo.SYMPTOM_DESC}</td>
					</tr>
				</table>
			</c:if>

			<BR>
		</div>
		<input type="button" value="Print" onclick="window.print()">&nbsp;&nbsp; <input type="button" value="Return"
			onclick="doReturn();"> <input type="hidden" name="sub" id="sub" />
	</div>

	</html:form>

	<script type='text/javascript'>
		function doReturn() {
			document.getElementById('sub').value = "INIT";
			document.forms[0].target = "_self";
			document.forms[0].action = "${ctx}/m3345Action.do";
			document.forms[0].submit();
		}
	</Script>
</BODY>
</html>
