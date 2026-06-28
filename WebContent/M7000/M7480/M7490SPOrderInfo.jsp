<%@ include file="/Header/TagHeader.jsp"%>
<html>
<head>
<title>SP Sales Order Info</title>
<%@ include file="/Header/StyleJSHeader.jsp"%>
<%--
    Document   : M7490
    Created on : 07-Aug-2009, 10:48:59
    Author     : Jaty
--%>
<style>
table {
	width: 760px;
}
</style>
</head>
<body>
	<div class="content_group">
		<div class="content_center">
			<div class="content_info">
				<c:if test="${not empty m7490ActionForm.spOrderInfo}">
					<c:set var="orderInfo" value="${m7490ActionForm.spOrderInfo}" />
					<table border="1" class="normal">
						<tr>
							<td class="oddfield" width="20%">Order No #</td>
							<td width="25%">${orderInfo.SP_SALE_ORDER_ID}</td>
							<td class="oddfield" width="20%">Status:</td>
							<td width="25%">${orderInfo.STATUS}</td>
						</tr>
						<tr>
							<td colspan="4">
								<table  class="normal" border="1">
									<tr>
										<td class="oddfield" width="20%"></td>
										<td class="oddfield" width="40%">Ship Info:</td>
										<td class="oddfield" width="40%">Bill Info:</td>
									</tr>
									<tr>
										<td class="oddfield" width="20%">Company Name:</td>
										<td  width="25%">${orderInfo.COMPANY_NAME_S}</td>
										<td width="25%">${orderInfo.COMPANY_NAME_B}</td>
									</tr>
									<tr>
										<td class="oddfield" width="20%">Contact Name:</td>
										<td width="25%">${orderInfo.CONTACT_FIRNAME_S}</td>
										<td width="25%">${orderInfo.CONTACT_FIRNAME_B}</td>
									</tr>
									<tr>
										<td class="oddfield" width="20%">Tel Number:</td>
										<td width="25%">${orderInfo.TELEPHONE_S}</td>
										<td width="25%">${orderInfo.TELEPHONE_B}</td>
									</tr>
									<tr>
										<td class="oddfield" width="20%">Address:</td>
										<td>${orderInfo.ADDRL1_S}${orderInfo.ADDRL2_S}${orderInfo.CITY_S} ${orderInfo.POSTCODE_S} ${orderInfo.COUNTRY_S}</td>
										<td>${orderInfo.ADDRL1_B}${orderInfo.ADDRL2_B}${orderInfo.CITY_B} ${orderInfo.POSTCODE_B} ${orderInfo.COUNTRY_B}</td>
									</tr>
								</table>
							</td>
						</tr>
						<tr>
							<td colspan="4"></td>
						</tr>
						<tr>
							<td class="oddfield" width="20%">Create Date:</td>
							<td width="25%">${orderInfo.CREATE_DATE}</td>
							<td class="oddfield" width="20%">Create By:</td>
							<td width="25%">${orderInfo.CREATE_BY}</td>
						</tr>
						<tr>
							<td class="oddfield" width="20%">Approve Date:</td>
							<td width="25%">${orderInfo.APPROVE_DATE}</td>
							<td class="oddfield" width="20%">Approve By:</td>
							<td width="25%">${orderInfo.APPROVE_BY}</td>
						</tr>
						<tr>
							<td class="oddfield" width="20%">Shipment:</td>
							<td><c:if test="${not empty m7490ActionForm.spOrderShipment}">
									<c:forEach items="${m7490ActionForm.spOrderShipment}" var="item" varStatus="itemIndex">
										<a href="/MSS/m7481Action.do?sub=printDeliverNote&sp_sale_ship_id=${item.SP_SALE_SHIP_ID}" target="new"> ${item.CREATE_DATE}</a>
									</c:forEach>
								</c:if></td>
							<td class="oddfield" width="20%">Proforma Invoice:</td>
							<td width="25%"><a href="/MSS/m7490Action.do?sub=printInvoice&sp_sale_order_id=${orderInfo.SP_SALE_ORDER_ID}" target="new"> Print</a></td>
						</tr>
					</table>
					<br>
					<c:set var="totalAmt" value="0"/>
					<table border="1" class="normal">
						<caption class='label'>Parts List</caption>
						<tr class="header">
							<td align="center" width="16%">PN</td>
							<td align="center" width="23%">Description</td>
							<td align="center" width="18%">Actual Price</td>
							<td align="center" width="10%">Qty Order</td>
							<td align="center" width="13%">Qty Shipped</td>
						</tr>
						<c:if test="${not empty m7490ActionForm.spOrderDetail}">
							<c:forEach items="${m7490ActionForm.spOrderDetail}" var="item" varStatus="itemIndex">
								<tr class="oddfield">
									<td align="center">${item.PN}</td>
									<td align="center">${item.PN_DESC}</td>
									<td align="center">${item.CURRENCY}&nbsp;&nbsp;${item.ACTUAL_PRICE}</td>
									<td align="center">${item.ORDER_QTY}</td>
									<td align="center">${item.SHIP_QTY}</td>
									<c:catch>
										<c:set var="totalAmt" value="${totalAmt + item.ACTUAL_PRICE*item.ORDER_QTY}"/>
									</c:catch>
								</tr>
							</c:forEach>
						</c:if>
						<c:if test="${not empty m7490ActionForm.spOrderInfo and not empty m7490ActionForm.spOrderInfo.DELIVERY_FEE}">
							<c:set var="orderInfo" value="${m7490ActionForm.spOrderInfo}" />
							<c:set var="totalAmt" value="${totalAmt + orderInfo.DELIVERY_FEE}"/>
							<tr class="oddfield">
									<td align="center">${orderInfo.DELIVERY_OPTION}</td>
									<td align="center">${orderInfo.DELIVERY_OPTION}</td>
									<td align="center">${orderInfo.CURRENCY}&nbsp;&nbsp;${orderInfo.DELIVERY_FEE}</td>
									<td align="center"></td>
									<td align="center"></td>
							</tr>
						</c:if>
						<tr class="oddfield">
							<td align="right" colspan="4">Total Price:</td>
							<td align="center">${orderInfo.CURRENCY} <fmt:formatNumber type="number" value="${totalAmt}" maxFractionDigits="2" /> </td>
						</tr>
					</table>

				</c:if>
			</div>
		</div>
	</div>

</body>
</html>
