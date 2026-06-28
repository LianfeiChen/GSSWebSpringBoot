<%@ include file="/Header/TagHeader.jsp"%>
<html>
<head>
<%@ include file="/Header/BootstrapHeader.jsp"%>

</head>
<body>
	<div>
		Thank you for your payment.
		<br>PayPal Transaction ID = ${m6760PaySOActionForm.paypalTransactionId}<br/>
		<c:set var="currency" />
		<table class="table table-bordered" style="width:800px;">
			<tr class="active">
				<td>PART NUMBER</td>
				<td>SKU</td>
				<td>DESCRIPTION</td>
				<td>QTY</td>
				<td>PRICE</td>
				<td>EXTENDED</td>
			</tr>
			<c:if test="${not empty  m6760PaySOActionForm.itemList}">
				<c:forEach var="item" items="${m6760PaySOActionForm.itemList}">
					<c:if test="${not fn:startsWith(item.PN,'FREIGHT')}">
					<tr>
						<td>${item.PN}</td>
						<td valign="top">${item.SKU_ID}</td>
						<td style="max-width: 320px; word-wrap: break-word;">${item.DESCRIPTION}</td>
						<td>${item.ORDERED_QUANTITY}</td>
						<td>${item.UNIT_PRICE} ${item.CURRENCY}</td>
						<td>${item.EXTENDED_PRICE} ${item.CURRENCY}<c:set var="currency" value="${item.CURRENCY}" /></td>
					</tr>
					</c:if>
				</c:forEach>
			</c:if>
			 

			<tr>
				<td colspan="4" rowspan="5" valign="top"></td>
				<td></td>
				<td></td>
			</tr>
			<tr>
				<td>Subtotal</td>
				<td>${m6760PaySOActionForm.subtotalFee} ${currency}</td>
			</tr>
			<tr>
				<td>FREIGHT</td>
				<td>${m6760PaySOActionForm.freightFee} ${currency}</td>
			</tr>
			<tr>
				<td>Tax</td>
				<td>${m6760PaySOActionForm.tax} ${currency}</td>
			</tr>
			<tr>
				<td>Total</td>
				<td>${m6760PaySOActionForm.totalFee} ${currency}</td>
			</tr>
		</table>
	</div>

</body>
</html>