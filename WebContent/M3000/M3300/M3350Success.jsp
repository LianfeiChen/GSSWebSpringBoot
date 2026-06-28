<%@ include file="/Header/TagHeader.jsp"%>
<html>
<head>
<title>m3350 Register RMA</title>
<%@ include file="/Header/StyleJSHeader.jsp"%>



</head>
<script type="text/javascript">
	function doBack() {
		document.forms[0].sub.value = "return";
		document.forms[0].target = "_self";
	}
</script>

<body bgcolor="#FFFFFF">
	<html:form method="post" action="/M3350Action">
		<br>
		<br>
		<div align="center">
			<table border="1" class="normal">
				<tr class="header" align="center">
					<td align="center" nowrap><div align="center"><mtag:message key="WEB.No"/></div></td>
					<td align="center" nowrap><div align="center"><mtag:message key="WEB.RMANo"/></div></td>
					<td align="center" nowrap><div align="center"><mtag:message key="WEB.CustomerReferNo"/></div></td>
					<td align="center" nowrap><div align="center"><mtag:message key="WEB.SymptomDescription"/></div></td>
					<td align="center" nowrap><div align="center">Getac<mtag:message key="WEB.SN"/></div></td>
					<td align="center" nowrap><div align="center"><mtag:message key="WEB.MenuItem.Description"/></div></td>
					<td align="center" nowrap><div align="center"><mtag:message key="WEB.WarrantyStatus"/></div></td>
				</tr>
				<c:if test="${empty m3350ActionForm.rmaList}">
					<tr class="subheading" align="center">
						<td colspan="7" align="center"><mtag:message key="WEB.NoRecord"/></td>
					</tr>
				</c:if>
				<c:if test="${not empty m3350ActionForm.rmaList}">
					<c:forEach items="${m3350ActionForm.rmaList}" var="item" varStatus="itemIndex">
						<tr align="center">
							<c:if test="${item['class'].simpleName != 'String'}">
							<td height="21"><div align="center">&nbsp;${itemIndex.count}</div></td>
							<td align="center">${item.rma_line_sys_id}</td>
							<td align="center"><div align="center">&nbsp;${item.tracking_number}</div></td>
							<td align="center"><div align="center">&nbsp;${item.symptomName}</div></td>
							<td align="center"><div align="center">&nbsp;${item.serialnumber}</div></td>
							<td align="center"><div>&nbsp;${item.description}</div></td>
							<c:if test="${item.warranty==0}">
								<td align="center">IW</td>
							</c:if>
							<c:if test="${item.warranty==1}">
								<td align="center">OOW</td>
							</c:if>
							</c:if>
							
							<c:if test="${item['class'].simpleName == 'String'}">
								<td align="center" colspan="7"><div align="center">&nbsp;${item}</div></td>
							</c:if>
						</tr>
					</c:forEach>
				</c:if>
			</table>
		</div>
		<div align="center">
			<input type="submit" name="Submit2" value="<mtag:message key="WEB.Return"/>" class="buttonleg"
			onclick="doBack();">
		</div>
		<input type="hidden" name="sub">
	</html:form>
</body>
</html>
