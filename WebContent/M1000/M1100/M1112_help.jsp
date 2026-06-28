<%@ include file="/Header/TagHeader.jsp"%>
<html>
<head>
<title>WebRMA Help: Retrieve password</title>
<%@ include file="/Header/StyleJSHeader.jsp"%>
 
<SCRIPT type="text/javascript">
	function validMail(name, value) {
		var atIndex = value.indexOf('@');
		var dotIndex = value.indexOf('.', atIndex);
		var flag = true;
		var theSub = value.substring(0, dotIndex + 1);
		if ((atIndex < 1) || (atIndex != value.lastIndexOf('@'))
				|| (dotIndex < atIndex + 2) || (value.length <= theSub.length)) {
			flag = false;
			alert(name + " isn't a valid email address!");
		} else
			flag = true;
		return (flag);
	}

	function checkform() {
		if (!validMail("this email", document.all.email.value)) {
			document.all.email.focus();
			return false;
		}
		disableAllButtons();
		return true;
	}
</SCRIPT>
<style>
td{
padding:5px;
}
</style>
</head>

<body>
	<%@ include file="/Header/cssBodyHeader.inc"%>
	<c:if test="${not empty errorMessage}"> 
	<div class="errorMessage">${errorMessage}</div>
	</c:if>	
	<form method=POST action="${ctx}/M1112action.do?method=send" onsubmit="return checkform()">
		<table style="border: 0px; border-spacing: 0px;">
			<tr>
				<td colspan=2><font face=Arial size=2 color=0000FF><b><mtag:message key="WEB.M1112.Desc1" />?</b></font></td>
			</tr>
			<tr>
				<td><font face=Arial size=2>&nbsp;<mtag:message key="WEB.M1112.Desc2" />&nbsp;email:
				</font></td>
				<td><font face=Arial size=2> <input type="text" name="email" size=45>
				</font></td>
			</tr>
			<tr>
				<td><img src="${ctx}/getacCaptcha.png"  /> </td>
				<td style="vertical-align:bottom;"><input type="text" name="captchaId" size=45></td>
			</tr>
			
			<tr>
				<td colspan=2 align=center ><input type="submit" class="buttonleg" value="<mtag:message key="WEB.M1112.Desc3"/>" name="Get"></td>
			</tr>
		</table>
	</form> 

</body>
</html>
