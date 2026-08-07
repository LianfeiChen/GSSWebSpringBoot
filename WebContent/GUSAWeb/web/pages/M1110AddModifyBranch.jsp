
<%@ include file="/Header/TagHeader.jsp"%>
<html>
<%@ include file="/GUSAWeb/web/header/WebHead.jsp"%>


	<%@ include file="/Header/JQueryValidationHeader.jsp"%>
	<script type="text/javascript">
		jQuery(document).ready(
				function() {
					// binds form submission and fields to the validation engine
					jQuery("#M1110ActionForm").validationEngine();
					//add trigger when validation succeed: disable all buttons
					$("#M1110ActionForm").bind("jqv.form.result",
							function(event, errorFound) {
								if (!errorFound) {
									disableAllButtons();
								}
								;
							});
				});

		//copy ship address to bill address
		function copyAddress() {
			var arrShipToID = [ "shiptoFirstname", "shiptoSurname",
					"shiptophone", "shiptoFax", "shiptoMobile", "shiptoEmail",
					"shiptoaddr", "shiptoaddr2", "shiptocity", "shiptoCounty",
					"txtShiptoProvince", "shiptoState", "shiptocountry",
					"shiptozip", "shiptoCompanyName" ];
			var arrBillToID = [ "billtoFirstname", "billtoSurname",
					"billtophone", "billtoFax", "billtoMobile", "billtoEmail",
					"billtoaddr", "billtoaddr2", "billtocity", "billtoCounty",
					"txtBilltoProvince", "billtoState", "billtocountry",
					"billtozip", "billtoCompanyName" ];

			if (document.forms[0].checkboxCopyAddress.checked == true) {
				var country = $('#shiptocountry').val();
				var billCountry = $('#billtocountry').val();
				//switchStateProvince(country, 'shiptoState', 'txtShiptoProvince');
				switchStateProvince(country, 'billtoState', 'txtBilltoProvince');
				//copy addresses values
				for (var iPtr = 0; iPtr < arrShipToID.length; iPtr++) {
					$('#' + arrBillToID[iPtr]).val(
							$('#' + arrShipToID[iPtr]).val());
				}
				//check if country is changed
				if (country != billCountry) {
					updateStateList(country, 'billtoState');
					//copy state
					$('#billtoState').val($('#shiptoState').val());
				}

			} else {
				//clear bill addresses values
				for (var iPtr = 0; iPtr < arrShipToID.length; iPtr++) {
					$('#' + arrBillToID[iPtr]).val('');
				}
			}
		}

		function checkUsername(username) {
			var param = {
				method : "checkUsername",
				username : username
			};
			callJQueryAjax("commonAjaxAction.do", param, setUserInfo,
					"Fail to verify username!");
		}
		function setUserInfo(vResult) {
			if (!vResult.success)
				$('#username').focus();
			else {
				if ("" != vResult.data) {
					alert("Sorry this username has been used by another account, please try other username!");
					$('#username').val("");
					$('#username').focus();
				}
			}
		}

		//refresh statelist by country
		function updateStateList(country, stateId) {
			var param = {
				method : "getStateList",
				country : country
			};
			//callJQueryAjax("m3340CreateRMAAction.do", param, callBackAddress, "Fail to Validate Address Detail!" );
			jQuery
					.ajax({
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
								var stateCtrl = $('#' + stateId).empty();
								//add items
								var stateList = data.stateList;
								for (var iPtr = 0; iPtr < stateList.length; iPtr++) {
									stateCtrl
											.append("<option value='" + stateList[iPtr].value+ "'>"
													+ stateList[iPtr].label
													+ "</option>");
								}
							}
						},
						async : false
					});
		}
		 
		function initStateList()
		{
			if($('#shiptocountry').val()!='USA'&&$('#shiptocountry').val()!='CANADA'){
				switchStateProvince($('#shiptocountry').val(),'shiptoState','txtShiptoProvince');
				switchStateProvince($('#billtocountry').val(),'billtoState','txtBilltoProvince');
			}
		}
		
	</script>
<body class="fix-sidebar" onload="initStateList();">
	<!-- Preloader -->
	<div class="preloader">
		<div class="cssload-speeding-wheel"></div>
	</div>
	<div id="wrapper">

		<%@ include file="/GUSAWeb/web/header/WebTop.jsp"%>
		<%@ include file="/GUSAWeb/web/header/WebLeftNav.jsp"%>

		<!-- Page Content -->
		<div id="page-wrapper">
			<div class="container-fluid">
				<div class="row bg-title">
					<div class="col-lg-3 col-md-4 col-sm-4 col-xs-12">
						<h4 class="page-title"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.MY_ACCOUNT"/><!-- My Account --></h4>
					</div>
					<div class="col-lg-9 col-sm-8 col-md-8 col-xs-12">
						<ol class="breadcrumb">
							<li><a href="../index.html"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.HOME"/><!-- Home --></a></li>
							<li class="active"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.MY_ACCOUNT"/><!-- My Account --></li>
						</ol>
					</div>
					<!-- /.col-lg-12 -->
				</div>

				<!-- .row -->
				<div class="row">
					<div class="col-md-12 col-xs-12">
						<div class="white-box">
							<!-- my account menu-->
							<%@ include file="/GUSAWeb/web/pages/MyAccountInc.jsp"%>
							<div class="tab-content">
								<div class="tab-pane active" id="home">

									<div class="clearfix"></div>
								 
									<form:form action="${ctx}/M1110action.do" id="M1110ActionForm" cssClass="form-horizontal form-material"
										method="post" modelAttribute="M1110ActionForm">

										<div class="form-group">
											<h2 class="col-md-12 text-danger"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.PRIFILE"/><!-- Profile --></h2>
											<label class="col-md-12">*<mtag:message key="WEB.M1110LISTBRANCH.BRANCH_COMPANY_NAME"/><!-- Branch Company Name --></label>
											<div class="col-md-12">
												<form:input path="customer_name" id="customer_name"
													cssClass="form-control form-control-line validate[required]" />
											</div>
										</div>
										<div class="col-md-6">
											<div class="form-group">
												<h2 class="col-md-12 text-danger"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.SHIPPING_INFORMATION"/><!-- Shipping Information --><small><code>*<mtag:message key="WEB.M1110ADDMODIFYBRANCH.REQUIRED"/><!-- required --></code></small></h2>
												<label class="checkbox checkbox-info m-b-40 m-t-40"> </label>
												<label class="col-md-12">*<mtag:message key="WEB.M1110LISTBRANCH.BRANCH_COMPANY_NAME"/><!-- Company Name --></label>
												<div class="col-md-12">
													<form:input cssClass="form-control form-control-line validate[required] " path="shiptoCompanyName"
														id="shiptoCompanyName" />
												</div>
											</div>
											<div class="form-group">
												<label class="col-md-12">*<mtag:message key="WEB.M1190GUSAUSERADDRESS.CONTACT_PERSON"/><!-- Contact Person --></label>
												<div class="col-md-12">
													<form:input cssClass="form-control form-control-line   validate[required]" path="shiptoFirstname"
														id="shiptoFirstname" />
												</div>
											</div>
											<div class="form-group">
												<label class="col-md-12">*<mtag:message key="WEB.M1190GUSAUSERADDRESS.PHONE_NAME"/><!-- Phone Number --></label>
												<div class="col-md-12">
													<form:input path="shiptophone" id="shiptophone"
														cssClass="form-control form-control-line validate[required]" />
												</div>
											</div>
											<div class="form-group">
												<label class="col-md-12">*<mtag:message key="WEB.M1190GUSAUSERADDRESS.CELL_PHONE_NUMBER"/><!-- Cell Phone Number --></label>
												<div class="col-md-12">
													<form:input path="shiptoMobile" id="shiptoMobile"
														cssClass="form-control form-control-line  validate[required]" />
												</div>
											</div>
											<div class="form-group">
												<label for="example-email" class="col-md-12">*<mtag:message key="WEB.M1190GUSAUSERADDRESS.MAIL_ADDRESS"/><!-- Email Address --></label>
												<div class="col-md-12">
													<form:input path="shiptoEmail" id="shiptoEmail"
														cssClass="form-control form-control-line validate[required,custom[email]]" />
												</div>
											</div>
											<div class="form-group">
												<label class="col-sm-12">*<mtag:message key="WEB.M1190GUSAUSERADDRESS.COUNTRY"/><!-- Country --></label>
												<div class="col-sm-12">
													<form:select path="shiptocountry" id="shiptocountry"
														cssClass="form-control form-control-line  validate[required]"
														onchange="switchStateProvince($('#shiptocountry').val(),'shiptoState','txtShiptoProvince'); updateStateList(this.value, 'shiptoState')">
														<form:options items="${M1110ActionForm.countryList}" itemValue="value" itemLabel="label" />
													</form:select>
												</div>
											</div>

											<div class="form-group">
												<label class="col-md-12">*<mtag:message key="WEB.M1190GUSAUSERADDRESS.ADDRESS_1"/><!-- Address 1 --></label>
												<div class="col-md-12">
													<form:input path="shiptoaddr" id="shiptoaddr"
														cssClass="form-control form-control-line validate[required]" />
													<small class="text-danger"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.STREET_C/O"/><!-- Street address, P.O. box, c/o --></small>
												</div>
											</div>

											<div class="form-group">
												<label class="col-md-12"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.ADDRESS_2"/><!-- Address 2 --></label>
												<div class="col-md-12">
													<form:input path="shiptoaddr2" id="shiptoaddr2"
														cssClass="form-control form-control-line " />

													<small class="text-danger"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.APARTMENT_SUITE_UNIT_BUILDING_FLOOR_ETC"/><!-- Apartment, suite, unit, building, floor, etc. --></small>
												</div>
											</div>

											<div class="form-group">
												<label class="col-md-12"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.CITY"/><!-- City --></label>
												<div class="col-md-12">
													<form:input path="shiptocity" id="shiptocity"
														cssClass="form-control form-control-line validate[required]" />
												</div>
											</div>

											<!--div class="form-group">
												<label class="col-md-12">County</label>
												<div class="col-md-12">
													<form:input path="shiptoCounty" id="shiptoCounty" cssClass="form-control form-control-line " />

												</div>
											</div-->

											<div class="form-group">
												<label class="col-md-12"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.STATE/PROVINCE"/><!-- State/ Province --></label>
												<div class="col-md-12">
													<form:input path="txtShiptoProvince" id="txtShiptoProvince" tabindex="13" cssClass="form-control form-control-line validate[required]" style="display:none" />
													<form:select path="shiptoState" id="shiptoState"
														cssClass="form-control form-control-line v validate[required]">
														<form:options items="${M1110ActionForm.stateList}" itemValue="value" itemLabel="label" />
													</form:select>
												</div>
											</div>

											<div class="form-group">
												<label class="col-md-12"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.ZIP/POSTAL_CODE"/><!-- Zip/ Postal Code --></label>
												<div class="col-md-12">
													<form:input path="shiptozip" id="shiptozip"
														cssClass="form-control form-control-line validate[required]" />
												</div>
											</div>


										</div>

										<div class="col-md-6">
											<div class="form-group">
												<h2 class="col-md-12 text-danger">
													<mtag:message key="WEB.M1110ADDMODIFYBRANCH.BILLING_CONTACT_INFORMATION"/><!-- Billing Contact Information --> 
												</h2>
												<label class="checkbox checkbox-info m-b-30 m-t-20"> <input id="checkboxCopyAddress" name="checkboxCopyAddress" onclick="copyAddress()"
													type="checkbox"> <label for="checkboxCopyAddress" class="font-14"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.COPY_ADDRESS"/><!-- Copy billing information to -->
														<mtag:message key="WEB.M3210CREATEPARTSORDERADDRESS.SHIPPING_ADDRESS"/><!-- Shipping Address --></label>
												</label> 
												<label class="col-md-12">*<mtag:message key="WEB.M1110LISTBRANCH.BRANCH_COMPANY_NAME"/><!-- Company Name --></label>
												<div class="col-md-12">
													<form:input cssClass="form-control form-control-line validate[required] " path="billtoCompanyName"
														id="billtoCompanyName" />
												</div>
											</div>
											<div class="form-group">
												<label class="col-md-12">*<mtag:message key="WEB.M1190GUSAUSERADDRESS.CONTACT_PERSON"/><!-- Contact Person --></label>
												<div class="col-md-12">
													<form:input cssClass="form-control form-control-line   validate[required]" path="billtoFirstname"
														id="billtoFirstname" />
												</div>
											</div>
											<div class="form-group">
												<label class="col-md-12">*<mtag:message key="WEB.M1190GUSAUSERADDRESS.CELL_PHONE_NUMBER"/><!-- Phone Number --></label>
												<div class="col-md-12">
													<form:input path="billtophone" id="billtophone"
														cssClass="form-control form-control-line validate[required]" />
												</div>
											</div>
											<div class="form-group">
												<label class="col-md-12">*<mtag:message key="WEB.M1190GUSAUSERADDRESS.CELL_PHONE_NUMBER"/><!-- Cell Phone Number --></label>
												<div class="col-md-12">
													<form:input path="billtoMobile" id="billtoMobile"
														cssClass="form-control form-control-line  validate[required]" />
												</div>
											</div>
											<div class="form-group">
												<label for="example-email" class="col-md-12">*<mtag:message key="WEB.M1190GUSAUSERADDRESS.MAIL_ADDRESS"/><!-- Email Address --></label>
												<div class="col-md-12">
													<form:input path="billtoEmail" id="billtoEmail"
														cssClass="form-control form-control-line validate[required,custom[email]]" />
												</div>
											</div>
											<div class="form-group">
												<label class="col-sm-12">*<mtag:message key="WEB.M1190GUSAUSERADDRESS.COUNTRY"/><!-- Country --></label>
												<div class="col-sm-12">
													<form:select path="billtocountry" id="billtocountry"
														cssClass="form-control form-control-line  validate[required]"
														onchange="switchStateProvince($('#billtocountry').val(),'billtoState','txtBilltoProvince');updateStateList(this.value, 'billtoState')">
														<form:options items="${M1110ActionForm.countryList}" itemValue="value" itemLabel="label" />
													</form:select>
												</div>
											</div>

											<div class="form-group">
												<label class="col-md-12">*<mtag:message key="WEB.M1190GUSAUSERADDRESS.ADDRESS_1"/><!-- Address 1 --></label>
												<div class="col-md-12">
													<form:input path="billtoaddr" id="billtoaddr"
														cssClass="form-control form-control-line validate[required]" />
													<small class="text-danger"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.STREET_C/O"/><!-- Street address, P.O. box, c/o --></small>
												</div>
											</div>

											<div class="form-group">
												<label class="col-md-12"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.ADDRESS_2"/><!-- Address 2 --></label>
												<div class="col-md-12">
													<form:input path="billtoaddr2" id="billtoaddr2"
														cssClass="form-control form-control-line " />

													<small class="text-danger"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.APARTMENT_SUITE_UNIT_BUILDING_FLOOR_ETC"/><!-- Apartment, suite, unit, building, floor, etc. --></small>
												</div>
											</div>

											<div class="form-group">
												<label class="col-md-12"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.CITY"/><!-- City --></label>
												<div class="col-md-12">
													<form:input path="billtocity" id="billtocity"
														cssClass="form-control form-control-line validate[required]" />
												</div>
											</div>

											<!--div class="form-group">
												<label class="col-md-12">County</label>
												<div class="col-md-12">
													<form:input path="billtoCounty" id="billtoCounty" cssClass="form-control form-control-line " />

												</div>
											</div-->

											<div class="form-group">
												<label class="col-md-12"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.STATE/PROVINCE"/><!-- State/ Province --></label>
												<div class="col-md-12">
													<form:input path="txtBilltoProvince" id="txtBilltoProvince" tabindex="33" cssClass="form-control form-control-line validate[required]" style="display:none" />
													<form:select path="billtoState" id="billtoState"
														cssClass="form-control form-control-line   validate[required]">
														<form:options items="${M1110ActionForm.stateList}" itemValue="value" itemLabel="label" />
													</form:select>
												</div>
											</div>

											<div class="form-group">
												<label class="col-md-12"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.ZIP/POSTAL_CODE"/><!-- Zip/ Postal Code --></label>
												<div class="col-md-12">
													<form:input path="billtozip" id="billtozip"
														cssClass="form-control form-control-line validate[required]" />
												</div>
											</div>
										</div>

										<div class="col-md-12">
											<div class="form-group">
												<h2 class="col-md-12 text-danger"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.BRANCH_ADMIN"/><!-- Branch Admin User Information --></h2>
												<label class="col-md-12"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.BRANCH_USER_NAME"/><!-- Branch User Name --></label>
												<div class="col-md-12">
													<form:input
														cssClass="form-control form-control-line validate[required,minSize[8],maxSize[100],custom[email]]"
														path="username" id="username" size="20" maxlength="100" tabindex="41"
														onchange="checkUsername(this.value)" />
													<small class="text-danger"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.USERNAME_ADDRESS"/><!-- username should be an email address.  --></small>
												</div>
											</div>


											<div class="form-group">
												<label class="col-md-12"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.BRANCH_USER_FULL_NAME"/><!-- Branch User Full Name --></label>
												<div class="col-md-12">
													<form:input path="firstname" cssClass="form-control form-control-line validate[required]" />
												</div>
											</div>


											<div class="form-group">
												<label class="col-md-12"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.PASSWORD"/><!-- Password --> <code><mtag:message key="WEB.M1110ADDMODIFYBRANCH.GENERATE_STRONGER_PASSWORD"/><!-- Generate stronger password --></code></label>
												<div class="col-md-12">
													<form:password path="password" id="password"
														cssClass="form-control form-control-line validate[required,minSize[8]]" size="20" maxlength="20" />
													<small class="text-danger"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.8_CHARACTER_DIGIT"/><!-- 8 characters minimum, One uppercase character, One digit. --></small>
												</div>
											</div>
											<div class="form-group">
												<label class="col-md-12"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.CONFIRM_NEW_PASSWORD"/><!-- Confirm New Password --></label>
												<div class="col-md-12">
													<input type="password" id="cfmpwd"
														class="form-control form-control-line validate[required,equals[password]]" size="20" maxlength="20" />
												</div>
											</div>
											<div class="form-group">
												<div class="col-sm-12 text-right">
													<button class="btn btn-danger"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.SUBMIT"/><!-- Submit --></button>
												</div>

												<form:hidden path="method" id="method" />
												<form:hidden path="branchOrgId" id="branchOrgId" />
												<form:hidden path="branchEmpSysId" id="branchEmpSysId" />
											</div>
										</div>
										<div class="clearfix"></div>
									</form:form>
								</div>
							</div>
						</div>
					</div>
				</div>
				<!-- /.row -->

			</div>


			<!-- /.container-fluid -->
			<footer class="footer text-center"><mtag:message key="WEB.CONTACT-APAC.COPRIGHT_RESERVED"/><!-- Copyright &copy; Getac Inc. All rights reserved -->. </footer>
		</div>
	</div>
	<script type="text/javascript">
		$('#liMyAccount').addClass('active');
		$('#liBranchesTab').addClass('active tab');
	</script>
</body>
</html>