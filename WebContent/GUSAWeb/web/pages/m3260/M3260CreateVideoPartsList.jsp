
<%@ include file="/Header/TagHeader.jsp"%>
<html xmlns:html="http://www.w3.org/1999/html">

<%@ include file="/Video/header/WebHead.jsp"%>


<body class="fix-sidebar">
	<%@ include file="/Header/JQueryValidationHeader.jsp"%>
	<style>
		input[type="number"] {
			width: 50px;
		}
		select.normalSelect{
			color: initial;
		}
		.table-responsive {
			max-height:650px;
			overflow-y:scroll;
		}
	</style>
	<script type="text/javascript">

	//add self maintain item to cart
	function addItem(category,pn,count,method,categoryId,pnSysId) {
		var qty = $('#qty_' + count).val();
		if(!qty||qty<=0){
			swal("Error!","Please input postive qty!");
			return;
		}
		var inventory = $('#inventory_' + count).html();
		if (parseInt(qty) > parseInt(inventory)) {
			swal("Error!","Inventory shortage,Quantity over inventory");
		} else {
			var param = {
				method : method,
				pn : pn,
				qty : qty,
				category : category,
				pnSysId : pnSysId,
				categoryId : categoryId,
				tpmOrgId: $('#tpmOrgId').val()
			};
			jQuery.ajax({
				url : "m3260CreateVideoPartsOrderAction.do",
				type : "post",
				dataType : "json",
				data : param,
				timeout : 20000,
				error : function(data) {
					//alert("Fail to Validate Address!");
					alert("Error! Failed to add item!");
					bRet = false;
				},
				success : function(data, status) {
					if (data.success != true) {
						//$('#divMessage').html(data.message);
						//$("html, body").animate({ scrollTop: 0 }, "slow");
						swal("Error!"," Failed to add item: " + data.message);
					} else {
						swal("Info","Item added successfully");
						$('#itemCount').html("<b>" + data.count + "</b>");
					}
				},
				async : false
			});
		}
	}
	function changeTPM(){
		$('#method').val('videoPartsList');
		//$('.preloader').show(); //show loading
		disableAllButtons();
		$('form').submit();
	}
	</script>
	<!-- Preloader -->
	<div class="preloader">
		<div class="cssload-speeding-wheel"></div>
	</div>
	<div id="wrapper">

		<%@ include file="/Video/header/WebTop.jsp"%>
		<%@ include file="/Video/header/WebLeftNav.jsp"%>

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
				<form:form action="${ctx}/m3260CreateVideoPartsOrderAction" id="m3260CreateVideoPartsOrderForm"
					cssClass="form-horizontal " method="post" modelAttribute="m3260CreateVideoPartsOrderForm">
					<div class="centerDiv">${m3260CreateVideoPartsOrderForm.message}</div>

					<div class="row">
						<div class="col-md-12 col-lg-12 col-sm-9">
							<div class="panel panel-danger">
								<div class="panel-heading">Your Cart (<span id="itemCount">${m3260CreateVideoPartsOrderForm.itemSize}</span>  items  )
																																				Supply Site: <form:select path="tpmOrgId" id="tpmOrgId" cssClass="normalSelect" onchange="changeTPM()">
																																				<form:options items="${m3260CreateVideoPartsOrderForm.tpmList}" itemValue="value" itemLabel="label" />
									</form:select>
									<div class="pull-right">

										<a href="${ctx}/m3260CreateVideoPartsOrderAction.do?method=checkOut">
											<button type="button" class="btn btn-default " >
												Checkout  <i class="fa fa fa-credit-card"></i>
											</button>
										</a>
									</div>
								</div>
								<div class="panel-wrapper collapse in" aria-expanded="true">
									<div class="panel-body">
										<div class="table-responsive" >
											<table class="table product-overview">
												<thead>
													<tr>
														<th>Category</th>
														<th>Part Number</th>
														<th>Quantity</th>
														<th>Inventory</th>
														<th style="text-align: center">Action</th>
													</tr>
												</thead>
												<tbody>
												<c:if test="${not empty m3260CreateVideoPartsOrderForm.videoPartsOrder}">
												<c:forEach var="item" varStatus="itemIndex"  items="${m3260CreateVideoPartsOrderForm.videoPartsOrder}">
													<tr>
														<td>${item.CATEGORY}</td>
														<td>${item.PN}</td>
														<td>
															<input type="number" id="qty_${itemIndex.count}" onkeyup="this.value=this.value.replace(/\D/g,'')"   min="0"/>
														</td>
														<td id="inventory_${itemIndex.count}">${item.QTY}</td>
														<td>

															<button type="button"  class=""
																   onclick="addItem('${item.CATEGORY}','${item.PN}', '${itemIndex.count}','addCart','${item.CATEGORY_ID}','${item.PN_SYS_ID}')" >
																<i class="fa fa-plus-circle text-danger fa-2x"></i>
															</button>
														</td>
													</tr>
												</c:forEach>	
												</c:if>	
												</tbody>
											</table>
											<hr>
											<div class="pull-right">

												<a href="${ctx}/m3260CreateVideoPartsOrderAction.do?method=checkOut">
													<button type="button" class="btn btn-danger" >
														 Checkout  <i class="fa fa fa-credit-card"></i>
													</button>
												</a>
											</div>
										</div>
									</div>
								</div>
							</div>
						</div>

					</div>
					<!--row -->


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
