<%--
    Document   : M6810
    Created on : 26-September-2017
    Author     : Crom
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

</style>

</head>
<body>
	<div class="container">
		<html:form styleId="m6760PaySOActionForm" action="${ctx}/m6760PaySOAction" method="post">
 			 <div class="centerDiv">${m6760PaySOActionForm.message}</div>
			<div>
				<table class="table table-bordered" >
					<tr>
						<td  colspan="7">
							<h2 align="center">
								<b> <span lang="EN-US">COMMERCIAL INVOICE </span></b><b> </b>
							</h2>
						</td>
					</tr>
					<tr>
						<td colspan="5" rowspan="4">
							<img width="240" height="70" src="https://rma.getac.com/${ctx}/images/GetacLogo.png" />
						</td>
						<td  class="active">DATE</td>
						<td  class="active">PAGE</td>
					</tr>
					<tr>
						<td >
							<fmt:formatDate type="date"  pattern = "MMM dd yyyy" value="${m6760PaySOActionForm.today}" /> 
						</td>
						<td >1</td>
					</tr>
					<tr>
						<td class="active">Order Number</td>
						<td class="active">Purchase Order</td>
					</tr>
					<tr>
						<td>${m6760PaySOActionForm.orderNumber}</td>
						<td>${m6760PaySOActionForm.customerPo}</td>
					</tr> 
				</table>
				<br/>
				
				 
				<br/>	

				<c:set var="currency" />
				<table class="table table-bordered"   >
					<tr class="active">
						<td >PART NUMBER</td>
						<td >SKU</td>
						<td >DESCRIPTION</td>
						<td >QTY</td>
						<td >PRICE</td>
						<td >TAX</td>
						<td >EXTENDED</td>
					</tr>
					<c:if test="${not empty  m6760PaySOActionForm.itemList}">
					<c:forEach var="item" items="${m6760PaySOActionForm.itemList}">
						<c:if test="${not fn:startsWith(item.PN,'FREIGHT') && not fn:startsWith(item.PN,'TAX')}">
						<tr>
							<td >${item.PN}</td>
							<td  valign="top">${item.SKU_ID}</td>
							<td  style="max-width: 320px;word-wrap: break-word;">${item.DESCRIPTION}</td>
							<td >${item.ORDERED_QUANTITY}</td>
							<td >${item.UNIT_PRICE}  ${item.CURRENCY}</td>
							<td >${item.TAX_VALUE}  ${item.CURRENCY}</td>
							<td >${item.NEW_EXTENDED_PRICE}  ${item.CURRENCY}<c:set var="currency" value="${item.CURRENCY}"/></td>
						</tr>
						</c:if>
					</c:forEach>
					</c:if>
					<tr style="height:37px;">
						<td ></td>
						<td ></td>
						<td ></td>
						<td ></td>
						<td ></td>
						<td ></td>
						<td ></td>
					</tr>
					 
					<tr>
						<td  colspan="5" rowspan="5" valign="top"></td>
						<td >
							 
						</td>
						<td ></td>
					</tr>
					<tr>
						<td >Subtotal</td>
						<td >
							 ${m6760PaySOActionForm.subtotalFee} ${currency} 
						</td>
					</tr>
					<tr>
						<td >FREIGHT</td>
						<td >
							  ${m6760PaySOActionForm.freightFee} ${currency} 
						</td>
					</tr>
					<tr>
						<td >Total</td>
						<td > ${m6760PaySOActionForm.totalFee}  ${currency}
						</td>
					</tr>
				</table>
				<br/>	
				<br/>
				 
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



			<html:hidden property="method" styleId="method" value="payOrder"/>
			<html:hidden property="ggNumber" styleId="ggNumber" />
			<html:hidden property="orderNumber" styleId="orderNumber" />
		</html:form>
	</div>
</body>
</html>
