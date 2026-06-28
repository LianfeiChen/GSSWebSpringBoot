<%@ page contentType="text/html; charset=UTF-8"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<title>Show PN Pictures</title>
<%@ include file="/Header.jsp"%>
</head>
<body>
	<logic:notEmpty property="pictureIdVector" name="showPNPictureForm">
		<logic:iterate id="item" indexId="itemIndex"
			property="pictureIdVector" name="showPNPictureForm">
		 <center>
				<img src="/MSS/downloadFileAction.do?ID=<bean:write name="item" property="FILE_ID"/>" /><br><br>
		 </center>
		</logic:iterate>
	</logic:notEmpty>

</body>
</html>