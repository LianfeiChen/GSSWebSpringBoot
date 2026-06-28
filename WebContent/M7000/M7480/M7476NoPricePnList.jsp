<%@ include file="/Header/TagHeader.jsp"%>
<html>
<head>
<%@ include file="/Header/StyleJSHeader.jsp"%>

</head>

<body>
		<div style="text-align:center;width: 760px;margin:  auto;">
		<div style="text-align:left">
		Dear All,<br>
		<br> following items don't have standard price in GSS system on SP Sale Request: ${m7476ActionForm.sp_sale_order_id},
		please maintain them. <br />
		</div>
		<table style="border-spacing: 0px; width: 760px; margin-right: auto; margin-left: auto;"
			border="1" class="normal">
			<c:if test="${not empty m7476ActionForm.spPartList}">
				<tr class="header">
					<td nowrap align="left">PN</td>
					<td nowrap align="left">PN Desc</td>
					<td nowrap align="left">MOBO Price</td>
				</tr>
				<c:forEach items="${m7476ActionForm.spPartList}" var="item_list" varStatus="itemIndex">
					<tr class="oddfield">
						<td align="left" nowrap>${item_list.PN}</td>
						<td align="left" nowrap>${item_list.PN_DESC}</td>
						<td align="left" nowrap>${item_list.MOBO_PRICE}</td>
					</tr>
				</c:forEach>
			</c:if>
		</table>
		</div>
</body>
</html>
