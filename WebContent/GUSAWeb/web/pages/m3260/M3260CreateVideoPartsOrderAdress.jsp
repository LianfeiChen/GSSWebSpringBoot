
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
		jQuery(document) .ready( function() {
			jQuery("#m3260CreateVideoPartsOrderForm").validationEngine();

			//init input and select oldValue
			$("input[type='text'], select").each(function() {
				this.oldValue = this.value;//init old value
			});

			//add trigger when validation succeed: disable all buttons
			$("#m3260CreateVideoPartsOrderForm").bind("jqv.form.result",
				function(event, errorFound) {
					if (!errorFound) {
						disableAllButtons();
						// $('#method').val('layoutConfirmation');
						//check if address changed
						var bChanged = false;
						$("input[type='text'], select").each( function() {
								if (this.oldValue != this.value)
									bChanged = true;
							});
						if (bChanged)
							$('#shipAddressId').val('');//clear ship address id
					}
				});
		});
		function processAction(Form,method) {
			$('#method').val(method);
			if(method=='finishRMA'){
				//invoke validation
				$('#m3260CreateVideoPartsOrderForm').submit();
			}
			else{
				Form.submit();
				disableAllButtons();
			}
		}

		//refresh statelist by country
		function updateStateList(country) {
			var param = {
				method : "getStateList",
				country : country
			};

			if(country!='USA'&&country!='CANADA'){
				//show it as a textbox
				if($('#state').prop('tagName')!='INPUT'){
					$('#state').remove();
					$('#divState').append('<input type="text" name="state" maxlength="20"   id="state" class="form-control">');
				}
				$('#lblState').text('<mtag:message key="WEB.M1110ADDMODIFYBRANCH.STATE/PROVINCE"/>');
			}
			else{
				//show it as a selectbox
				if($('#state').prop('tagName')!='SELECT'){
					$('#state').remove();
					$('#divState').append('<select name="state" id="state" class="validate[required] form-control"></select>');
				}
				$('#lblState').text('<mtag:message key="WEB.M1110ADDMODIFYBRANCH.STATE/PROVINCE"/>');
				//callJQueryAjax("m3340CreateRMAAction.do", param, callBackAddress, "Fail to Validate Address Detail!" );
				jQuery.ajax({
					url : "m3340CreateRMAAction.do",
					type : "post",
					dataType : "json",
					data : param,
					timeout : 20000,
					error : function(data) {
						alert("Fail to get state/province list!");
						bRet = false;
					},
					success : function(data, status) {
						if (data.success) {
							//clear statelist
							var stateCtrl = $('#state').empty();
							//add items
							var stateList = data.stateList;
							for (var iPtr = 0; iPtr < stateList.length; iPtr++) {
								stateCtrl.append("<option value='" + stateList[iPtr].value+ "'>"
												+ stateList[iPtr].label
												+ "</option>");
							}
						}
					},
					async : false
				});
			}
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
							<li><a href="../index.html">Home</a></li>
							<li class="active">Parts Order</li>
						</ol>
					</div>
					<!-- /.col-lg-12 -->
				</div>
 <!-- /.row -->
				<html:form action="/m3260CreateVideoPartsOrderAction.do" styleId="m3260CreateVideoPartsOrderForm" styleClass="form-horizontal " method="post">

					<div class="row">
						<div class="col-md-9 col-lg-9 col-sm-7">
							<div class="panel panel-danger">
								<div class="panel-wrapper collapse in" aria-expanded="true">
									<div class="panel-body">
										<div class="wizard">
											<div id="box">
												<div class="content">
													<div class="text-content">
														<span><b>Shipping Address</b></span>
													</div>
													<div class="text-content">
									<span>Please fill out all the Shipping information.<span class="span-font-color">* must required</span></span>
													</div>
												</div>
												<div class="form-group">
													<label><mtag:message key="WEB.M3210CREATEPARTSORDERADDRESS.CONTACT_NAME"/><!--*Contact Name--></label>
													<html:text property="contactName" styleId="contactName" maxlength="30"
															   styleClass="validate[required] form-control" />
												</div>
												<div class="form-group">
													<label><mtag:message key="WEB.M1110ADDMODIFYBRANCH.COMPANY_NAME"/><!--*Company Name--></label>
													<html:text property="companyName" styleId="companyName" maxlength="100"
															   styleClass="validate[required] form-control" />
												</div>
												<div class="form-group">
													<label><mtag:message key="WEB.M1110ADDMODIFYBRANCH.COUNTRY"/><!--*Country--></label>
													<html:select property="country" styleClass="validate[required] form-control" styleId="country"
																 onchange="updateStateList(this.value);">
														<html:optionsCollection property="countryList" />
													</html:select>
												</div>
												<div class="form-group">
													<label><mtag:message key="WEB.M3210CREATEPARTSORDERADDRESS.SHIPPING_ADDRESS_LINE_1"/><!--*Shipping Address Line 1--></label>
													<html:text property="address1" styleId="address1" maxlength="50"
															   styleClass="validate[required] form-control" />
												</div>
												<div class="form-group">
													<label><mtag:message key="WEB.M3210CREATEPARTSORDERADDRESS.SHIPPING_ADDRESS_LINE_2"/><!--Shipping Address Line 2--></label>
													<html:text property="address2" styleId="address2" maxlength="50" styleClass="form-control" />
												</div>
												<div class="form-group">
													<label><mtag:message key="WEB.M1110ADDMODIFYBRANCH.CITY"/><!--*City--></label>
													<html:text property="city" styleId="city" maxlength="30" styleClass="validate[required] form-control" />
												</div>


												<div class="form-group">
													<label id="lblState"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.STATE/PROVINCE"/><!-- State / Province --></label>
													<div id="divState">
														<html:select property="state"  styleClass="validate[required] form-control" styleId="state">
															<html:optionsCollection property="stateList" />
														</html:select>
													</div>
												</div>
												<div class="form-group">
													<label><mtag:message key="WEB.M1110ADDMODIFYBRANCH.ZIP/POSTAL_CODE"/><!--*Zip/ Postal Code--></label>
													<html:text property="postalcode" styleId="postalcode" maxlength="10"
															   styleClass="validate[required] form-control" />
												</div>
												<div class="form-group">
													<label><mtag:message key="WEB.M3210CREATEPARTSORDERADDRESS.CONTACT_PHONE"/><!--*Contact Phone--></label>
													<html:text property="phone" styleId="phone" maxlength="14" styleClass="validate[required] form-control" />
												</div>
												<div class="form-group">
													<label><mtag:message key="WEB.M3210CREATEPARTSORDERADDRESS.CONTACT_EMAIL"/><!--*Contact Email--></label>
													<html:text property="email" styleId="email" maxlength="100" styleClass="validate[required] form-control" />
												</div>


												<div class="pull-right">
													<div>
														<button type="button" class="btn wizard-back"  onclick="processAction(this.form,'backSelectCart')">
															Back  <i class="fa fa-arrow-left"></i>
														</button>
														&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
														<button type="button" class="btn btn-danger"  onclick="processAction(this.form,'finishRMA')">
															Create Order  <i class="fa fa-credit-card"></i>
														</button>
													</div>
												</div>
											</div>
										</div>
									</div>
								</div>
							</div>
						</div>

					</div>
					<!--row -->


					<html:hidden property="method" styleId="method" />
					<html:hidden property="shipAddressId" styleId="shipAddressId" />
					<html:hidden property="formEncode" styleId="formEncode" />
				</html:form>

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