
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
		//init validator
		jQuery(document).ready(function() {
			jQuery("#m3210CreatePartsOrderForm").validationEngine();
			
			//remove battery and kbd for GUK
			if('${gro_id}'=='com0002884'){
				var aToRemoveCat = [ 'R00021'];//    Keyboard
				for(var iPtr=0;iPtr<aToRemoveCat.length;iPtr++){
					$('#partsCategory option[value="'+aToRemoveCat[iPtr]+'"]').remove();
					
				}
			}
			// check ecr notice
			checkECRNotice();
		});
		function checkECRNotice(){
		    if('${m3210CreatePartsOrderForm.ecrNoticeMsgTag}'){
		        var ecrHtml = $('#divECRNotice').html() +
		            '<br><img width=600 src="https://rma.getac.com/MSS/downloadFileAction.do?REFERENCE_ID=${m3210CreatePartsOrderForm.ecrNoticePicRefId}" />';
		        swal({
				  title: '<mtag:message key="WEB.M1801SEARCHSN.NOTICE" />',
				  text: ecrHtml,
				  html: true,
				  showCancelButton: false,
				  confirmButtonClass: "btn-danger",
				  confirmButtonText: '<mtag:message key="WEB.CLOSE" />',
				  closeOnConfirm: true
				});
		    }
		}
		function submitAction(actionMethod) {
			$('#method').val(actionMethod);
			if (actionMethod == 'layoutOrderItems')
				$('form').submit();//check sn
			else
				$('form')[0].submit();//don't need to check sn
		}

		//add self maintain item to cart
		function addItem(sfPartId,pnSysId, itemDesc) {
			// 			$('#selfMaintainPartId').val(sfPartId);
			// 			$('#sn').val("${m3210CreatePartsOrderForm.sn}");
			// 			$('#method').val('addPart');
			// 			$('form')[0].submit();

			var param = {
				method : "addPart",
				sn : "${m3210CreatePartsOrderForm.sn}",
				partSysId: pnSysId,
				selfMaintainPartId : sfPartId
			};
			jQuery.ajax({
				url : "m3210CreatePartsOrderAction.do",
				type : "post",
				dataType : "json",
				data : param,
				timeout : 20000,
				error : function(data) {
					//alert("Fail to Validate Address!");
					swal('<mtag:message key="WEB.BUTTON_ERROR"  escapeJS="true"  />', '<mtag:message key="WEB.ITEM_ADDED_FAILED" escapeJS="true" />');
					bRet = false;
				},
				success : function(data, status) {
					if (data.success!=true) {
						//$('#divMessage').html(data.message);
						//$("html, body").animate({ scrollTop: 0 }, "slow");
						swal('<mtag:message key="WEB.BUTTON_ERROR"  escapeJS="true"  />', '<mtag:message key="WEB.ITEM_ADDED_FAILED"  escapeJS="true" />' + data.message);
					} else {
						swal('<mtag:message key="WEB.RESULT_SUCCESS"  escapeJS="true" />', itemDesc+","+ '<mtag:message key="WEB.ITEM_ADDED_SUCCESS"  escapeJS="true" />' );

					}
				},
				async : false
			});
		}
	</script>
	<style>
		.sweet-alert { width: 700px!important;}
		div.alert-warning{ color: black; }
	</style>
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
						<h4 class="page-title"><mtag:message key="${not isVWLogin?'WEB.M1801SEARCHSN.ORDER_PARTS':'WEB.M3342CREATEVWRMA.SELF_MAINTENANCE'}" /><!--Order Parts--></h4>
					</div>
					<div class="col-lg-9 col-sm-8 col-md-8 col-xs-12">
						<ol class="breadcrumb">
							<li><a href="${ctx}/m3210CreatePartsOrderAction.do?method=layoutOrderItems"><mtag:message
		key="WEB.M1110ADDMODIFYBRANCH.HOME" /><!-- Home--></a></li>
							<li class="active"><mtag:message key="${not isVWLogin?'WEB.M1801SEARCHSN.ORDER_PARTS':'WEB.M3342CREATEVWRMA.SELF_MAINTENANCE'}" /></li>
						</ol>
					</div>
					<!-- /.col-lg-12 -->
				</div>
				<!-- .row -->
				<div class="row">
					<div class="col-sm-12">
						<div class="alert alert-warning">
							<mtag:message key="WEB.PARTS_ORDER_BANNER" />
							<!-- For security and privacy, this session is automatically cleared when you log out or close your web browser...-->
						</div>
					</div>
				</div>
				<form:form action="${ctx}/m3210CreatePartsOrderAction" id="m3210CreatePartsOrderForm"
					cssClass="form-horizontal " method="post" modelAttribute="m3210CreatePartsOrderForm">
					<c:if test="${empty m3210CreatePartsOrderForm.partsCategoryList}">

						<div class="row">
							<div class="col-sm-12">
								<div class="white-box">
									<h3 class="box-title m-b-0"><mtag:message key="WEB.M3210CREATEPARTSORDERITEMS.STATUS_BELOW" /><!-- To verify your warranty status, please enter your serial number below.--> </h3>
									<p class="text-muted m-b-30"></p>
									<div id="exampleValidator" class="wizard">

										<div class="wizard-content">
											<div class="wizard-pane active" role="tabpanel">
												<div class="form-group">
													<label for="sn" class="control-label"><mtag:message key="WEB.M1801SEARCHSN.SERIAL_NUMBER"/><!--Serial Number--></label>
													<div class="input-group m-t-10">
														<form:input id="sn" path="sn" onchange="$('#divUnitInfo').hide();"
															cssClass="validate[required] form-control AUTO_UPPERCASE" />
														<span class="input-group-btn">
															<button type="button" onclick="submitAction('layoutOrderItems')"
																class="btn waves-effect waves-light btn-danger btn-custom collapseble"><mtag:message key="WEB.M1801SEARCHSN.SEARCH"/><!--Search--></button>
														</span>

													</div>
													<c:if test="${not empty m3210CreatePartsOrderForm.message}">
														<div class="text-danger">${m3210CreatePartsOrderForm.message}</div>
													</c:if>
													<p>
														<span class="help-block"><a href="#" data-toggle="modal" data-target="#responsive-modal"><mtag:message key="WEB.M1801SEARCHSN.HOW_NUMBER"/><!--How do
																I find my product serial number?--></a> <!--a href="#">| Auto detect the product serial number.</a--></span>
													</p>
													<%@ include file="/GUSAWeb/web/header/DivFindSN.jsp"%>
													<!-- /.row -->

												</div>

											</div>
										</div>
									</div>
								</div>

							</div>
						</div>
					</c:if>


					<c:if test="${not empty m3210CreatePartsOrderForm.partsCategoryList}">

						<!-- .row show summary -->
						<div class="row">
							<div class="col-sm-12">
								<div class="white-box">
									<h3 class="box-title m-b-0 col-lg-6">
										<mtag:message key="WEB.M3210CREATEPARTSORDERITEMS.PARTS_PRODUCT"/><!--Parts of your product-->
										<code>${m3210CreatePartsOrderForm.modelName} (${m3210CreatePartsOrderForm.sn})</code>
									</h3>
									<div class="form-group col-lg-6 text-right">
										<ul class="list-inline">

										</ul>
									</div>
									<div class="col-md-6">
										<form:select path="partsCategory" cssClass="form-control" id="partsCategory"
											onchange="submitAction('layoutOrderItems');">
														<form:options items="${m3210CreatePartsOrderForm.partsCategoryList}" itemValue="value" itemLabel="label" />
										</form:select>
									</div>

									<div class="col-md-6 text-right">
										<a href="${ctx}/m3210CreatePartsOrderAction.do?method=layoutOrderItems">
											<button  type="button" class="btn btn-inverse waves-effect waves-light">
												<span><mtag:message key="WEB.M3210CREATEPARTSORDERITEMS.SELECT_ANOTHER_MODEL"/><!--Select Another Model--></span> <i class="fa fa-laptop m-l-5"></i>
											</button>
										</a> <a href="${ctx}/m3210CreatePartsOrderAction.do?method=layoutCart">
											<button  type="button" class="btn btn-danger waves-effect waves-light">
												<span><mtag:message key="WEB.M3210CREATEPARTSORDERITEMS.CHECKOUT"/><!--Checkout--></span> <i class="fa fa-credit-card m-l-5"></i>
											</button>
										</a>
									</div>
									<div class="clearfix"></div>
								</div>
							</div>
						</div>
						<!-- /.row of items -->
						<div class="row">
							<c:if test="${not empty m3210CreatePartsOrderForm.availableItemList}">
								<c:forEach items="${m3210CreatePartsOrderForm.availableItemList}" var="item">
									<div class="col-lg-3 col-md-3 col-sm-6 col-xs-12">
										<div class="white-box">
											<div class="product-img">
												<a href="#"><img src="${item.IMG_URL==''?'${ctx}/images/image_unavailable.png':item.IMG_URL}" width="200" height="200"/></a>
											</div>
											<div class="product-text">
												<h3 class="box-title m-b-0">${item.PART_SPEC}</h3>
												<div style="margin: 10px 0 30px 0;">
													<button class="btn btn-light waves-effect waves-light col-lg-12" id="sa-success" type="button"
														onclick="addItem('${item.SELF_MAINTAIN_PART_ID}','${item.COM_PART_SYS_ID}','${item.PART_SPEC} ${item.CATEGORY}')">
														<span><mtag:message key="WEB.M3210CREATEPARTSORDERITEMS.ADD_TO_CART"/><!--Add to cart--></span> <i class="fa fa-shopping-cart m-l-5"></i>
													</button>
												</div>
											</div>
										</div>
									</div>
								</c:forEach>
							</c:if>
						</div>

						<div class="col-lg-12 pull-left">

							<div class="pull-right m-t-20">
								<a href="${ctx}/m3210CreatePartsOrderAction.do?method=layoutOrderItems">
									<button  type="button"  class="btn btn-inverse waves-effect waves-light">
										<span><mtag:message key="WEB.M3210CREATEPARTSORDERITEMS.SELECT_ANOTHER_MODEL"/><!--Select Another Model--></span> <i class="fa fa-laptop m-l-5"></i>
									</button>
								</a> <a href="${ctx}/m3210CreatePartsOrderAction.do?method=layoutCart">
									<button type="button" class="btn btn-danger waves-effect waves-light">
										<span><mtag:message key="WEB.M3210CREATEPARTSORDERITEMS.CHECKOUT"/><!--Checkout--></span> <i class="fa fa-credit-card m-l-5"></i>
									</button>
								</a>
							</div>
						</div>
					</c:if>

					<form:hidden path="selfMaintainPartId" id="selfMaintainPartId" />
					<form:hidden path="method" id="method" />
					<form:hidden path="formEncode" id="formEncode" />
				</form:form>
			</div>
			<!-- /.row -->
            <c:if test="${not empty m3210CreatePartsOrderForm.ecrNoticeMsgTag}">
                <div id="divECRNotice" style="display:none;"><mtag:message key="${m3210CreatePartsOrderForm.ecrNoticeMsgTag}" /></div>
            </c:if>


		</div>
		<!-- /.container-fluid -->
		<footer class="footer text-center"><mtag:message key="WEB.M3340CREATERMAADDRESS.COPYRIGHT"/><!--Copyright--> &copy; <mtag:message key="WEB.M3340CREATERMACONFIRMATION.GETAC_INC"/><!--Getac Inc. All rights reserved.--> </footer>
	</div>
	<script type="text/javascript">
		$('#liOrderParts').addClass('active');
	</script>
</body>
</html>

