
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
<%@ include file="/Header/GoogleGeoHeader.jsp"%>	
	<script type="text/javascript">
		//init validator
		jQuery(document) .ready( function() {
			jQuery("#m3210CreatePartsOrderForm").validationEngine();
			//init input and select oldValue
			$("input[type='text'], select").each(function() {
				this.oldValue = this.value;//init old value 
			});
			checkUKIMS();
			//init state
			var country = $('#country').val();
			if(country!='USA'&&country!='CANADA')
				updateStateList(country);
			//add trigger when validation succeed: disable all buttons
			$("#m3210CreatePartsOrderForm").bind("jqv.form.result",
				function(event, errorFound) {
					if (!errorFound) {
						disableAllButtons();
						$('#method').val('layoutConfirmation');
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
		
		
		function validateAddressCallback(isValid, newAddress){
			if(!isValid){
				alert("Address is invalid, please check it!");
				return;
			}
			else{
				//check if form validates
				$('#m3210CreatePartsOrderForm').submit();	
			}
		}
		//call ajax to validate address
		function validateAddress() {
			//check if form validates
			if(!$('#m3210CreatePartsOrderForm').validationEngine('validate'))
				return false;
// 			var currentAddress = $("#address1").val() +" "+$("#address2").val() +", "+
// 			$("#city").val() +", "+
// 			$("#state").val() +", "+
// 			$("#postalcode").val() +", "+
// 			$("#country").val();
// 			validAddressByGeo(currentAddress, validateAddressCallback);
			
			//var widget=new GeoAddressWidget('companyName','address1','address2','city','state','postalcode','country');
			//widget.validatePostalCode(validateAddressCallback);			
			$('#m3210CreatePartsOrderForm').submit();			
			/*
			disableAllButtons();
			bRet = true;
			var param = {
				method : "validatePostalCode",
				city : $('#city').val(),
				country : $('#country').val(),
				postalcode : $('#postalcode').val(),
				state : $('#state').val()
			};
			//callJQueryAjax("m3340CreateRMAAction.do", param, callBackAddress, "Fail to Validate Address Detail!" );
			jQuery.ajax({
				url : "m3340CreateRMAAction.do",
				type : "post",
				dataType : "json",
				data : param,
				timeout : 20000,
				error : function(data) {
					alert("Fail to Validate Address!");
					bRet = false;
				},
				success : function(data, status) {
					if (!data.success)
						$('#divMessage').html(data.message);
					bRet = data.success;
				},
				async : false
			});
			if (!bRet)
				enableAllButtons();
			return bRet;
			*/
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
		function submitAction(actionMethod) {
			$('#method').val(actionMethod);
			if('layoutShipment'==actionMethod)
				validateAddress();	
			else
				$('form')[0].submit();
		}
		function checkUKIMS() {
			return;
			var postCode = $('#postalcode').val();
			if($('#country').val() == 'UK' && postCode.trim().startsWith("BT")){
				$('#divUKIMS').show()
			}
			else {
				$('#divUKIMS').hide()
			}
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
				<!-- .row -->
				<div class="row">
					<div class="col-sm-12">
						<div class="white-box">
							<div id="exampleValidator" class="wizard">

								<form:form action="${ctx}/m3210CreatePartsOrderAction" id="m3210CreatePartsOrderForm"
									cssClass="form-horizontal " method="post"   modelAttribute="m3210CreatePartsOrderForm">
									<div class="wizard-content">
										<div class="wizard-pane active" role="tabpanel">
											<div class="form-group">
												<div class="col-md-8">
													<h3 class="box-title m-b-0"><mtag:message key="WEB.M3210CREATEPARTSORDERADDRESS.SHIPPING_ADDRESS"/><!--Shipping Address--></h3>
													<p class="text-muted m-b-30 font-13">
														<mtag:message key="WEB.M3344CREATEAESRMAADDRESS.PLEASE"/><!--Please fill out all of the Shipping information.-->
														<code><!-- * must required --><mtag:message key="WEB.M3210CREATEPARTSORDERADDRESS.MUST_REQUIRED"/></code>
													</p>
													<div id="divMessage" class="text-danger"></div>
													<div class="row">
														<div class="col-sm-12 col-xs-12">
															<div class="form-group">
																<label><mtag:message key="WEB.M3210CREATEPARTSORDERADDRESS.CONTACT_NAME"/><!--*Contact Name--></label>
																<form:input path="contactName" id="contactName" maxlength="30"
																	cssClass="validate[required] form-control" />
															</div>
															<div class="form-group">
																<label><mtag:message key="WEB.M1110ADDMODIFYBRANCH.COMPANY_NAME"/><!--*Company Name--></label>
																<form:input path="companyName" id="companyName" maxlength="100"
																	cssClass="validate[required] form-control" />
															</div>
															<div class="form-group">
																<label><mtag:message key="WEB.M1110ADDMODIFYBRANCH.COUNTRY"/><!--*Country--></label>
																<form:select path="country" cssClass="validate[required] form-control" id="country"
																	onchange="updateStateList(this.value);">
																																			<form:options items="${m3210CreatePartsOrderForm.countryList}" itemValue="value" itemLabel="label" />
																</form:select>
															</div>
															<div class="form-group">
																<label><mtag:message key="WEB.M3210CREATEPARTSORDERADDRESS.SHIPPING_ADDRESS_LINE_1"/><!--*Shipping Address Line 1--></label>
																<form:input path="address1" id="address1" maxlength="50"
																	cssClass="validate[required] form-control" />
															</div>
															<div class="form-group">
																<label><mtag:message key="WEB.M3210CREATEPARTSORDERADDRESS.SHIPPING_ADDRESS_LINE_2"/><!--Shipping Address Line 2--></label>
																<form:input path="address2" id="address2" maxlength="50" cssClass="form-control" />
															</div>
															<div class="form-group">
																<label><mtag:message key="WEB.M1110ADDMODIFYBRANCH.CITY"/><!--*City--></label>
																<form:input path="city" id="city" maxlength="30" cssClass="validate[required] form-control" />
															</div>


															<div class="form-group">
											                    <label id="lblState"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.STATE/PROVINCE"/><!-- State / Province --></label>
											                    <div id="divState">
											                    <form:select path="state"  cssClass="validate[required] form-control" id="state">
																																			<form:options items="${m3210CreatePartsOrderForm.stateList}" itemValue="value" itemLabel="label" />
																</form:select>
																</div>																
															</div>
															<div class="form-group">
																<label><mtag:message key="WEB.M1110ADDMODIFYBRANCH.ZIP/POSTAL_CODE"/><!--*Zip/ Postal Code--></label>
																<form:input path="postalcode" id="postalcode" maxlength="10" onchange="checkUKIMS()"
																		   cssClass="validate[required] form-control" />
															</div>
															<div class="form-group">
																<label><mtag:message key="WEB.M3210CREATEPARTSORDERADDRESS.CONTACT_PHONE"/><!--*Contact Phone--></label>
																<form:input path="phone" id="phone" maxlength="14" cssClass="validate[required] form-control" />
															</div>
															<div class="form-group">
																<label><mtag:message key="WEB.M3210CREATEPARTSORDERADDRESS.CONTACT_EMAIL"/><!--*Contact Email--></label>
																<form:input path="email" id="email" maxlength="100" cssClass="validate[required] form-control" />
															</div>
															<div class="form-group" id="divUKIMS" style="display:none">
																<div class="errorMessage">
																	Getac has identified your device is linked to return address in Northern Ireland.
																	As such Getac wishes to update you to check and ensure you are compliant to the UK government Windsor Framework being applied from the 30th September 2024.
																	Please provide you UKIMS approval number (if applicable)
																</div>
																<br/>
																<label>UKIMS Number</label>
																<form:input path="ukIMS" id="ukIMS" maxlength="100"  cssClass="validate[maxByteSize[100]] form-control"/>
															</div>
															<div class="wizard-buttons">
																<a class="wizard-back" href="javascript:return;" role="button" onclick="submitAction('layoutCart');"><mtag:message key="WEB.M3340CREATERMAPROBLEM.BACK"/><!--Back--></a> &nbsp;
																<a role="button" class="wizard-next" onclick="submitAction('layoutShipment');"><mtag:message key="WEB.M3210CREATEPARTSORDERADDRESS.NEXT"/><!--Next--></a>
															</div>
														</div>
													</div>
												</div>
											</div>
										</div>



									</div>
									<form:hidden path="method" id="method" />
									<form:hidden path="shipAddressId" id="shipAddressId" />

									<form:hidden path="formEncode" id="formEncode" />
								</form:form>
							</div>

						</div>
					</div>
				</div>
				<!-- /.row -->

			</div>
			<!-- /.container-fluid -->
			<footer class="footer text-center"><mtag:message key="WEB.M3340CREATERMAADDRESS.COPYRIGHT"/><!--Copyright--> &copy; <mtag:message key="WEB.M3340CREATERMACONFIRMATION.GETAC_INC"/><!--Getac Inc. All rights reserved.--> </footer>
		</div>
	</div>
	<script type="text/javascript">
		$('#liOrderParts').addClass('active');
	</script>
</body>
</html>
