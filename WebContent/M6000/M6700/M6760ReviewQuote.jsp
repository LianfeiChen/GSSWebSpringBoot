<%--
    Document   : M6810
    Created on : 25-Aug-2017, 10:48:59
    Author     : Lianfei
--%>
<%@ include file="/Header/TagHeader.jsp"%>
<html>
<head>
 
<style type="text/css">
@media (min-width: 1200px)
.container {
    width: 1170px;
}
@media (min-width: 992px)

.container {
    width: 970px;
}
@media (min-width: 768px)

.container {
    width: 750px;
}

.container {
    padding-right: 15px;
    padding-left: 15px;
    margin-right: auto;
    margin-left: auto;
}
.table-bordered {
    border: 1px solid #ddd;
}

.table-bordered > thead > tr > th, .table-bordered > tbody > tr > th, .table-bordered > tfoot > tr > th, .table-bordered > thead > tr > td, .table-bordered > tbody > tr > td, .table-bordered > tfoot > tr > td {
    border: 1px solid #ddd;
}
.table td {
	padding: 2px !important;
}
.table {
width:800px;
max-width:800px;
border-spacing: 0;
border-collapse: collapse;
}
span.b2bBanner {
	float: right;
	font-size: 16px;
	color: red;
	font-weight: bold;
}
/*
add message styles
*/
.infoMessage {
	color: #00529B;
	background-color: #BDE5F8;
	
}

.successMessage {
	color: #4F8A10;
	background-color: #DFF2BF;
	
}

.warningMessage {
	color: #9F6000;
	background-color: #FEEFB3;
	
}

.errorMessage {
	color: #D8000C;
	background-color: #FFBABA;
	
}
table.normal {
	font-family: "Arial" ;
	font-size: 12px;
	font-style: normal;
	font-weight: lighter;
	color: #000000;
	border: none; /* solid; border-color: #000000 #000000 #000000 black;*/
	border-collapse: collapse;
 
}
 

.normal td {
	padding: 1px;
}

table.normalTable {
	width: 800px;
 
}
tr.active,td.active{
	font-weight:bold;
}
table.normalTable td {
	/* border: 1px solid;*/
	vertical-align: bottom;
	border: 1px solid #777777;
}
table.resultTable {
	border-spacing: 0px;
	width: 800px;
}
table.resultTable td {
	padding: 2px;
	border: 1px solid;
	border-color: #000000 #000000 #000000 black;	
}
</style>

</head>
<body>


<div class="container">
		<html:form styleId="m6760PaySOActionForm" action="${ctx}/m6760PaySOAction" method="post">

 
			<div class="centerDiv">${m6760PaySOActionForm.message}</div>
			<c:if test="${empty emp_sys_id and empty  m6760PaySOActionForm.paypalTransactionId}">
				<div>
					Thank you for your quote. Please review the information below and use the link provided to process your payment via Getac's secure PayPal account (you do not have to have
					a PayPal account to use this service). Once payment is received, your quote will be processed and shipped.<br>&nbsp;
				</div>
			</c:if>
			<c:set var="quoteDetail" value="${m6760PaySOActionForm.quoteDetail}" />
			<div>
				<table class="normal normalTable">
					<tr>
						<td colspan="4">
							<h2 align="center">
								<b> <span lang="EN-US"><c:if test="${empty  m6760PaySOActionForm.paypalTransactionId}">Service Quote </c:if>
                                    <c:if test="${not empty  m6760PaySOActionForm.paypalTransactionId}">COMMERICAL INVOICE</c:if>
                                </span></b><b> </b>
							</h2>
						</td>
					</tr>
					<tr>
						<td colspan="2" rowspan="4">
							<img width="240" height="70" src="https://rma.getac.com/${ctx}/images/GetacLogo.png" />
						</td>
						<td class="active">DATE</td>
						<td class="active">PAGE</td>
					</tr>
					<tr>
						<td><fmt:formatDate type="date" pattern="MMM dd yyyy" value="${quoteDetail.today}" /></td>
						<td>1</td>
					</tr>
					<tr>
						<td class="active">Quote Type</td>
						<td class="active">Quote Number</td>
					</tr>
					<tr>
						<td>${quoteDetail.quoteType}</td>
						<td>${m6760PaySOActionForm.quoteId}</td>
					</tr>

				</table>
				<br />

				<table class="normal normalTable">
					<tr class="active">
						<td colspan="2" style="width: 400px;">VENDOR</td>
						<td colspan="2" style="width: 400px;">SHIP TO:</td>
					</tr>
					<tr>
						<td colspan="2" valign="top">${quoteDetail.shipFromAddress}</td>
						<td colspan="2" rowspan="2" valign="top">${quoteDetail.shipToAddress}</td>
					</tr>
					<tr>
						<td class="active">ATTN</td>
						<td>${quoteDetail.shipToContact}</td>
					</tr>
				</table>
				<br />

				<table class="normal normalTable">
					<tr class="active">
						<td>PART NUMBER</td>
						<td>DESCRIPTION</td>
						<td>QTY</td>
						<td>PRICE</td>
						<td>EXTENDED</td>
					</tr>
					<c:if test="${not empty  quoteDetail.itemList}">
						<c:forEach var="item" items="${quoteDetail.itemList}">
							<c:if test="${not fn:startsWith(item.PN,'FREIGHT')}">
							<tr>
								 
								<td>${item.PN}</td>
								<td style="max-width: 320px; word-wrap: break-word;">
								${item.PN_DESC}
								</td>

								<td>${item.QUANTITY}</td>
								<td>${item.REAL_PRICE} ${quoteDetail.currencyName}  </td>
								<td>${item.EXTENDED_PRICE} ${quoteDetail.currencyName}</td>
							</tr>
							</c:if>
						</c:forEach>
					</c:if>
					<tr style="height: 27px;">
						<td colspan="5"></td>
					</tr>

					<tr>
						<td colspan="3" rowspan="4" valign="top">
							Remark: ${quoteDetail.quoteRemark}
						</td>
						 
					 
						<td>Subtotal</td>
						<td>${quoteDetail.subtotalFee} ${quoteDetail.currencyName}</td>
					</tr>
					<tr>
						<td>FREIGHT</td>
						<td>${quoteDetail.freightFee} ${quoteDetail.currencyName}</td>
					</tr>
					<tr>
						<td>Tax</td>
						<td>${quoteDetail.tax} ${quoteDetail.currencyName}</td>
					</tr>
					<tr>
						<td>Total</td>
						<td>${quoteDetail.totalFee} ${quoteDetail.currencyName}</td>
					</tr>
				</table>
				<br /> <br />
				 
				
								<!-- show payment button-->
				<c:if test="${empty  m6760PaySOActionForm.paypalTransactionId}">
				<div style="width: 800px;">
					<span style="float:right;">
					<input type="image"  src="https://rma.getac.com/MSS/images/paypal_paynow.png" width="150"
					style="width:150px;"/>
					
				</span>	
				</div>
				</c:if>
			</div>



			<html:hidden property="method" styleId="method" value="payQuote" />
			<html:hidden property="quoteId" styleId="quoteId" />

		</html:form>
	</div>

</body>
</html>
