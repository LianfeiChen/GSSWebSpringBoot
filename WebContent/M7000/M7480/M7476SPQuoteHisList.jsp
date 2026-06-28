<%--
    Document   : M7476
    Created on : 07-Aug-2011, 10:48:59
    Author     : Jaty
--%>

<%@ include file="/Header/TagHeader.jsp"%>
<html>
<head>
<title>M7476 SP Sale Quote</title>
<%@ include file="/Header/StyleJSHeader.jsp"%>

<script type="text/javascript">
	function doSearchByPn(pn) {
		document.all.pn.value = pn;
		document.all.sub.value = "doSearchByTopPn";
		document.forms[0].submit();
	}
</script>
</head>
<body>

	<html:form target="quoteFrame" action="/m7476Action" method="post">


			<table style="border-spacing: 0px; width: 100%; margin-right: auto; margin-left: auto;" border="1" class="normal">
				<caption class="subheading">SP Order Parts TOP 10 List</caption>
				<tr class="label2">
					<td align="center" width="32%">Part Number</td>
					<td align="center" width="35%">Description</td>
					<td align="center" width="18%">Qty</td>
					<td align="center" width="15%"></td>
				</tr>
				<c:if test="${not empty m7476ActionForm.spOrderHisList}">
					<c:forEach items="${m7476ActionForm.spOrderHisList}" var="item" varStatus="itemIndex">
						<tr class="field2">
							<td nowrap align="center">${item.PN}</td>
							<td align="left">${item.PN_DESC}</td>
							<td align="center">${item.ORDER_QTY}</td>
							<td><input type="button" name="create" value="ADD" class="minibuttonleg" style="width: 50px" onclick="doSearchByPn('${item.PN}')"></td>
						</tr>
					</c:forEach>
				</c:if>
			</table>
			<br>

			<html:hidden property="pn" value="" />
			<html:hidden property="sub" value="" />
			<html:hidden property="depotName" />
			<html:hidden property="depot_id_temp" />
			<html:hidden property="sp_sale_order_id" />
			<html:hidden property="customer_id" />
			<html:hidden property="depot_id" />


	</html:form>
</body>
</html>