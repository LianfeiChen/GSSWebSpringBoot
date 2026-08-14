<%--
    Document   : M6760
    Created on : 17-Dec-2024, 10:48:59
    Author     : Lianfei
--%>
<%@ include file="/Header/TagHeader.jsp"%>
<html lang="en">
<head>


	<style>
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
	<title>Review &amp; Pay Order</title>
</head>
<body>
<div class="container">
	<html:form styleId="m6760PaySOActionForm" action="${ctx}/m6760PaySOAction" method="post">
		<div class="centerDiv">${m6760PaySOActionForm.message}</div>
		<div>
			<table class="table table-bordered" >
				<tr>
					<td  colspan="7">
						<h2 class="text-align-center">
							<b> <span lang="EN-US">COMMERCIAL INVOICE </span></b><b> </b>
						</h2>
					</td>
				</tr>
				<tr>
					<td colspan="5" rowspan="4">
						<img alt="getac logo" width="240" height="70" src="https://rma.getac.com/${ctx}/images/GetacLogo.png" />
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
					<td >ITEM NUMBER</td>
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
								<td  style="max-width: 320px;word-wrap: break-word;">${item.ITEM_DESCRIPTION}</td>
								<td >${item.ORDERED_QUANTITY}</td>
								<td >${item.UNIT_PRICE}  </td>
								<td >${item.TAX_VALUE}   </td>
								<td >${item.EXTENDED_PRICE}  <c:set var="currency" value="${item.CURRENCY}"/></td>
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
				</tr>

				<tr>
					<td  colspan="4" rowspan="5"  ></td>
					<td >

					</td>
					<td ></td>
				</tr>
				<tr>
					<td >Subtotal</td>
					<td >
						${m6760PaySOActionForm.subtotalFee}
					</td>
				</tr>
				<tr>
					<td >FREIGHT</td>
					<td >
						${m6760PaySOActionForm.freightFee}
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
					<input alt="PayPal" type="image"  src="https://rma.getac.com/MSS/images/paypal_paynow.png" width="150"
						   style="width:150px;"/>

				</span>
				</div>
			</c:if>
		</div>



		<html:hidden property="method" styleId="method" value="payOrder"/>
		<html:hidden property="orderNumber" styleId="orderNumber" />
	</html:form>
</div>
</body>
</html>
