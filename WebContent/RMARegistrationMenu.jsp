<%@ include file="/Header/TagHeader.jsp"%>
<html>
<head>
<title>RMA Registration</title>
<%@ include file="/Header/StyleJSHeader.jsp"%>
<style>
h2 {
	text-decoration: underline
}

td {
	text-align: left;
}
</style>

</head>
<body bgcolor="#FFFFFF">
	<!--Submenu Container-->
	<%@ include file="/Header/cssBodyHeader.inc"%>
	<div class="support_menu">

		<table class="normal" style="min-width: 500px">
			<tr>
				<td width="40%" height="35"><h2>
						<b> <mtag:message key="WEB.MenuItem" />
						</b>
					</h2></td>
				<td><h2>
						<b> <mtag:message key="WEB.MenuItem.Description" />
						</b>
					</h2></td>
			</tr>



			<tr>
				<td width="40%" height="35"><a
					href="/WEB/M3347Action.do?sub=INIT"> <mtag:message
							key="WEB.RegisterRMA" /> (RTB)
				</a></td>
				<td><mtag:message key="WEB.MenuItem.RMADESC" /></td>
			</tr>
			<c:if test="${is_AES_COUNTRY=='YES'}">
				<tr>
					<td width="40%" height="35"><a
						href="/WEB/M3347Action.do?sub=INIT_AES"> <mtag:message key="WEB.RegisterRMA" /> (AES)
					</a></td>
					<td><mtag:message key="WEB.MenuItem.AESRMADESC" /></td>
				</tr>

			</c:if>
			<c:if test="${iSCARSERVICE_COUNTRY=='YES'}">
				<!-- show car service rma apply option if customer has car service option -->
				<tr>
					<td width="40%" height="35"><a
						href="/WEB/M3347Action.do?sub=INITCARRMA"> <mtag:message key="WEB.RegisterRMA" /> (CAR)
					</a></td>
					<td><mtag:message key="WEB.MenuItem.CARRMADESC" /></td>
				</tr>
				<tr>
					<td width="40%" height="35" align=left><a
						href="${ctx}/M3350Action.do?sub=INIT" target="content"><mtag:message key="WEB.RegisteMultiple"/> RMA (RTB)</a></td>
					<td align=left><mtag:message key="WEB.RegisteMultiple"/> RMA (RTB)</td>
				</tr>
			</c:if>
			<c:if test="${is_DOA_UPGRADE_COUNTRY=='YES'}">
				<tr>
					<td width="40%" height="35"><a
						href="/WEB/M3347Action.do?sub=INIT_DOA_UPGRADE"> <mtag:message key="WEB.RegisterDOAUpgrade" /></a></td>
					<td><mtag:message key="WEB.MenuItem.DOAUpgradeDESC" /></td>
				</tr>
			</c:if>


		</table>

	</div>
	<%@ include file="/Header/cssBodyFooter.inc"%>


</body>
</html>
