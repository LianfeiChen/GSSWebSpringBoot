<%--
    Document   : M7476
    Created on : 07-Aug-2009, 10:48:59
    Author     : Jaty
--%>
<%@ page contentType="text/html; charset=UTF-8"%>
<html>
<head>
<title>M7476 SP Sale Quotation</title>
<%@ include file="/Header.jsp"%>
</head>
<body>

	<html:form target="quoteFrame" action="/m7476Action" method="post">
		<div id="testDiv">
			<table style="border:0px; border-spacing: 0px; width: auto; float: right;"  >
				<tr  >
					<td nowrap><font size="+0.5"><b>Total Item: ${m7476ActionForm.itemQty}, Total Qty:${m7476ActionForm.qty}</b></font></td>
				</tr>
				<tr  >
					<td nowrap><font size="+0.5"><b>Total Price: ${m7476ActionForm.totalPrice}</b></font></td>
				</tr>
			</table>
		</div>
	</html:form>
</body>
</html>
