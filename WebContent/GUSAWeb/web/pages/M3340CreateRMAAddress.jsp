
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
<script  type="text/javascript" src="${ctx}/scripts/utils.js?ver=1.3.3"></script>
<script type="text/javascript">
    //init validator
    jQuery(document).ready(function() {
        jQuery("#m3340CreateRMAForm").validationEngine();
        //init input and select oldValue
        $("input[type='text'], select").each(function() {
            this.oldValue = this.value;//init old value
        });
		checkUKIMS();
        var country = $('#country').val();
        if(country!='USA'&&country!='CANADA')
            updateStateList(country);
        //add trigger when validation succeed: disable all buttons
        $("#m3340CreateRMAForm").bind("jqv.form.result", function(event , errorFound){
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

    function validateAddressCallback(isValid, newAddress){
        if(!isValid){
            alert("Address is invalid, please check it!");
            return;
        }
        else{
            //check if form validates
            $('#m3340CreateRMAForm').submit();
        }
    }
    //call ajax to validate address
    function validateAddress(){
        //check if form validates
        if(!$('#m3340CreateRMAForm').validationEngine('validate'))
            return false;
    // 	var currentAddress =buildAddressLine( $("#companyName").val() , $("#address1").val() ,$("#address2").val(),
    // 		$("#city").val() ,	$("#state").val() ,	$("#postalcode").val() ,	$("#country").val());
    // 	validAddressByGeo(currentAddress, validateAddressCallback);
        var widget=new GeoAddressWidget('companyName','address1','address2','city','state','postalcode','country');
        widget.validatePostalCode(validateAddressCallback);
        /*
        bRet = true;
        var param = {
                method : "validatePostalCode",
                city: $('#city').val(),
                country: $('#country').val(),
                postalcode: $('#postalcode').val(),
                state: $('#state').val()
            };
        //callJQueryAjax("m3340CreateRMAAction.do", param, callBackAddress, "Fail to Validate Address Detail!" );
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
                    $('#divMessage').html(data.message);
                    $("html, body").animate({ scrollTop: 0 }, "slow");
                }
                bRet = data.success;
            },
            async:false
          });

        return bRet;*/
    }

    //refresh statelist by country
    function updateStateList(country)
    {
        var param = {
                method : "getStateList",
                country: country
            };

        if(country!='USA'&&country!='CANADA'){
            //show it as a textbox
            if($('#state').prop('tagName')!='INPUT'){
                $('#state').remove();
                $('#divState').append('<input type="text" name="state" maxlength="20"   id="state" class="validate[maxByteSize[20]] form-control">');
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
		 
		$('#method').val('layoutShipment');
		//validateAddress();
		$('#m3340CreateRMAForm').submit();
	}
	function gotoPrevPage(){
		 
		$('#method').val('layoutProblem');
		$('#m3340CreateRMAForm')[0].submit();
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
						<h4 class="page-title"> 
							<c:if test="${m3340CreateRMAForm.funcId!='M3341'}">
									<mtag:message key="WEB.M1801SEARCHSN.CREATE_MRA" />
							</c:if>
							<c:if test="${m3340CreateRMAForm.funcId=='M3341'}">
								<mtag:message key="WEB.TOP.CREATE_UPGRADE" />
							</c:if>
						</h4>
					</div>
					<div class="col-lg-9 col-sm-8 col-md-8 col-xs-12">
						<ol class="breadcrumb">
							<li><a href="../index.html"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.HOME"/><!-- Home--></a></li>
							<li class="active">
								<c:if test="${m3340CreateRMAForm.funcId!='M3341'}">
										<mtag:message key="WEB.M1801SEARCHSN.CREATE_MRA" />
								</c:if>
								<c:if test="${m3340CreateRMAForm.funcId=='M3341'}">
									<mtag:message key="WEB.TOP.CREATE_UPGRADE" />
								</c:if>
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

								<html:form action="/m3340CreateRMAAction.do" styleId="m3340CreateRMAForm" styleClass="form-horizontal" method="post"  >								
									<div class="wizard-content">
                            <div class="wizard-pane active" role="tabpanel">
                                <div class="form-group">
								<div class="col-md-8">
					            <h3 class="box-title m-b-0"><mtag:message key="WEB.M3210CREATEPARTSORDERADDRESS.SHIPPING_ADDRESS"/><!--Shipping Address--></h3>
					            <p class="text-muted m-b-30 font-13"> <mtag:message key="WEB.M3340CREATERMAADDRESS.SHIPPINGADDRESS"/><!--Please fill out all of the Shipping information.* must required--></p>
					            <div id="divMessage" class="text-danger"></div>
					            <div class="row">
					              <div class="col-sm-12 col-xs-12">
					                  <div class="form-group">
					                    <label><mtag:message key="WEB.M3210CREATEPARTSORDERADDRESS.CONTACT_NAME"/><!--*Contact Name--></label>
					                    <html:text property="contactName" styleId="contactName" maxlength="50"  styleClass="validate[required, maxByteSize[50]] form-control"/>
					                  </div>
					                  <div class="form-group">
					                    <label><mtag:message key="WEB.M1110ADDMODIFYBRANCH.COMPANY_NAME"/><!--*Company Name--></label>
					                    <html:text property="companyName" styleId="companyName" maxlength="100"  styleClass="validate[required, maxByteSize[100]] form-control" />
					                  </div>
					                  <div class="form-group">
					                    <label><mtag:message key="WEB.M1110ADDMODIFYBRANCH.COUNTRY"/><!--*Country--></label>
					                    <html:select property="country"  styleClass="validate[required] form-control" styleId="country" onchange="updateStateList(this.value);">
												<html:optionsCollection property="countryList" />
										</html:select> 
					                  </div>	
					                  <div class="form-group">
					                    <label><mtag:message key="WEB.M3210CREATEPARTSORDERADDRESS.SHIPPING_ADDRESS_LINE_1"/><!--*Shipping Address Line 1--></label>
					                    <html:text property="address1" styleId="address1" maxlength="50"  styleClass="validate[required, maxByteSize[50]] form-control" />
					                  </div>
					                  <div class="form-group">
					                    <label><mtag:message key="WEB.M3210CREATEPARTSORDERADDRESS.SHIPPING_ADDRESS_LINE_2"/><!--Shipping Address Line 2--></label>
					                    <html:text property="address2" styleId="address2" maxlength="50"  styleClass="validate[maxByteSize[50]] form-control"  />
					                  </div>
					                  <div class="form-group">
					                    <label><mtag:message key="WEB.M1110ADDMODIFYBRANCH.CITY"/><!--*City--></label>
					                    <html:text property="city" styleId="city" maxlength="30"  styleClass="validate[required, maxByteSize[30]] form-control" />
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
					                    <html:text property="postalcode" styleId="postalcode" maxlength="10"  onchange="checkUKIMS()" styleClass="validate[required, maxByteSize[10]] form-control" />
					                  </div>
 									  <div class="form-group">
					                    <label><mtag:message key="WEB.M3210CREATEPARTSORDERADDRESS.CONTACT_PHONE"/><!--*Contact Phone--></label>
					                    <html:text property="phone" styleId="phone" maxlength="50"  styleClass="validate[required, maxByteSize[50]] form-control"/>
					                  </div>
               					      <div class="form-group">
					                    <label><mtag:message key="WEB.M3210CREATEPARTSORDERADDRESS.CONTACT_EMAIL"/><!--*Contact Email--></label>
					                    <html:text property="email" styleId="email" maxlength="200"  styleClass="validate[required, maxByteSize[200],custom[email]] form-control"/>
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
											<a class="wizard-back" href="javascript:return;" role="button" onclick="gotoPrevPage()"><mtag:message key="WEB.M3340CREATERMAPROBLEM.BACK"/><!--Back--></a> &nbsp;
											<a role="button" class="wizard-next" onclick="gotoNextPage()"><mtag:message key="WEB.M3210CREATEPARTSORDERADDRESS.NEXT"/><!--Next--></a>
										</div>
									</div>
					            </div>
					          	</div>
                                </div>
                            </div>



									</div>
									<html:hidden property="specialSerialNumber" styleId="specialSerialNumber" />
									<html:hidden property="funcId" styleId="funcId" />
									<html:hidden property="method" styleId="method" />
									<html:hidden property="formEncode" styleId="formEncode" />
									<html:hidden property="shipAddressId" styleId="shipAddressId" />
								</html:form>
							</div>

						</div>
					</div>
				</div>
				<!-- /.row -->

			</div>
			<!-- /.container-fluid -->
			<footer class="footer text-center"><mtag:message key="WEB.M3340CREATERMAADDRESS.COPYRIGHT"/> <!--Copyright--> &copy; <mtag:message key="WEB.M3340CREATERMACONFIRMATION.GETAC_INC"/><!--Getac Inc. All rights reserved.-->
 </footer>
		</div>
	</div>
	<script type="text/javascript">
		$('#liCreate${m3340CreateRMAForm.funcId!="M3341"?"RMA":"Upgrade"}').addClass('active');
		$('#liEnterSNTab').addClass('done');
		$('#liProblemTab').addClass('done');
		$('#liAddressTab').addClass('current');
	</script>
</body>
</html>