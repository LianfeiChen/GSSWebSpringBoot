
<%@ include file="/Header/TagHeader.jsp"%>
<html>
<%@ include file="/GUSAWeb/web/header/WebHead.jsp"%>


<body class="fix-sidebar">
<%@ include file="/Header/JQueryValidationHeader.jsp"%>
<%@ include file="/Header/GoogleGeoHeader.jsp"%>	

<script type="text/javascript">
//init validator
jQuery(document).ready(function() {
	jQuery("#m3344CreateAESRMAForm").validationEngine();
	//init input and select oldValue
	$("input[type='text'], select").each(function() {
		this.oldValue = this.value;//init old value 
	});
	checkUKIMS();
	//add trigger when validation succeed: disable all buttons
	$("#m3344CreateAESRMAForm").bind("jqv.form.result", function(event , errorFound){
		if(!errorFound  )  
		{
			disableAllButtons();
			
			//check if address changed
			var bChanged=false;
			$("input[type='text'], select").each(function() {
				if(this.oldValue != this.value)
					bChanged=true;
			});
			if(bChanged)
				$('#shipAddressId').val('');//clear ship address id
		}
	});
	
});


//ajax call back of  validate address
function validateAddressCallback(isValid, newAddress){
	if(!isValid){
		alert("Address is invalid, please check it!");
		return;
	}
	else{
		//check if form validates
		$('#m3344CreateAESRMAForm').submit();	
	}
}
//call ajax to validate address
function validateAddress(){
	if(!$('#m3344CreateAESRMAForm').validationEngine('validate'))
		return false;
// 	var currentAddress = $("#address1").val() +" "+$("#address2").val() +", "+
// 	$("#city").val() +", "+
// 	$("#state").val() +", "+
// 	$("#postalcode").val() +", "+
// 	$("#country").val();
// 	validAddressByGeo(currentAddress, validateAddressCallback);

	var widget=new GeoAddressWidget('companyName','address1','address2','city','state','postalcode','country');
	widget.validatePostalCode(validateAddressCallback);		
	$('#m3344CreateAESRMAForm').submit();	
	/*
	bRet = true;
	disableAllButtons();
	var param = {
			method : "validatePostalCode",
			city: $('#city').val(),
			country: $('#country').val(),
			postalcode: $('#postalcode').val(),
			state: $('#state').val()
		};		
	//callJQueryAjax("m3344CreateAESRMAAction.do", param, callBackAddress, "Fail to Validate Address Detail!" );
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
        	if(!data.success)
        		$('#divMessage').html(data.message);
        	bRet = data.success;
        },
	    async:false
	  });
	if(!bRet)
		enableAllButtons();
	return bRet;
	*/
}

//refresh statelist by country
function updateStateList(country)
{
	var param = {
			method : "getStateList",
			country: country
		};		
	//callJQueryAjax("m3344CreateAESRMAAction.do", param, callBackAddress, "Fail to Validate Address Detail!" );
	jQuery.ajax({
	    url: "m3340CreateRMAAction.do",
	    type: "post",
        dataType: "json",
        data: param,
        timeout:  20000,
        error: function(data) {
        	alert("Fail to get state/province list!");
        	bRet = false;
        }, 
        success: function(data, status) {
        	if(data.success){
        		//clear statelist
        		var stateCtrl=$('#state').empty();
        		//add items
        		var stateList=data.stateList;
        		for(var iPtr=0;iPtr<stateList.length;iPtr++){
        			stateCtrl.append("<option value='" + stateList[iPtr].value+ "'>" + stateList[iPtr].label + "</option>");
        		}
        	}
        },
	    async:false
	  });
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
	function gotoNextPage(){
		 
		$('#method').val('layoutConfirmation');
		validateAddress();
// 		$('#m3344CreateAESRMAForm').submit();
	}
	function gotoPrevPage(){
		 
		$('#method').val('layoutProduct');
		$('#m3344CreateAESRMAForm')[0].submit();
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
						<h4 class="page-title"><!--Create Getac Video RMA --><mtag:message key="WEB.M3344CREATEAESRMAADDRESS.CREATE" />
						</h4>
					</div>
					<div class="col-lg-9 col-sm-8 col-md-8 col-xs-12">
						<ol class="breadcrumb">
							<li><a href="../index.html"><!--Home --><mtag:message key="WEB.M1110ADDMODIFYBRANCH.HOME" /></a></li>
							<li class="active"><!--Create Getac Video RMA --><mtag:message key="WEB.M3344CREATEAESRMAADDRESS.CREATE" /></li>
						</ol>
					</div>
					<!-- /.col-lg-12 -->
				</div>
				<!-- .row -->
				<div class="row">
					<div class="col-sm-12">
						<div class="white-box">
							<div id="exampleValidator" class="wizard">

								<html:form action="/m3346CreateVideoSwapRMAAction.do" styleId="m3344CreateAESRMAForm"  styleClass="form-horizontal" method="post"  >								
									<div class="wizard-content">
                            <div class="wizard-pane active" role="tabpanel">
                                <div class="form-group">
								<div class="col-md-8">
					            <h3 class="box-title m-b-0"><!-- Shipping Address--><mtag:message key="WEB.M3210CREATEPARTSORDERADDRESS.SHIPPING_ADDRESS" /></h3>
					            <p class="text-muted m-b-30 font-13">  <!--Please fill out all of the Shipping information. --><mtag:message key="WEB.M3210CREATEPARTSORDERADDRESS.SHIPPING_INFORMATION" /><code>* must required</code></p>
					            <div id="divMessage" class="text-danger"></div>
					            <div class="row">
					              <div class="col-sm-12 col-xs-12">
					                  <div class="form-group">
					                    <label><!--*Contact Name --><mtag:message key="WEB.M3210CREATEPARTSORDERADDRESS.CONTACT_NAME" /></label>
					                    <html:text property="contactName" styleId="contactName" maxlength="30"  styleClass="validate[required] form-control"/>
					                  </div>
					                  <div class="form-group">
					                    <label><!--*Company Name --><mtag:message key="WEB.M1110ADDMODIFYBRANCH.COMPANY_NAME" /></label>
					                    <html:text property="companyName" styleId="companyName" maxlength="100"  styleClass="validate[required] form-control" /> 
					                  </div>
					                  <div class="form-group">
					                    <label><!--*Country --><mtag:message key="WEB.M1110ADDMODIFYBRANCH.COUNTRY" /></label>
					                    <html:select property="country"  styleClass="validate[required] form-control" styleId="country" onchange="updateStateList(this.value);">
												<html:optionsCollection property="countryList" />
										</html:select> 
					                  </div>	
					                  <div class="form-group">
					                    <label><!--*Shipping Address Line 1 --><mtag:message key="WEB.M3210CREATEPARTSORDERADDRESS.SHIPPING_ADDRESS_LINE_1" /></label>
					                    <html:text property="address1" styleId="address1" maxlength="50"  styleClass="validate[required] form-control" /> 
					                  </div>
					                  <div class="form-group">
					                    <label><!-- Shipping Address Line 2--><mtag:message key="WEB.M3210CREATEPARTSORDERADDRESS.SHIPPING_ADDRESS_LINE_2" /></label>
					                    <html:text property="address2" styleId="address2" maxlength="50"  styleClass="form-control"  /> 
					                  </div>
					                  <div class="form-group">
					                    <label><!--*City --><mtag:message key="WEB.M1110ADDMODIFYBRANCH.CITY" /></label>
					                    <html:text property="city" styleId="city" maxlength="30"  styleClass="validate[required] form-control" />
					                  </div>
					                  
					                  
					                  <div class="form-group">
					                    <label><!-- *State/ Province--><mtag:message key="WEB.StateProvince" /></label>
					                    <html:text property="state" maxlength="20"   styleId="state" styleClass="form-control" />
					             
					                  </div>
					                  <div class="form-group">
					                    <label><!--*Zip/ Postal Code --><mtag:message key="WEB.M1110ADDMODIFYBRANCH.ZIP/POSTAL_CODE" /></label>
					                    <html:text property="postalcode" styleId="postalcode" maxlength="10" onchange="checkUKIMS()"  styleClass="validate[required] form-control" />
					                  </div>
 									  <div class="form-group">
					                    <label><!-- *Contact Phone --><mtag:message key="WEB.M3210CREATEPARTSORDERADDRESS.CONTACT_PHONE" /></label>
					                    <html:text property="phone" styleId="phone" maxlength="14"  styleClass="validate[required] form-control"/>
					                  </div>
               					      <div class="form-group">
					                    <label><!-- *Contact Email--><mtag:message key="WEB.M3210CREATEPARTSORDERADDRESS.CONTACT_EMAIL" /></label>
					                    <html:text property="email" styleId="email" maxlength="100"  styleClass="validate[required] form-control"/>
					                  </div>
									  <div class="form-group" id="divUKIMS" style="display:none">
										  <div class="errorMessage">
											  Getac has identified your device is linked to return address in Northern Ireland.
											  As such Getac wishes to update you to check and ensure you are compliant to the UK government Windsor Framework being applied from the 30th September 2024.
											  Please provide you UKIMS approval number (if applicable)
										  </div>
										  <br/>
										  <label>UKIMS Number</label>
										  <html:text property="ukIMS" styleId="ukIMS" maxlength="100"  styleClass="validate[maxByteSize[100]] form-control"/>
									  </div>
										<div class="wizard-buttons">
											<a class="wizard-back" href="javascript:return;" role="button" onclick="gotoPrevPage()"><!--Back --><mtag:message key="WEB.M3340CREATERMAPROBLEM.BACK" /></a> &nbsp;
											<a role="button" class="wizard-next" onclick="gotoNextPage()"><!-- Next --><mtag:message key="WEB.M3210CREATEPARTSORDERADDRESS.NEXT" /></a>
										</div>
									</div>
					            </div>
					          	</div>
                                </div>
                            </div>



									</div>
			<html:hidden property="method" styleId="method" />
			<html:hidden property="shipAddressId" styleId="shipAddressId" />
			
			<html:hidden property="formEncode" styleId="formEncode" />
								</html:form>
							</div>

						</div>
					</div>
				</div>
				<!-- /.row -->

			</div>
			<!-- /.container-fluid -->
			<footer class="footer text-center"> <!--Copyright &copy; Getac Inc. All rights reserved. --><mtag:message key="WEB.CONTACT-APAC.COPRIGHT_RESERVED" /></footer>
		</div>
	</div>
	<script type="text/javascript">
	$('#liVeretos').addClass('active');
	</script>
</body>
</html>