
<%@ include file="/Header/TagHeader.jsp"%>
<html>
<c:if test="${is_KA=='Y'}">
<%@ include file="/GUSAWeb/web/kasp_header/kasp_WebHead.jsp"%>
</c:if>
<c:if test="${is_KA!='Y'}">
<%@ include file="/GUSAWeb/web/header/WebHead.jsp"%>
</c:if>

<body class="fix-sidebar">
	<%@ include file="/Header/JQueryValidationHeader.jsp"%>
	<script type="text/javascript">
		function submitAction(form, actionMethod){
			$('#method').val(actionMethod);
			$(form).submit();
		}
	 
		function removePart(sn,selfMaintainPartId){
			$('#method').val('removePart');
			$('#sn').val(sn);
			$('#selfMaintainPartId').val(selfMaintainPartId);
			$('form').submit();
		}
	</script>
	<!-- Preloader -->
	<div class="preloader">
		<div class="cssload-speeding-wheel"></div>
	</div>
	<div id="wrapper">

<c:if test="${is_KA=='Y'}">
      	<%@ include file="/GUSAWeb/web/kasp_header/kasp_WebTop.jsp"%>
		<%@ include file="/GUSAWeb/web/kasp_header/kasp_WebLeftNav.jsp"%>
</c:if>
<c:if test="${is_KA!='Y'}">
		<%@ include file="/GUSAWeb/web/header/WebTop.jsp"%>
		<%@ include file="/GUSAWeb/web/header/WebLeftNav.jsp"%>
</c:if>

		<!-- page content -->
		<div id="page-wrapper">
			<div class="container-fluid">
				<div class="row bg-title">
					<div class="col-lg-3 col-md-4 col-sm-4 col-xs-12">
						<h4 class="page-title"><mtag:message key="${not isVWLogin?'WEB.M1801SEARCHSN.ORDER_PARTS':'WEB.M3342CREATEVWRMA.SELF_MAINTENANCE'}" /></h4>
					</div>
					<div class="col-lg-9 col-sm-8 col-md-8 col-xs-12">
						<ol class="breadcrumb">
							<li><a href="../index.html"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.HOME"/><!--Home--></a></li>
							<li class="active"><mtag:message key="${not isVWLogin?'WEB.M1801SEARCHSN.ORDER_PARTS':'WEB.M3342CREATEVWRMA.SELF_MAINTENANCE'}" /></li>
						</ol>
					</div>
					<!-- /.col-lg-12 -->
				</div>
 <!-- /.row -->
				<form:form action="${ctx}/m3210CreatePartsOrderAction" id="m3210CreatePartsOrderForm"
					cssClass="form-horizontal " method="post" modelAttribute="m3210CreatePartsOrderForm">

					<div class="row">
						<div class="col-md-9 col-lg-9 col-sm-7">
							<div class="panel panel-danger">
								<div class="panel-heading"><mtag:message key="WEB.M3210CREATEPARTSCART.YOUR_CART"/><!--Your Cart--> (${fn:length(m3210CreatePartsOrderForm.orderedItemList)} <mtag:message key="WEB.M3210CREATEPARTCART.ITEMS"/> <!-- items -->)</div>
								<div class="panel-wrapper collapse in" aria-expanded="true">
									<div class="panel-body">
										<div class="table-responsive">
											<table class="table product-overview">
												<thead>
													<tr>
														<th><mtag:message key="WEB.M3210CREATEPARTSCART.IMAGE"/><!--Image--></th>
														<th><mtag:message key="WEB.M3210CREATEPARTSCART.PRODUCT_INFO"/><!--Product info--></th>
														<th><mtag:message key="WEB.M3210CREATEPARTSCART.FOR_SN"/><!--For SN--></th>
														<th><mtag:message key="WEB.M3210CREATEPARTSCART.MODEL"/><!--Model--></th>
														<th style="text-align: center"><mtag:message key="WEB.M1110LISTBRANCH.ACTION"/><!--Action--></th>
													</tr>
												</thead>
												<tbody>
												<c:if test="${not empty m3210CreatePartsOrderForm.orderedItemList}">
												<c:forEach var="item" items="${m3210CreatePartsOrderForm.orderedItemList}">
													<tr>
														<td width="150"><img src="${item.IMG_URL}" alt="Part Image" width="80"/>
													
														<td width="550">
															<h5 class="font-500">${item.PART_SPEC} ${item.CATEGORY}</h5>
															<p></p>
														</td>
														<td>${item.SN}</td>
														<td width="70">${item.MODEL}</td>
														<td align="center"><a href="javascript:removePart('${item.SN}','${item.SELF_MAINTAIN_PART_ID}')" class="text-inverse" title="" data-toggle="tooltip"
															data-original-title='<mtag:message key="WEB.BUTTON_DELETE"/>'><i class="ti-trash text-dark"></i></a></td>
													</tr>
												</c:forEach>	
												</c:if>	
												</tbody>
											</table>
											<hr>
											<div class="pull-right">
												<a href="${ctx}/m3210CreatePartsOrderAction.do?method=layoutOrderItems">
													<button type="button" class="btn btn-default">
														<i class="fa fa-arrow-left"></i><mtag:message key="WEB.M3210CREATEPARTSCART.CONTINUE_BROWSING"/><!--Continue browsing--> 
													</button>
												</a>
												<c:if test="${not empty m3210CreatePartsOrderForm.orderedItemList}"> 
												<a href="${ctx}/m3210CreatePartsOrderAction.do?method=layoutAddress">
													<button type="button" class="btn btn-danger" >
														<mtag:message key="WEB.M3210CREATEPARTSORDERITEMS.CHECKOUT"/><!--Checkout--> <i class="fa fa fa-credit-card"></i>
													</button>
												</a>
												</c:if>
											</div>
										</div>
									</div>
								</div>
							</div>
						</div>
						<div class="col-md-3 col-lg-3 col-sm-5">
							<div class="white-box">
								<h3 class="box-title"><mtag:message key="WEB.M3210CREATEPARTSCART.CART_SUMMARY"/><!--Cart Summary--></h3>
								<hr>
								<small><mtag:message key="WEB.M3210CREATEPARTSCART.TOTAL_QUANTITY"/><!--Total Quantity--></small>
								<h2>${fn:length(m3210CreatePartsOrderForm.orderedItemList)}</h2>
								<hr>
								<c:if test="${not empty m3210CreatePartsOrderForm.orderedItemList}">
								<a href="${ctx}/m3210CreatePartsOrderAction.do?method=layoutAddress">
									<button type="button" class="btn btn-danger font-12">
										<mtag:message key="WEB.M3210CREATEPARTSORDERITEMS.CHECKOUT"/><!--Checkout--> <i class="fa fa fa-credit-card"></i>
									</button>
								</a> 
								</c:if>
							</div>
						</div>
						<div class="col-md-3 col-lg-3 col-sm-5">
							<div class="white-box">
								<h3 class="box-title"><mtag:message key="WEB.M3210CREATEPARTSCART.FOR_ANY_SUPPORT"/><!--For Any Support--></h3>
								<hr>
								<h4>
									<i class="ti-mobile"></i> ${gro_service_contact}
								</h4>
								<small><mtag:message key="WEB.M3210CREATEPARTCART.CONTACT_US"/><!-- Please contact with us if you have any questions. We are avalible 24h. --></small>
							</div>
						</div>
					</div>
					<!--row -->

					<input type="hidden" name="selfMaintainPartId" id="selfMaintainPartId" />
					<input type="hidden" name="sn" id="sn" />

					<form:hidden path="method" id="method" />
					<form:hidden path="formEncode" id="formEncode" />
				</form:form>

			</div>
			<!-- /.row -->


		</div>
		<!-- /.container-fluid -->
		<footer class="footer text-center"><mtag:message key="WEB.M3340CREATERMAADDRESS.COPYRIGHT"/> <!--Copyright--> &copy; <mtag:message key="WEB.M3340CREATERMACONFIRMATION.GETAC_INC"/><!--Getac Inc. All rights reserved.-->. </footer>
	</div>
	<script type="text/javascript">
		$('#liOrderParts').addClass('active');
	</script>
</body>
</html>
