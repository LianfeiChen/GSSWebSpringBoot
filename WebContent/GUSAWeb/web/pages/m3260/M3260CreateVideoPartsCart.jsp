
<%@ include file="/Header/TagHeader.jsp"%>
<html>

<%@ include file="/Video/header/WebHead.jsp"%>


<body class="fix-sidebar">
	<%@ include file="/Header/JQueryValidationHeader.jsp"%>
	<style>
		input[type="number"] {
			width: 50px;
		}
	</style>
	<script type="text/javascript">
	//update item
	function updateItem(Form,pn,count,method) {
		var number = $('#qty_'+count).val();
		var inventory = $('#inventory_'+count).html();
		if(!inventory) inventory = 0;
		$('#method').val(method);
		if(parseInt(number) <= parseInt(inventory)){
			$('#qty').val($('#qty_'+count).val());
			$('#pn').val(pn);
			if(number == 0){
				if(confirm("Be sure to delete this part("+pn+").")){
					Form.submit();
					disableAllButtons();
				}
			}else{
				Form.submit();
				disableAllButtons();
			}
		}else{
			swal('Error!', 'Failed to add item!Inventory shortage,Quantity over inventory' );
		}
	}
	function processAction(form,method) {
		$('#method').val(method);
		form.submit();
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
						<h4 class="page-title">Parts Order</h4>
					</div>
					<div class="col-lg-9 col-sm-8 col-md-8 col-xs-12">
						<ol class="breadcrumb">
							<li><a href="../index.html"> Home </a></li>
							<li class="active">Parts Order</li>
						</ol>
					</div>
					<!-- /.col-lg-12 -->
				</div>
 <!-- /.row -->
				<form:form action="${ctx}/m3260CreateVideoPartsOrderAction" id="m3260CreateVideoPartsOrderForm"
					cssClass="form-horizontal " method="post" modelAttribute="m3260CreateVideoPartsOrderForm">

					<div class="row">
						<div class="col-md-12 col-lg-12 col-sm-9">
							<div class="panel panel-danger">
								<div class="panel-heading">Your Cart (${fn:length(m3260CreateVideoPartsOrderForm.videoPartsCarts)}  items  )</div>
								<div class="panel-wrapper collapse in" aria-expanded="true">
									<div class="panel-body">
										<div class="table-responsive">
											<table class="table product-overview">
												<thead>
													<tr>
														<th>Category</th>
														<th>Part Number</th>
														<th>Part Description</th>
														<th>Quantity</th>
														<th>Inventory</th>
														<th style="text-align: center">Action</th>
													</tr>
												</thead>
												<tbody>
												<c:if test="${not empty m3260CreateVideoPartsOrderForm.videoPartsCarts}">
												<c:forEach var="item" varStatus="itemIndex" items="${m3260CreateVideoPartsOrderForm.videoPartsCarts}">
													<tr>
														<td>${item.CATEGORY}</td>
														<td>${item.PN}</td>
														<td>${item.PN_DESC}</td>
														<td>
															<input type="number" id="qty_${itemIndex.count}" onkeyup="this.value=this.value.replace(/\D/g,'')" value="${item.QTY}" min="0"/>
														</td>
														<td id="inventory_${itemIndex.count}">${item.INVENTORY}</td>
														<td>
															<input type="button" value="Update" class="btn waves-effect waves-light btn-danger btn-custom collapseble"
																   onclick="updateItem(this.form,'${item.PN}','${itemIndex.count}','updateItem')"/>
														</td>
													</tr>
												</c:forEach>	
												</c:if>	
												</tbody>
											</table>
											<hr>
											<div class="pull-right">
												<button type="button" class="btn wizard-back"  onclick="processAction(this.form,'videoPartsList')">
													Back  <i class="fa fa-arrow-left"></i>
												</button>
												&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
												<c:if test="${not empty m3260CreateVideoPartsOrderForm.videoPartsCarts}">
												<a href="${ctx}/m3260CreateVideoPartsOrderAction?method=next">
													<button type="button" class="btn btn-danger" >
														 Checkout  <i class="fa fa fa-credit-card"></i>
													</button>
												</a>
												</c:if>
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
					<input type="hidden" name="pn" id="pn" >
					<input type="hidden" name="qty" id="qty" >
				</form:form>

			</div>
			<!-- /.row -->


		</div>
		<!-- /.container-fluid -->
		<footer class="footer text-center">Copyright @Getac Inc. All rights reserved. </footer>
	</div>
	<script type="text/javascript">
		$('#liOrderParts').addClass('active');
	</script>
</body>
</html>