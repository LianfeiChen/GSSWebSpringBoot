<%--
    Document   : M6780 Review GUK RMA quote
    Created on : 30-Sep-2022, 10:48:59
    Author     : Lianfei
--%>
<%@ include file="/Header/TagHeader.jsp"%>
<html>
<head>
	<%@ include file="/Header/StyleJSHeader.jsp"%>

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

.btn-getac {
    background: #D74B00;
    color: white;
    display: inline-block;
    font-family: InterstateBold;
    font-size: 10px;
    height: 35px;
    line-height: 35px;
    overflow: hidden;
    padding: 0 15px;
    text-align: center;
    text-decoration: none;
    text-transform: uppercase;
    min-width: 90px;
    border-radius: 0px;
}
</style>
	<script type="text/javascript">
	function checkForm(form){
		if(form.customerPo){
			if(!form.customerPo.value){
				alert("Please input PO");
				return false;
			}
		}
		disableAllButtons();
		return true;
	}
</script>

</head>
<body>


<div class="container">
		<html:form styleId="m6780PayGUKQuoteActionForm" action="${ctx}/m6780PayGUKQuoteAction" method="post" onsubmit="return checkForm(this);">

 
			<div class="centerDiv">${m6780PayGUKQuoteActionForm.message}</div>
			<c:if test="${empty emp_sys_id and empty  m6780PayGUKQuoteActionForm.paypalTransactionId and empty  m6780PayGUKQuoteActionForm.customerPo}">
				<div>
					Thank you for your quote. Please review the information below and use the link provided to process your payment via Getac's secure PayPal account (you do not have to have
					a PayPal account to use this service). Once payment is received, your quote will be processed and shipped.<br>&nbsp;
				</div>
			</c:if>
			<c:set var="quoteDetail" value="${m6780PayGUKQuoteActionForm.quoteDetail}" />
			<div>
				<table class="normal normalTable">
					<tr>
						<td colspan="4">
							<h2 align="center">
								<b> <span lang="EN-US">COMMERCIAL INVOICE </span></b><b> </b>
							</h2>
						</td>
					</tr>
					<tr>
						<td colspan="2" rowspan="4"><img width="120" height="35" src="https://rma.getac.com/${ctx}/images/GetacLogo.png" /></td>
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
						<td>RMA Requote</td>
						<td>${m6780PayGUKQuoteActionForm.quoteId}</td>
					</tr>

				</table>
				<br />

				<table class="normal normalTable">
					<tr class="active">
						<td colspan="2" style="width: 400px;">VENDOR</td>
						<td colspan="2" style="width: 400px;">BILL TO:</td>
					</tr>
					<tr>
						<td colspan="2" valign="top">${quoteDetail.addressFrom}</td>
						<td colspan="2" rowspan="2" valign="top">${quoteDetail.billToAddress}</td>
					</tr>
					<tr>
						<td class="active">ATTN</td>
						<td>${quoteDetail.billToContact}</td>
					</tr>
				</table>
				<br />

				<table class="normal normalTable">
					<tr style="height: 27px;">
						<td colspan="4"></td>
					</tr>
					<tr class="active">
						<td>ITEM</td>
						<td>QTY</td>
						<td>PRICE</td>
						<td>EXTENDED</td>
					</tr>
					<c:if test="${not empty  quoteDetail.itemList}">
						<c:forEach var="item" items="${quoteDetail.itemList}">
							<%-- < c:if test="${not fn:startsWith(item.PN,'FREIGHT')}" > --%>
							<c:if test="${item.COST_TYPE_ID!='2' and item.COST_TYPE_ID!='10'}">
							<tr>
								<td style="max-width: 320px; word-wrap: break-word;">
									${item.ITEM_NAME}
								</td>
								<td>${item.QUANTITY}</td>
								<td>${item.UNIT_PRICE}</td>
								<td>${item.SUB_TOTAL}</td>
							</tr>
							</c:if>
						</c:forEach>
					</c:if>
					<tr style="height: 27px;">
						<td colspan="4"></td>
					</tr>

					<tr>
						<td colspan="2" rowspan="5" valign="top">
							Remark: ${quoteDetail.remark}
						</td>
						 
					 
						<td class="active">SUBTOTAL</td>
						<td>${quoteDetail.subtotal}</td>
					</tr>
					<tr>
						<td class="active">FREIGHT</td>
						<td>${quoteDetail.freight}</td>
					</tr>
					<tr>
						<td class="active">TAX</td>
						<td>${quoteDetail.taxValue}</td>
					</tr>
					<tr>
						<td class="active">PAID AMOUNT</td>
						<td>${quoteDetail.oldPrice}</td>
					</tr>
					<tr>
						<td class="active">TOTAL</td>
						<td>${quoteDetail.total}</td>
					</tr>
				</table>
				<br /> <br />
				 
				
                <!-- show payment button-->
				<div style="width: 800px;">
					<span style="float:right;">
                        <c:if test="${m6780PayGUKQuoteActionForm.paymentMethod=='PO'  and empty  m6780PayGUKQuoteActionForm.customerPo}">
							<input type="hidden" name="paymentMethod" value="PO" />PO number:
							<input type="text" name="customerPo" id="customerPo" value="" maxlength="50" />
                            <input type="submit" class="btn-getac" width="150"  style="width:150px;" value="Pay by PO" />
                        </c:if>
                        <c:if test="${m6780PayGUKQuoteActionForm.paymentMethod!='PO' and empty  m6780PayGUKQuoteActionForm.paypalTransactionId}">
                            <input type="image"  src="https://rma.getac.com/MSS/images/paypal_paynow.png" width="150" style="width:150px;"/>
                        </c:if>
				    </span>
				</div>
			</div>



			<html:hidden property="method" styleId="method" value="payQuote" />
			<html:hidden property="quoteId" styleId="quoteId" />

		</html:form>
	</div>

</body>
</html>
