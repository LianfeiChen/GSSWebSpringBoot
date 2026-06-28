
<%@ include file="/Header/TagHeader.jsp"%>
<html>
 
<%@ include file="/GUSAWeb/web/header/WebHead.jsp"%>

<body class="fix-sidebar">
<%@ include file="/Header/JQueryValidationHeader.jsp"%>
<script type="text/javascript">
	//init validator
	var poChecked = false;
	jQuery(document).ready(function() {
		jQuery("#m3342CreateVWRMAForm").validationEngine();
		$("#m3342CreateVWRMAForm").bind("jqv.form.result", function(event , errorFound){
			if(!errorFound  && poChecked)  
			{
				//change submission method if po file is not empty
				if($('#poFile').val()){
					$("#m3342CreateVWRMAForm").attr('enctype','multipart/form-data');
				}
				else{
					$("#m3342CreateVWRMAForm").attr('enctype','application/x-www-form-urlencoded');
					$('#poFile').remove();
				}
				disableAllButtons();
			}
		});
		
		//show save button if fee
		if("${m3342CreateVWRMAForm.totalFee}"!=""){
			$('#btnSaveQuote').show();
		}
		//init tottal fee and vat by vat number
		if($('#vatNumber').length>0)
			updateVATFee($('#vatNumber').val());
	});
	//check PO file
	function checkPOFile(form){
		poChecked = false;
		//make po file compulsory if it is GUK customer
		if('${gro_id}'=='com0002884' && $('#poFile:visible').length>0){
			if(!$('#poFile').val()){
				alert("Please input your PO file");
				return false;
			}
		}
		poChecked = true;
		return true;
	}
	function updateButtonStatus(isChecked)
	{
		$('#btnFinish').prop('disabled',!isChecked);
	}
	//when payment option is changed
	function changePayment(paymentOption)
	{
		if(paymentOption=='PO') {
			$('#trPO').show();
			$('#trPOFile').show();
		}
		else{
			$('#trPO').hide();
			$('#trPOFile').hide();
		}
	}	 
	//save RMA as a quote
	function saveQuote()
	{
		$('#method').val('saveQuote');
		$("#m3342CreateVWRMAForm").attr('enctype','application/x-www-form-urlencoded');
		$('#poFile').remove();		
		$('#m3342CreateVWRMAForm')[0].submit();
	}
	 
	function gotoPrevPage(){
		 
		$('#method').val('layoutShipment');
		$("#m3342CreateVWRMAForm").attr('enctype','application/x-www-form-urlencoded');
		$('#poFile').remove();		
		$('#m3342CreateVWRMAForm')[0].submit();
	}
	
	//refresh vat fee td
	function updateVATFee(vatNum){
		var ttlFee = '${m3342CreateVWRMAForm.totalFee}';
		var vatRate = '${m3342CreateVWRMAForm.groVatRate}';
		var curName = '${m3342CreateVWRMAForm.currencyName}';
		var vatInitRate ='${m3342CreateVWRMAForm.vatRate}';
		if(vatInitRate&&vatInitRate!='null')
			vatInitRate = Number(vatInitRate);
		else 
			vatInitRate=0;
		if(!ttlFee || !vatRate)
			return;
		ttlFee = Number(ttlFee) ;
		vatRate = Number(vatRate);
		var ttlBeforeTax =  ttlFee/(1+vatInitRate);
		ttlFee = ttlBeforeTax;
		if(vatNum.length>=2 && '${m3342CreateVWRMAForm.euVATStatus}'=='N' ){
			//vat deduction
			$('#euVATFee').text(curName+" 0");
			$('#lblTotalFee').text(curName+" "+ttlFee.toFixed(2));
		}
		else{
			//add vat 
			var vatFee = (ttlFee * vatRate);
			$('#euVATFee').text(curName+" "+vatFee.toFixed(2));
			ttlFee += vatFee;
			$('#lblTotalFee').text(curName+" "+ttlFee.toFixed(2));
		}
	}
</script>
	<!-- Preloader -->
	<div class="preloader">
		<div class="cssload-speeding-wheel"></div>
	</div>
	<div id="wrapper">

		<%@ include file="/GUSAWeb/web/header/WebTop.jsp"%>
		<%@ include file="/GUSAWeb/web/header/WebLeftNav.jsp"%>
		<!-- page content -->
		<div id="page-wrapper">
			<div class="container-fluid">
				<div class="row bg-title">
					<div class="col-lg-3 col-md-4 col-sm-4 col-xs-12">
						<h4 class="page-title">
									<mtag:message key="WEB.M1801SEARCHSN.CREATE_MRA" />
						</h4>
					</div>
					<div class="col-lg-9 col-sm-8 col-md-8 col-xs-12">
						<ol class="breadcrumb">
							<li><a href="../index.html"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.HOME"/><!--Home--></a></li>
							<li class="active">
									<mtag:message key="WEB.M1801SEARCHSN.CREATE_MRA" />
							</li>
						</ol>
					</div>
					<!-- /.col-lg-12 -->
				</div>
				<!-- .row -->
				<div class="row">
					<div class="col-sm-12">
						<div class="white-box">
							<div id="exampleValidator" class="wizard">
								<%@ include file="/GUSAWeb/web/pages/M3340CreateRMAInc.jsp"%>

								<html:form action="/m3342CreateVWRMAAction.do" styleId="m3342CreateVWRMAForm"   styleClass="form-horizontal" method="post"  onsubmit="return checkPOFile(this)">
									<div class="wizard-content">
									<div class="wizard-pane active" role="tabpanel">
                                
                                <div class="form-group">
								<div class="col-md-12">
			<c:if test="${not empty m3342CreateVWRMAForm.message}">					
			<h3 class="box-title m-b-0">${m3342CreateVWRMAForm.message}</h3>
			</c:if>								
            <h3 class="box-title m-b-0"><mtag:message key="WEB.M3340CREATERMACONFIRMATION.HOME"/><!--Please confirm your service request--></h3>
                <h3 class="box-title text-danger"><mtag:message key="WEB.M3340CREATERMACONFIRMATION.STEP1"/><!--Step 1: Product Information--></h3>
                <div class="col-lg-12">
            <div class="table-responsive">
              <table class="table">
                <tbody>
                  <tr>
                    <td class="col-lg-4"><mtag:message key="WEB.M1801SEARCHSN.SERIAL_NUMBER"/><!--Serial Number--></td>
                    <td>${m3342CreateVWRMAForm.sn}</td>
                  </tr>
                  <tr>
                    <td><mtag:message key="WEB.M3210CREATEPARTSCART.MODEL"/><!--Model--></td>
                    <td>${m3342CreateVWRMAForm.model}</td>
                  </tr>
						<tr>
							<td><mtag:message key="WEB.M3340CREATEPACRMASUCCESS.MANUFACTURES_PART_NUMBER"/><!--Manufactures' Part Number--></td>
							<td>${m3342CreateVWRMAForm.pn}</td>
						</tr>
		                  <tr>
		                    <td><mtag:message key="WEB.M3340CREATEPACRMASUCCESS.WARRANTY_STATUS"/><!--Warranty Status--></td>
		                    <td>${m3342CreateVWRMAForm.warranty}</td>
		                  </tr>						
					 
                  

                </tbody>
              </table>
            </div>
        </div>
          <div class="col-md-12">
                <h3 class="box-title text-danger"><mtag:message key="WEB.M3230REGISTERPRODUCT.STEP_2"/><!--Step 2:-->
							<mtag:message key="WEB.SERVICE_REQUEST" />
                 	<mtag:message key="WEB.M3340CREATERRMASHIPMENT.REPORT"/> <!-- Report --></h3>
                <div class="col-lg-12">
            <div class="table-responsive">
              <table class="table">
                <tbody>
                  <tr>
                    <td class="col-lg-4"><mtag:message key="WEB.M3340CREATEPACRMASUCCESS.PROBLEM_DESCRIPTION"/><!--Problem description--></td>
                    <td>${m3342CreateVWRMAForm.problemDescription}</td>
                  </tr>
					<tr>
						<td><mtag:message key="WEB.M3340CREATERMACONFIRMATION.ACCESSORIES"/><!--Accessories--></td>
						<td><c:if test="${not empty m3342CreateVWRMAForm.accList}">
								<c:forEach items="${m3342CreateVWRMAForm.accList}" var="item" varStatus="itemIndex">
									<label class="checkbox-inline"> <html:multibox property="accItem" disabled="true"
											value="${item.value}" />${item.label}
									</label>
								</c:forEach>
							</c:if>
						</td>
					</tr>
					 
                  <tr>
                    <td><mtag:message key="WEB.M3340CREATERMACONFIRMATION.NOTES_ENTERED"/><!--Notes Entered--></td>
                    <td>${m3342CreateVWRMAForm.problemNotes}</td>
                  </tr>
                  <tr>
                    <td><mtag:message key="WEB.M3340CREATEPACRMASUCCESS.WINDOWS_USERNAME"/><!--Windows Username--></td>
                    <td>${m3342CreateVWRMAForm.windowsUsername}</td>
                  </tr>
                  <tr>
                    <td><mtag:message key="WEB.M3340CREATEPACRMASUCCESS.WINDOWS_PASSWORD"/><!--Windows Password--></td>
                    <td>${m3342CreateVWRMAForm.windowsPassword}</td>
                  </tr>
                </tbody>
              </table>
            </div>
        </div>
        </div>        
        </div>
		<div class="col-md-12">
            <h3 class="box-title text-danger"><mtag:message key="WEB.M3340CREATERRMASHIPMENT.SHIPPING_ADDRESS"/><!-- Step 3: Shipping Address Information --></h3>
            <div class="col-lg-12">
            <div class="table-responsive">
              <table class="table">
                <tbody>
                  <tr>
                    <td class="col-lg-4"><mtag:message key="WEB.M3210CREATEPARTSORDERCONFIRMATION.CONTACT_NAME"/><!--Contact Name--></td>
                    <td>${m3342CreateVWRMAForm.contactName}</td>
                  </tr>
                  <tr>
                    <td><mtag:message key="WEB.M3210CREATEPARTSORDERCONFIRMATION.CONTACT_PHONE"/><!--Contact Phone--></td>
                    <td>${m3342CreateVWRMAForm.phone}</td>
                  </tr>
                  <tr>
                    <td><mtag:message key="WEB.M3210CREATEPARTSORDERCONFIRMATION.CONTACT_EMAIL"/><!--Contact Email--></td>
                    <td>${m3342CreateVWRMAForm.email}</td>
                  </tr>
                  <tr>
                    <td><mtag:message key="WEB.M1190GUSAUSERADDRESS.COMPANY_NAME"/><!--Company Name--></td>
                    <td>${m3342CreateVWRMAForm.companyName}</td>
                  </tr>
				<tr>
					<td><mtag:message key="WEB.M1190GUSAUSERADDRESS.COUNTRY"/><!--Country--> </td>
					<td>${m3342CreateVWRMAForm.country}</td>
				</tr>
				<tr>
					<td> <mtag:message key="WEB.M1190GUSAUSERADDRESS.ADDRESS_1"/><!--Address1--></td>
					<td>${m3342CreateVWRMAForm.address1}</td>
				</tr>
				<tr>
					<td> <mtag:message key="WEB.M1110ADDMODIFYBRANCH.ADDRESS_2"/><!--Address2--></td>
					<td>${m3342CreateVWRMAForm.address2}</td>
				</tr>
				<tr>
					<td><mtag:message key="WEB.M1190GUSAUSERADDRESS.CITY"/><!--City--> </td>
					<td>${m3342CreateVWRMAForm.city}</td>
				</tr>
				<tr>
					<td><mtag:message key="WEB.M1110ADDMODIFYBRANCH.STATE/PROVINCE"/><!-- State/Province --></td>
					<td> ${m3342CreateVWRMAForm.stateName}</td>
				</tr>
				<tr>
					<td> <mtag:message key="WEB.M3210CREATEPARTSORDERCONFIRMATION.POSTAL_CODE"/><!--Postal code--></td>
					<td>${m3342CreateVWRMAForm.postalcode}</td>
				</tr>                  
                
                </tbody>
              </table>
            </div>
        </div>
        </div>

          <div class="col-md-12">
                <h3 class="box-title text-danger"><mtag:message key="WEB.M3340CREATERRMASHIPMENT.SHIPPMENT_FEE"/><!-- Step 4: Shipment Info &amp; Fee --></h3>
                <div class="col-lg-12">
            <div class="table-responsive">
              <table class="table">
                <tbody>
                  <tr>
                    <td class="col-lg-4"><!-- Shipment Service --><mtag:message key="WEB.M3340CREATERRMASHIPMENT.SHIPPMENT_SERVICE"/></td>
                    <td>${m3342CreateVWRMAForm.shipServiceInfo} <!--mtag:message key="SELECT.RMA_DELIVERY_OPTIONS.${m3342CreateVWRMAForm.shipService}" / --></td>
                  </tr>
                  <c:if test="${m3342CreateVWRMAForm.shipService=='PAC' || m3342CreateVWRMAForm.shipService=='CAR'}">
                  <tr>
						<td colspan="2"> <!-- Pickup Address: -->
							<mtag:message key="WEB.M3340CREATERRMASHIPMENT.PICKUP_ADDRESS"/>
							 ${m3342CreateVWRMAForm.pickupCompanyName} <br>
							 ${m3342CreateVWRMAForm.pickupAddress1} <br>
							 <c:if test="${not empty m3342CreateVWRMAForm.pickupAddress2}">${m3342CreateVWRMAForm.pickupAddress2}<br></c:if>
							 ${m3342CreateVWRMAForm.pickupCity}  ${m3342CreateVWRMAForm.pickupState}, ${m3342CreateVWRMAForm.pickupPostalcode}<br>
							 ${m3342CreateVWRMAForm.pickupCountry}<br>
							 <br>
							<mtag:message key="WEB.M3340CREATERRMASHIPMENT.PICKUP_CONTACT"/><!-- Pickup Contact: --> ${m3342CreateVWRMAForm.pickupContactName}/${m3342CreateVWRMAForm.pickupPhone}
						</td>
					</tr>
                  </c:if>
                  <c:if test="${not empty m3342CreateVWRMAForm.quoteInfo}">
					<tr>
						<td> 
								<mtag:message key="WEB.SERVICE_REQUEST" />
								<mtag:message key="WEB.M3340CREATERRMASHIPMENT.QUOTE_FEE" />
								
						  <!-- Quote Fee --></td>
						<td> ${m3342CreateVWRMAForm.quoteInfo}</td>
					</tr>
				  </c:if>
                  <c:if test="${not empty m3342CreateVWRMAForm.totalFee}">
					
					<c:if test="${m3342CreateVWRMAForm.euVATStatus=='Y' or (m3342CreateVWRMAForm.euVATStatus=='N' and not empty m3342CreateVWRMAForm.groVatRate)}">
						<!--  uk customer (ship to or bill to country it UK) -->
						<!--  EU (not UK) customer  -->
						<tr>
							<td colspan="2"><mtag:message key="WEB.VATNo.M3340CREATE_RMA.PLEASE_VAT" /> <!-- Please provide VAT Number -->
								<c:if test="${m3342CreateVWRMAForm.euVATStatus=='N'}"> for the deduction of VAT fee</c:if></td>
						</tr>
						<tr>
							<td style="border-top-color: #ffffff;"><mtag:message key="WEB.VATNo" />: </td>
							<td style="border-top-color: #ffffff;"><html:text styleId="vatNumber" property="vatNumber" styleClass="validate[required, minSize[2]]"
							  maxlength="20" onchange="updateVATFee(this.value)"/></td>
						</tr>
						<c:if test="${country_group=='EEA'}">
							<tr>
								<td colspan="2" style="border-top-color: #ffffff;">
									<p><mtag:message key="WEB.VAT_CLAUSE"/></p>
								</td>
							</tr>
						</c:if>
						<tr>
							<td> <mtag:message key="WEB.VAT" /> </td>
							<td id="euVATFee"> ${m3342CreateVWRMAForm.vatFee}</td>
						</tr>
					</c:if>
					<tr>
						<td><label class="lead"><mtag:message key="WEB.M3340CREATERRMASHIPMENT.TOTAL_FEE"/><!-- Total Fee: --></label></td>
						<td><label class="lead" id="lblTotalFee">${m3342CreateVWRMAForm.currencyName} ${m3342CreateVWRMAForm.totalFee}</label></td>
					</tr>
					<c:if test="${m3342CreateVWRMAForm.poCustomerFlag=='1'}">
						<tr>
							<td><label class="lead"><mtag:message key="WEB.M3340CREATERMACONFIRMATION.PAYMENT_METHOD"/><!--Payment Method:-->:</label></td>
							<td>
								<!--input type="radio" class="validate[required] radio-inline" name="paymentMethod"
									id="paymentMethod0" value="CREDIT_CARD" checked="checked" onclick="changePayment(this.value)"/> 
									<label> <mtag:message key="WEB.M3340CREATERMACONFIRMATION.CREDITCARD"/></label--> &nbsp; <!--Credit Card-->
								<input type="radio" class="validate[required] radio-inline" name="paymentMethod" 
									id="paymentMethod1" value="PO" onclick="changePayment(this.value)"/> <label><mtag:message key="WEB.M3340CREATERMACONFIRMATION.PO"/><!--PO--></label>
								<!--c:if test="${country_group=='EEA'}">
									<input type="radio" class="validate[required] radio-inline" name="paymentMethod"
										   value="BANK_TRANSFER" onclick="changePayment(this.value)"/>
										<label><mtag:message key="WEB.M3340CREATERMACONFIRMATION.BANK_TRANSFER"/>-Bank Transfer-</label>
                                /c:if-->
							</td>
						</tr>
						<tr id="trPO"  style="display:none;">
							<td><label class="requiredLabel"><mtag:message key="WEB.M3340CREATERMACONFIRMATION.PO_NUMBER:"/></label></td>
							<td> <html:text styleId="po" styleClass="validate[required]" property="po"/></td>
						</tr>
						<tr id="trPOFile"  style="display:none;">
							<td><label ><mtag:message key="WEB.UPLOAD"/> <mtag:message key="WEB.M3340CREATERMACONFIRMATION.PO"/></label></td>
							<td> <input type="file" id="poFile"   name="poFile"/></td>
						</tr>
						
					</c:if>
                    <c:if test="${m3342CreateVWRMAForm.poCustomerFlag!='1'}">
                      <tr>
                          <td><label class="lead"><mtag:message key="WEB.M3340CREATERMACONFIRMATION.PAYMENT_METHOD"/><!--Payment Method:-->:</label></td>
                          <td>
                              <!-- input type="radio" class="validate[required] radio-inline" name="paymentMethod"
                                     value="CREDIT_CARD" checked="checked" onclick="changePayment(this.value)"/>
                              <label> <mtag:message key="WEB.M3340CREATERMACONFIRMATION.CREDITCARD"/></label --> &nbsp;<!--Credit Card-->
                              <input type="radio" class="validate[required] radio-inline" name="paymentMethod"
                                     value="BANK_TRANSFER" onclick="changePayment(this.value)"/>
                              <label><mtag:message key="WEB.M3340CREATERMACONFIRMATION.BANK_TRANSFER"/><!--Bank Transfer--></label>
                          </td>
                      </tr>
                    </c:if>
				</c:if>
                </tbody>
              </table>
            </div>
        </div>
        </div>
          <div class="col-md-12">
              <div class="col-lg-12">
				<div class="wizard-buttons">
					<a class="wizard-back" href="javascript:return;"   role="button" onclick="gotoPrevPage()"><mtag:message key="WEB.M3340CREATERMAPROBLEM.BACK"/><!--Back--></a> &nbsp;
					<button type="button" class="btn btn-danger" name="btnSaveQuote" 
						id="btnSaveQuote" style="display:none;" onclick="saveQuote()" ><mtag:message key="WEB.M3340CREATERRMASHIPMENT.SAVE_QUOTE"/><!-- Save Quote --></button>
					 &nbsp;
					<button type="submit" name="btnFinish" id="btnFinish" 
						class="btn btn-danger " >
						<c:if test="${empty m3342CreateVWRMAForm.totalFee}">
							<mtag:message key="WEB.SAVE_AND_FINISH"/>
						</c:if>
						<c:if test="${not empty m3342CreateVWRMAForm.totalFee}">
							<mtag:message key="WEB.PAY_FEE_FINISH"/>
						</c:if>
					</button>
				</div>
                
        	</div>
                 
        </div>
            </div>
          </div>
                           
									
									</div>
									<html:hidden property="method" styleId="method" value="finishRMA" />
									<html:hidden property="formEncode" styleId="formEncode" />
								</html:form>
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
		$('#liCreateRMA').addClass('active');
		$('#liEnterSNTab').addClass('done');
		$('#liProblemTab').addClass('done');
		$('#liAddressTab').addClass('done');
		$('#liShipTab').addClass('done');
		$('#liConfirmTab').addClass('current');
	</script>
</body>
</html>