
<%@ include file="/Header/TagHeader.jsp"%>
<html>
<head>
<%@ include file="/Header/StyleJSHeader.jsp"%>
<%@ include file="/Header/CalendarHeader.jsp"%>
<%@ include file="/Header/JQueryValidationHeader.jsp"%>
</head>
<script type="text/javascript">
function disableEnter(event){
	var keyCode = event.keyCode?event.keyCode:event.which?event.which:event.charCode;
	if (keyCode ==13){
		onSearch();
	}
	}

	function downloadADTList() {
		document.forms[0].sub.value = "exportADTMWSN";
		document.forms[0].submit();
	}
	function onSearch() {
		document.forms[0].sub.value = "search";
		document.forms[0].submit();
	}
</script>
<body style="font-family: Arial">
	<html:form styleId="m8136ActionForm" action="/m8136Action"
		method="post">
		<c:if
			test="${m8136ActionForm.sub == 'doSearch'|| m8136ActionForm.sub == 'search'}">
			<div align="center">
				<table style="width: 300px; border: 0px;" class="normal mr_ml_auto">
					<tr>
						<td></td>
						<td></td>
					</tr>
					<tr>
						<td><font size="3">SN:</font></td>
						<td><input type="text" name="sn" id="sn" onkeydown="return disableEnter(event)"></td>
					</tr>
				</table>
				<p>
					<input type="button" value='<mtag:message key="WEB.Search" />' name="buttonSearch"
						class="buttonleg" onclick="onSearch()"/>
				</p>
			</div>
		</c:if>
		<br><br>
		<c:if test="${not empty m8136ActionForm.snList }">
			<div align="center">
				<table BORDER='1' class="normal">
					<tr align="center" class="subheading">
						<td nowrap><mtag:message key="WEB.No" /></td>
						<td nowrap><mtag:message key="WEB.Serial_Number" /></td>
						<td nowrap>Unit Warranty Expiry Date</td>
						<td nowrap>Battery Warranty Expiry Date</td>
					</tr>
					<c:forEach items="${m8136ActionForm.snList}" var="item"
						varStatus="itemIndex" end="99">
						<tr align="center">
							<td align="center">${itemIndex.count}</td>
							<td align="center">${item.SERIAL_NUMBER}</td>
							<td align="center"><fmt:formatDate type="date"
									value="${item.WARRANTY_EXPIRED_DATE}" /></td>
							<td align="center"><fmt:formatDate type="date"
									value="${item.BATTERY_EXPIRY_DATE}" /></td>
						</tr>
					</c:forEach>
				</table>
			</div>
			<div style="text-align: center">
				<c:if test="${fn:length(m8136ActionForm.snList)>100}">
					<div style="text-align: center">
						<font color="red" size="2"><b>Report results are more
								than 100 items.You can download them as Excel format.</b></font> <br>
						<input type="button" value='<mtag:message key="WEB.Download" />'
							class="buttonleg" onclick="downloadADTList()" />
					</div>
				</c:if>

			</div>
		</c:if>

		<c:if test="${empty  m8136ActionForm.snList && m8136ActionForm.sub == 'search'}">
			<div style="text-align: center">
				<font color="red"> <b><mtag:message key="WEB.NoRecord" /></b></font>
			</div>
		</c:if>
		<input type="hidden" name="sub">
	</html:form>
</body>
</html>