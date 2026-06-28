<%@ include file="/Header/TagHeader.jsp"%>
<html>
 
<%@ include file="/GUSAWeb/web/header/WebHead.jsp"%>
<body class="fix-sidebar">
<%@ include file="/Header/JQueryValidationHeader.jsp"%>

<script type="text/javascript">
    //init validator
    jQuery(document).ready(function() {
        jQuery("#m3347CreateROWRMAForm").validationEngine();
        //init input and select oldValue
        $("input[type='text'], select").each(function() {
            this.oldValue = this.value;//init old value
        });

        //add trigger when validation succeed: disable all buttons
        $("#m3347CreateROWRMAForm").bind("jqv.form.result", function(event , errorFound){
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

	function gotoNextPage(){
		 
		$('#method').val('layoutShipment');
		$('#m3347CreateROWRMAForm').submit();
	}
	function gotoPrevPage(){
		 
		$('#method').val('layoutProblem');
		$('#m3347CreateROWRMAForm')[0].submit();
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
							<li><a href="../index.html"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.HOME"/><!-- Home--></a></li>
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

								<html:form action="/m3347CreateROWRMAAction.do" styleId="m3347CreateROWRMAForm" styleClass="form-horizontal" method="post"  >
									<div class="wizard-content">
                            <div class="wizard-pane active" role="tabpanel">
                                <div class="form-group">
								<div class="col-md-8">
					            <h3 class="box-title m-b-0"><mtag:message key="WEB.M3342_CREATE_VW_RMA_ADDRESS.RETURN_ADDRESS"/><!--Shipping Address--></h3>
					            <p class="text-muted m-b-30 font-13"> <mtag:message key="WEB.M3340CREATERMAADDRESS.SHIPPINGADDRESS"/><!--Please fill out all of the Shipping information.* must required--></p>
					            <div id="divMessage" class="text-danger"></div>
					            <div class="row">
					              <div class="col-sm-12 col-xs-12">
					                  <div class="form-group">
					                    <label><mtag:message key="WEB.M3210CREATEPARTSORDERADDRESS.CONTACT_NAME"/><!--*Contact Name--></label>
					                    <html:text property="contactName" styleId="contactName" maxlength="30"  styleClass="validate[required] form-control"/>
					                  </div>
					                  <div class="form-group">
					                    <label><mtag:message key="WEB.M1110ADDMODIFYBRANCH.COMPANY_NAME"/><!--*Company Name--></label>
					                    <html:text property="companyName" styleId="companyName" maxlength="100"  styleClass="validate[required] form-control" /> 
					                  </div>
					                  <div class="form-group">
					                    <label><mtag:message key="WEB.M1110ADDMODIFYBRANCH.COUNTRY"/><!--*Country--></label>
					                    <html:select property="country"  styleClass="validate[required] form-control" styleId="country" >
												<html:optionsCollection property="countryList" />
										</html:select> 
					                  </div>	
					                  <div class="form-group">
					                    <label><mtag:message key="WEB.M3210CREATEPARTSORDERADDRESS.SHIPPING_ADDRESS_LINE_1"/><!--*Shipping Address Line 1--></label>
					                    <html:text property="address1" styleId="address1" maxlength="50"  styleClass="validate[required] form-control" /> 
					                  </div>
					                  <div class="form-group">
					                    <label><mtag:message key="WEB.M3210CREATEPARTSORDERADDRESS.SHIPPING_ADDRESS_LINE_2"/><!--Shipping Address Line 2--></label>
					                    <html:text property="address2" styleId="address2" maxlength="50"  styleClass="form-control"  /> 
					                  </div>
					                  <div class="form-group">
					                    <label><mtag:message key="WEB.M1110ADDMODIFYBRANCH.CITY"/><!--*City--></label>
					                    <html:text property="city" styleId="city" maxlength="30"  styleClass="validate[required] form-control" />
					                  </div>
					                  
					                  
					                  <div class="form-group">
					                    <label id="lblState"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.STATE/PROVINCE"/><!-- State / Province --></label>
					                    <div id="divState">
					                        <html:text property="state" styleId="state" maxlength="20" styleClass="form-control" />
										</div>
					                  </div>
					                  <div class="form-group">
					                    <label><mtag:message key="WEB.M1110ADDMODIFYBRANCH.ZIP/POSTAL_CODE"/><!--*Zip/ Postal Code--></label>
					                    <html:text property="postalcode" styleId="postalcode" maxlength="10"  styleClass="validate[required] form-control" />
					                  </div>
 									  <div class="form-group">
					                    <label><mtag:message key="WEB.M3210CREATEPARTSORDERADDRESS.CONTACT_PHONE"/><!--*Contact Phone--></label>
					                    <html:text property="phone" styleId="phone" maxlength="14"  styleClass="validate[required] form-control"/>
					                  </div>
               					      <div class="form-group">
					                    <label><mtag:message key="WEB.M3210CREATEPARTSORDERADDRESS.CONTACT_EMAIL"/><!--*Contact Email--></label>
					                    <html:text property="email" styleId="email" maxlength="100"  styleClass="validate[required,custom[email]] form-control"/>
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
		$('#liCreateRMA').addClass('active');
		$('#liEnterSNTab').addClass('done');
		$('#liProblemTab').addClass('done');
		$('#liAddressTab').addClass('current');
	</script>
</body>
</html>