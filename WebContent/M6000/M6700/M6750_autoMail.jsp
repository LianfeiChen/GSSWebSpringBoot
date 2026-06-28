<%@ include file="/Header/TagHeader.jsp"%>
<html>
<head>
<title></title>



<%@ include file="/Header/StyleJSHeader.jsp"%>
</head>
<body bgcolor="#ffffff">



	${m6750ActionForm.strMessage}
	<br>

	<table style="border-spacing: 0px; width: 800px; margin-right: auto; margin-left: auto;" border="1" class="normal">
		<tr class="header">
			<td colspan="2">RMA Quotation</td>
		</tr>
		<tr class="oddfield">
			<td align="center" width="25%">Action</td>
			<td align="left">${m6750ActionForm.strAction}</td>
		</tr>
		<c:if test="${not empty m6750ActionForm.tableQuotationEmail}">
			<c:forEach items="${m6750ActionForm.tableQuotationEmail}" var="item" varStatus="itemIndex">
				<tr class="oddfield">
					<td align="center" width="25%">Customer Ship Name</td>
					<td align="left">${item.CUSTOMER_NAME}</td>
				</tr>
				<tr class="oddfield">
					<td align="center">Quotation#</td>
					<td align="left">${item.QUOTATION_SYS_ID}</td>
				</tr>
				<tr class="oddfield">
					<td align="center">Quotation Date</td>
					<td align="left">${item.QUOT_DATE}</td>
				</tr>
				<tr class="oddfield">
					<td align="center">RMA#</td>
					<td align="left">${item.RMA_LINE_SYS_ID}</td>
				</tr>
				<tr class="oddfield">
					<td align="center">Payment Term</td>
					<td align="left">${item.PAYMENT_TERM}</td>
				</tr>
				<tr class="oddfield">
					<td align="center">Total Amount</td>
					<td align="left">${item.CURRENCY}${item.TOTAL_COST}</td>
				</tr>
				<tr class="oddfield">
					<td align="center">Serial Number</td>
					<td align="left">${item.SERIAL_NUMBER}</td>
				</tr>
				<tr class="oddfield">
					<td align="center">Action by</td>
					<td align="left">${item.UPDATE_USER}</td>
				</tr>
				<tr class="oddfield">
					<td align="center">Customer Comments</td>
					<td align="left">${item.CUSTOMER_COMMENT}</td>
				</tr>
				<tr class="oddfield">
					<td align="center">Tech Comments</td>
					<td align="left">${item.TECH_COMMENTS}</td>
				</tr>

				<tr class="oddfield">
					<td align="center">Quotation Remark to Customer</td>
					<td align="left">${item.QUOT_REMARK}</td>
				</tr>
			</c:forEach>
		</c:if>
	</table>
	<br>

	<hr />
	<!--font color="red">*Amount is before shipping fee are applied</font-->
	<br>Please send information to customer service on payment method &amp; shipment method for this unit's RMA service. We will continue repair after all financial matters are settled. Thank You.
	<br> Hotline: ${m6750ActionForm.strHotline}
	<br> Email: ${m6750ActionForm.strSendtoEmail}

	<hr />
</body>
</html>
