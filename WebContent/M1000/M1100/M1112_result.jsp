<%@ include file="/Header/TagHeader.jsp"%>
<html>
<head>
        <%@ include file="/Header/StyleJSHeader.jsp"%>

<title>M1112_result</title>
</head>
<body bgcolor="#ffffff">
	<c:if test="${not empty message}">
		<p align=center>
			<font color='Green'>Your password is updated successfully!</font>
		</p>
	</c:if>
	<c:if test="${'success'== result}">
		<c:if test="${'success'== mailResult}">
			<p align=center>
				<font color='Green'>An Email is sent to ${emailAddress} successfully!</font>
			</p>
		</c:if>
		<c:if test="${'fail'== mailResult}">
			<p align=center>
				<font color='red'>Mail was failed to send to ${emailAddress} !</font>
			</p>
		</c:if>
	</c:if>
	<c:if test="${'fail'== result}">
		<p align=center>
			<font color='red'>Unable to find the email address!</font></p>
	</c:if>
	<div style="text-align:center"><input type="button" class="buttonleg" value="Return" onclick="location.href='${ctx}/content.jsp'"/></div>
</body>
</html>
