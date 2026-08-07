
<%@ include file="/Header/TagHeader.jsp"%>
<html>
<c:if test="${is_KA=='Y'}">
<%@ include file="/GUSAWeb/web/kasp_header/kasp_WebHead.jsp"%>
</c:if>
<c:if test="${isVideo=='true'}">
<%@ include file="/Video/header/WebHead.jsp"%>
</c:if>

<c:if test="${is_KA!='Y' and isVideo!='true'}">
<%@ include file="/GUSAWeb/web/header/WebHead.jsp"%>
</c:if>


<body class="fix-sidebar">
	<%@ include file="/Header/JQueryValidationHeader.jsp"%>
	<script type="text/javascript">
		jQuery(document).ready(
				function() {
					// binds form submission and fields to the validation engine
					jQuery("#M1190ActionForm").validationEngine();

					//add trigger when validation succeed: disable all buttons
					$("#M1190ActionForm").bind("jqv.form.result",
							function(event, errorFound) {
								if (!errorFound) {
									errorFound=!checkAddresses();
									if(!errorFound)
										disableAllButtons();
								}
							});
				});
		//copy ship address to bill address
		function copyAddress() {
			var arrShipToID = [
			     				"shiptoFirstname", "shiptoSurname", "shiptophone","shiptoMobile", "shiptoEmail",
			     				"shiptoaddr","shiptoaddr2", "shiptocity","shiptoCounty", "shiptoState",
			     				"shiptocountry", "shiptozip","shiptoCompanyName"];
			var arrBillToID = [ 
			                   "billtoFirstname", "billtoSurname","billtophone", "billtoMobile", "billtoEmail",
			     			   "billtoaddr", "billtoaddr2", "billtocity","billtoCounty","billtoState",
			     			   "billtocountry", "billtozip","billtoCompanyName" ];
			
			if ($('#checkboxCopyAddress').prop('checked') == true) {
				//copy addresses values
				for ( var iPtr = 0; iPtr < arrShipToID.length; iPtr++) {
					$('#'+arrShipToID[iPtr]).val ($('#'+arrBillToID[iPtr]).val());
				}

			} else {
				//clear bill addresses values
				for ( var iPtr = 0; iPtr < arrShipToID.length; iPtr++) {
					$('#'+arrShipToID[iPtr]).val ('');
				}

			}
		}
		
		//check if bill to and ship to are valid
		function checkAddresses()
		{
			if('${m3340CreateRMAForm.country}' =='USA'||'${m3340CreateRMAForm.country}' =='CANADA'){
				bBill=validateAddress( $("#billtocity").val(), $("#billtocountry").val(),  $("#billtozip").val(), $("#billtoState").val());
				bShip = bBill;
				if($("#billtocity").val()!=$("#shiptocity").val()|| 
					$("#billtozip").val()!= $("#shiptozip").val() ||
					$("#billtoState").val()!=$("#shiptoState").val()
					)
					bShip=validateAddress( $("#shiptocity").val(), $("#shiptocountry").val(),  $("#shiptozip").val(), $("#shiptoState").val());
				return bBill && bShip;
				
			}
			else
				return true;
		}
		
		//call ajax to validate address for USA or Canada
		function validateAddress(city, country, zip,state){
			bRet = true;
			var param = {
					method : "validatePostalCode",
					city: city,
					country: country,
					postalcode: zip,
					state: state
				};		
			jQuery.ajax({
			    url: "m3340CreateRMAAction.do",
			    type: "post",
		        dataType: "json",
		        data: param,
		        timeout:  20000,
		        error: function(data) {
		        	alert("Fail to Validate Address!");
		        	bRet = false;
		        }, 
		        success: function(data, status) {
		        	if(!data.success){
		        		alert(data.message);
		        		//$('#divMessage').html(data.message);
		        		//$("html, body").animate({ scrollTop: 0 }, "slow");
		        	}
		        	bRet = data.success;
		        },
			    async:false
			  });
			 
			return bRet;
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
<c:if test="${isVideo=='true'}">
		<%@ include file="/Video/header/WebTop.jsp"%>
		<%@ include file="/Video/header/WebLeftNav.jsp"%>
</c:if>
<c:if test="${is_KA!='Y' and isVideo!='true'}">
		<%@ include file="/GUSAWeb/web/header/WebTop.jsp"%>
		<%@ include file="/GUSAWeb/web/header/WebLeftNav.jsp"%>
</c:if>

		<!-- Page Content -->
		<!-- Page Content -->
		<div id="page-wrapper">
			<div class="container-fluid">
				<div class="row bg-title">
					<div class="col-lg-3 col-md-4 col-sm-4 col-xs-12">
						<h4 class="page-title"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.MY_ACCOUNT"/><!--   My Account--> </h4>
					</div>
					<div class="col-lg-9 col-sm-8 col-md-8 col-xs-12">
						<ol class="breadcrumb">
							<li><a href="../index.html"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.HOME"/><!-- Home--></a></li>
							<li class="active"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.MY_ACCOUNT"/><!--   My Account--> </li>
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
									<form:form action="${ctx}/M1190Action.do" id="M1190ActionForm" cssClass="form-horizontal form-material"
										method="post" modelAttribute="M1190ActionForm" >
										<div class="col-md-6">
											<div class="form-group">
												<h2 class="col-md-12 text-danger">
												<mtag:message key="WEB.M1110ADDMODIFYBRANCH.BILLING_CONTACT_INFORMATION"/>
													<!-- Billing Contact Information--> <small><code>
													<mtag:message key="WEB.M1110ADDMODIFYBRANCH.REQUIRED"/>
													<!--*required-->
													</code></small>
												</h2>
												<label class="checkbox checkbox-info m-b-40 m-t-40"> </label> <label class="col-md-12">
												<mtag:message key="WEB.M1190GUSAUSERADDRESS.COMPANY_NAME"/>
												<!--Company Name-->
												</label>
												<div class="col-md-12">
													<form:input cssClass="form-control form-control-line validate[required] " path="billtoCompanyName"
														id="billtoCompanyName" />
												</div>
											</div>
											<div class="form-group">
												<label class="col-md-12"><mtag:message key="WEB.M1190GUSAUSERADDRESS.CONTACT_PERSON"/><!--Contact Person--></label>
												<div class="col-md-12">
													<form:input cssClass="form-control form-control-line   validate[required]" path="billtoFirstname"
														id="billtoFirstname" />
												</div>
											</div>
											<div class="form-group">
												<label class="col-md-12"><mtag:message key="WEB.M1190GUSAUSERADDRESS.PHONE_NAME"/><!--Phone Number--></label>
												<div class="col-md-12">
													<form:input path="billtophone" id="billtophone"
														cssClass="form-control form-control-line validate[required]" />
												</div>
											</div>
											<div class="form-group">
												<label class="col-md-12"><mtag:message key="WEB.M1190GUSAUSERADDRESS.CELL_PHONE_NUMBER"/><!--Cell Phone Number--></label>
												<div class="col-md-12">
													<form:input path="billtoMobile" id="billtoMobile"
														cssClass="form-control form-control-line  validate[required]" />
												</div>
											</div>
											<div class="form-group">
												<label for="billtoEmail" class="col-md-12"><mtag:message key="WEB.M1190GUSAUSERADDRESS.MAIL_ADDRESS"/><!--Email Address--></label>
												<div class="col-md-12">
													<form:input path="billtoEmail" id="billtoEmail"
														cssClass="form-control form-control-line validate[required,custom[email]]" />
												</div>
											</div>
											<div class="form-group">
												<label class="col-sm-12"><mtag:message key="WEB.M1190GUSAUSERADDRESS.COUNTRY"/><!--Country--></label>
												<div class="col-sm-12">
													${M1190ActionForm.billtocountry}
													<form:hidden path="billtocountry" id="billtocountry" />
													<!--html:select property="billtocountry" styleId="billtocountry"
														styleClass="form-control form-control-line  validate[required]"
														onchange="updateStateList(this.value, 'billtoState')">
														<! html:optionsCollection property="countryList" />
													<! /html:select-->
												</div>
											</div>

											<div class="form-group">
												<label class="col-md-12"><mtag:message key="WEB.M1190GUSAUSERADDRESS.ADDRESS_1"/><!--Address 1--></label>
												<div class="col-md-12">
													<form:input path="billtoaddr" id="billtoaddr"
														cssClass="form-control form-control-line validate[required]" />
													<small class="text-danger"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.STREET_C/O"/><!--Street address, P.O. box, c/o--></small>
												</div>
											</div>

											<div class="form-group">
												<label class="col-md-12"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.ADDRESS_2"/><!--Address 2--></label>
												<div class="col-md-12">
													<form:input path="billtoaddr2" id="billtoaddr2"
														cssClass="form-control form-control-line fieldinput2" />

													<!-- small class="text-danger">Apartment, suite, unit, building, floor, etc.</small -->
												</div>
											</div>

											<div class="form-group">
												<label class="col-md-12"><mtag:message key="WEB.M1190GUSAUSERADDRESS.CITY"/><!--City--></label>
												<div class="col-md-12">
													<form:input path="billtocity" id="billtocity"
														cssClass="form-control form-control-line validate[required]" />
												</div>
											</div>

											<div class="form-group">
												<label class="col-md-12"><mtag:message key="WEB.M1190GUSAUSERADDRESS.COUNTY"/><!--County--></label>
												<div class="col-md-12">
													<form:input path="billtoCounty" id="billtoCounty" cssClass="form-control form-control-line " />

												</div>
											</div>

											<div class="form-group">
												<label class="col-md-12"><mtag:message key="WEB.M1190GUSAUSERADDRESS.STATE/PROVINCE"/><!--State/ Province--></label>
												<div class="col-md-12">
													<c:if test="${m3340CreateRMAForm.country =='USA'||m3340CreateRMAForm.country =='CANADA'}">
														<form:select path="billtoState" id="billtoState"
															cssClass="form-control form-control-line v validate[required]">
															<form:options items="${M1190ActionForm.usaStateList}" itemValue="value" itemLabel="label" />
														</form:select>
													</c:if>
													<c:if test="${m3340CreateRMAForm.country !='USA'||m3340CreateRMAForm.country !='CANADA'}">
														<form:input path="billtoState" id="billtoState" cssClass="form-control form-control-line " />
													</c:if>
												</div>
											</div>

											<div class="form-group">
												<label class="col-md-12"><mtag:message key="WEB.M1190GUSAUSERADDRESS.ZIP/POSTAL_CODE"/><!--Zip/ Postal Code--></label>
												<div class="col-md-12">
													<form:input path="billtozip" id="billtozip"
														cssClass="form-control form-control-line validate[required]" />
												</div>
											</div>
											
											<c:if test="${country_group=='EEA'}">
												<div class="form-group">
													<label class="col-md-12"><mtag:message key="WEB.VAT"/> </label>
													<div class="col-md-12">
														<form:input path="billVatNumber" id="billVatNumber" cssClass="form-control form-control-line validate[required]"/>
														<small class="text-danger"><mtag:message key="WEB.M1190GUSAUSERADDRESS.VAT_IS_NOT_NULL"/></small>
													</div>
												</div>
											</c:if>
										</div>

										<div class="col-md-6">
											<div class="form-group">
												<h2 class="col-md-12 text-danger"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.SHIPPING_INFORMATION"/><!--Shipping Information--></h2>
												<div class="checkbox checkbox-info m-b-30 m-t-20"> 
													<input id="checkboxCopyAddress" name="checkboxCopyAddress" onclick="copyAddress()" type="checkbox"> 
													
													<label for="checkboxCopyAddress" class="font-14"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.COPY_ADDRESS"/><!--Copy billing information to Shipping Address--></label>
												</div> 
												<label class="col-md-12"><mtag:message key="WEB.M1190GUSAUSERADDRESS.COMPANY_NAME"/><!--Company Name--></label>
												<div class="col-md-12">
													<form:input cssClass="form-control form-control-line validate[required] " path="shiptoCompanyName"
														id="shiptoCompanyName" />
												</div>
											</div>
											<div class="form-group">
												<label class="col-md-12"><mtag:message key="WEB.M1190GUSAUSERADDRESS.CONTACT_PERSON"/><!--Contact Person--></label>
												<div class="col-md-12">
													<form:input cssClass="form-control form-control-line   validate[required]" path="shiptoFirstname"
														id="shiptoFirstname" />
												</div>
											</div>
											<div class="form-group">
												<label class="col-md-12"><mtag:message key="WEB.M1190GUSAUSERADDRESS.PHONE_NAME"/><!--Phone Number--></label>
												<div class="col-md-12">
													<form:input path="shiptophone" id="shiptophone"
														cssClass="form-control form-control-line validate[required]" />
												</div>
											</div>
											<div class="form-group">
												<label class="col-md-12"><mtag:message key="WEB.M1190GUSAUSERADDRESS.CELL_PHONE_NUMBER"/><!--Cell Phone Number--></label>
												<div class="col-md-12">
													<form:input path="shiptoMobile" id="shiptoMobile"
														cssClass="form-control form-control-line  validate[required]" />
												</div>
											</div>
											<div class="form-group">
												<label for="shiptoEmail" class="col-md-12"><mtag:message key="WEB.M1190GUSAUSERADDRESS.MAIL_ADDRESS"/><!--Email Address--></label>
												<div class="col-md-12">
													<form:input path="shiptoEmail" id="shiptoEmail"
														cssClass="form-control form-control-line validate[required,custom[email]]" />
												</div>
											</div>
											<div class="form-group">
												<label class="col-sm-12"><mtag:message key="WEB.M1190GUSAUSERADDRESS.COUNTRY"/><!--Country--></label>
												<div class="col-sm-12">
													${M1190ActionForm.shiptocountry}
													<form:hidden path="shiptocountry" id="shiptocountry"/>
													<!--html:select property="shiptocountry" styleId="shiptocountry"
														styleClass="form-control form-control-line  validate[required]"
														onchange="updateStateList(this.value, 'shiptoState')">
														<!html:optionsCollection property="countryList" />
													<! /html:select-->
												</div>
											</div>

											<div class="form-group">
												<label class="col-md-12"><mtag:message key="WEB.M1190GUSAUSERADDRESS.ADDRESS_1"/><!--Address 1--></label>
												<div class="col-md-12">
													<form:input path="shiptoaddr" id="shiptoaddr"
														cssClass="form-control form-control-line validate[required]" />
													<small class="text-danger"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.STREET_C/O"/><!--Street address, P.O. box, c/o--></small>
												</div>
											</div>

											<div class="form-group">
												<label class="col-md-12"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.ADDRESS_2"/><!--Address 2--></label>
												<div class="col-md-12">
													<form:input path="shiptoaddr2" id="shiptoaddr2"
														cssClass="form-control form-control-line fieldinput2" />

													<!--small class="text-danger">Apartment, suite, unit, building, floor, etc.</small -->
												</div>
											</div>

											<div class="form-group">
												<label class="col-md-12"><mtag:message key="WEB.M1190GUSAUSERADDRESS.CITY"/><!--City--></label>
												<div class="col-md-12">
													<form:input path="shiptocity" id="shiptocity"
														cssClass="form-control form-control-line validate[required]" />
												</div>
											</div>

											<div class="form-group">
												<label class="col-md-12"><mtag:message key="WEB.M1190GUSAUSERADDRESS.COUNTY"/><!--County--></label>
												<div class="col-md-12">
													<form:input path="shiptoCounty" id="shiptoCounty" cssClass="form-control form-control-line " />

												</div>
											</div>

											<div class="form-group">
												<label class="col-md-12"><mtag:message key="WEB.M1190GUSAUSERADDRESS.STATE/PROVINCE"/><!--State/ Province--></label>
												<div class="col-md-12">
													
													<c:if test="${m3340CreateRMAForm.country =='USA'||m3340CreateRMAForm.country =='CANADA'}">
														<form:select path="shiptoState" id="shiptoState"
															cssClass="form-control form-control-line v validate[required]">
															<form:options items="${M1190ActionForm.usaStateList}" itemValue="value" itemLabel="label" />
														</form:select>
													</c:if>
													<c:if test="${m3340CreateRMAForm.country !='USA'&&m3340CreateRMAForm.country !='CANADA'}">
														<form:input path="shiptoState" id="shiptoState" cssClass="form-control form-control-line "  />
													</c:if>
												</div>
											</div>

											<div class="form-group">
												<label class="col-md-12"><mtag:message key="WEB.M1190GUSAUSERADDRESS.ZIP/POSTAL_CODE"/><!--Zip/ Postal Code--></label>
												<div class="col-md-12">
													<form:input path="shiptozip" id="shiptozip"
														cssClass="form-control form-control-line validate[required]" />
												</div>
											</div>


										</div>
										<div class="col-md-12">
											<div class="form-group">
												<div class="col-sm-12 text-right">
													<button class="btn btn-danger"><mtag:message key="WEB.M1110ADDMODIFYUSER.UPDATE"/><!--Update--></button>
												</div>
											</div>
										</div>
										<input type="hidden" name="sub" value="updateGUSAUserAddress" >
									</form:form>
									<div class="clearfix"></div>
								</div>
							</div>
						</div>
					</div>
				</div>
				<!-- /.row -->

			</div>
			<!-- /.container-fluid -->
			
 
			<footer class="footer text-center"><mtag:message key="WEB.M3340CREATERMAADDRESS.COPYRIGHT"/> <!--Copyright--> &copy;<mtag:message key="WEB.M3340CREATERMACONFIRMATION.GETAC_INC"/><!--Getac Inc. All rights reserved.--> </footer>
		</div>

	</div>
	<script type="text/javascript">
		$('#liMyAccount').addClass('active');
		$('#liAddressTab').addClass('active tab');
	</script>


</body>
</html>