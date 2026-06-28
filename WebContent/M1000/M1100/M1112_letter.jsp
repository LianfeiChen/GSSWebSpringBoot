<%@ page contentType="text/html; charset=UTF-8"%>
<%@taglib uri="/WEB-INF/mitac-tag.tld" prefix="mtag"%>
<HTML>
<HEAD>
<TITLE></TITLE>
<META HTTP-EQUIV="Pragma" CONTENT="no-cache">
<META HTTP-EQUIV="Cache-Control" CONTENT="no-cache">
<META HTTP-EQUIV="Expires" CONTENT=0>
<META http-equiv="Content-Type" content="text/html; charset=UTF-8">
<style>
a.link2 {
	color: #fff;
	text-decoration: none;
	font-family: Helvetica, Arial, sans-serif;
	font-size: 16px;
	color: #fff;
	border-radius: 4px;
}
</style>
</HEAD>
<body>
	<div style="width: 600px; margin: auto;">
		<B> <mtag:message key="WEB.PRS.MAIL.DEAR" />
				&nbsp;&nbsp;${M1112ActionForm.customerName},</B> <BR> <BR>
		<mtag:message key="WEB.M1112.RESET_STATE1" />
		<div>
			<mtag:message key="WEB.USERID" />: ${M1112ActionForm.userId}
			<table cellpadding="0" cellspacing="0" border="0" align="center" width="200" height="50">
				<tbody>
				 
					<tr>
						<td  bgcolor="#d74b00" align="center" style="border-radius: 4px;" height="50">
							<div class="contentEditableContainer contentTextEditable" >
								<div class="contentEditable" align="center">
									<a target="_blank"
										href="https://rma.getac.com/WEB/M1112action.do?method=layoutResetPassword&resetCode=${M1112ActionForm.resetCode}&empSysId=${M1112ActionForm.empSysId}"
										class="link2"><mtag:message key="WEB.Reset" /> <mtag:message key="WEB.Password" /></a>
								</div>
							</div>
						</td>
					</tr>
				</tbody>
			</table>
		</div>
		<mtag:message key="WEB.M1112.RESET_STATE2" />
		<BR> <BR>
		<BR> Sincerely<br>
		<br> Getac Service Team
	</div>
</body>
</HTML>