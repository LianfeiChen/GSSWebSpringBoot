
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
<%@ include file="/Header/CalendarHeader.jsp"%>
<script type="text/javascript">
	//init validator
	jQuery(document).ready(function() {
		jQuery("#m3340CreateRMAForm").validationEngine();
		 
	});
	

	function gotoNextPage(){
		 
		$('#method').val('layoutConfirmation');
		$('#m3340CreateRMAForm').submit();
	}
	function gotoPrevPage(){
		$('#method').val('layoutAddress');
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

		<link rel="stylesheet" href="${ctx}/GUSAWeb/web/css/main.css">
		<!-- page content -->
		<div id="page-wrapper">
			<div class="container-fluid">
				<div class="row bg-title">
					<div class="col-lg-6 col-md-4 col-sm-4 col-xs-12">
						<h4 class="page-title">
							<mtag:message key="WEB.CREATE_AES_RMA" />
						<%-- ${m3340CreateRMAForm.funcId!='M3341'?'RMA':'Upgrade'} --%></h4>
					</div>
					<div class="col-lg-6 col-sm-8 col-md-8 col-xs-12">
						<ol class="breadcrumb">
							<li><a href="../index.html"><!-- Home  --> <mtag:message key="WEB.M1110ADDMODIFYBRANCH.HOME" /></a></li>
							<li class="active">
								<mtag:message key="WEB.CREATE_AES_RMA" />
							<%--  ${m3340CreateRMAForm.funcId!='M3341'?'RMA':'Upgrade'} --%></li>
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

								<form:form action="${ctx}/m3350CreateAESRMAAction" id="m3340CreateRMAForm" cssClass="form-horizontal" method="post" modelAttribute="m3340CreateRMAForm">
									<div class="wizard-content">
										<div class="row wizard-pane active" role="tabpanel">
											
											
											<div class="col-md-6 col-sm-12">

												<span class="warning">* </span>
												<mtag:message key="WEB.SwapDeliveryTimeSlot" />
														<form:input path="appointedLeg1DeliveryDate" cssClass="validate[required] "
															style="width: 100px!important;" id="appointedLeg1DeliveryDate" size="10" maxlength="10"
															readonly="true" />
												<a href="#" onclick="showCalendar('appointedLeg1DeliveryDate', '%d-%m-%Y', null, true);  return false;"><img
													width="19" height="19" border="0" src="${ctx}/images/date.gif"></a>
														<form:select path="appointedLeg1DeliveryTime" id="appointedLeg1DeliveryTime">
															<form:options items="${m3340CreateRMAForm.appointedDeliveryTimeList}" itemValue="value" itemLabel="label" />
														</form:select>
											</div>

											<div class="col-md-12 col-sm-12 wizard-buttons">
												<a class="wizard-back" href="javascript:return;" role="button" onclick="gotoPrevPage()"><!--  Back --> <mtag:message key="WEB.M3340CREATERMAPROBLEM.BACK" /></a> &nbsp; 
												<a role="button" href="javascript:return;" class="wizard-next" onclick="gotoNextPage()"><!-- Next  --> <mtag:message key="WEB.M3210CREATEPARTSORDERADDRESS.NEXT" /></a>
											</div>
										</div>
									</div>
									<input type="hidden" name="selfPackaging" id="selfPackaging1" value="N" />
									<form:hidden path="funcId" id="funcId" />
									<form:hidden path="method" id="method" />
									<form:hidden path="formEncode" id="formEncode" />
								</form:form>
							</div>

						</div>
					</div>
				</div>
				<!-- /.row -->

			</div>
			<!-- /.container-fluid -->
			<footer class="footer text-center"> <!-- Copyright &copy; Getac Inc. All rights reserved.  --> <mtag:message key="WEB.CONTACT-APAC.COPRIGHT_RESERVED" /></footer>
		</div>
	</div>
	<script type="text/javascript">
		$('#liCreateAESRMA').addClass('active');
		$('#liEnterSNTab').addClass('done');
		$('#liProblemTab').addClass('done');
		$('#liAddressTab').addClass('done');
		$('#liShipTab').addClass('current');


		var checkAddy = $('.check-address');
        checkAddy.hide();

        var newAddress = $('.new-address');
        newAddress.hide();

        $('input:radio[name="shipService"]').change(
            function () {
                if ($(this).is(':checked') && $(this).val() == 'PAC') {
                    checkAddy.show('slow');
                }
            });
        $('input:radio[name="shipService"]').change(
            function () {
                if (!($(this).is(':checked') && $(this).val() == 'PAC')) {
                    checkAddy.hide('slow');                    
                }
            });

        $("#address-incorrect").change(function () {
            $("#address-incorrect").toggleClass("ca-badge-incorrect");            
            newAddress.toggle('slow');
        });


	</script>
</body>
</html>