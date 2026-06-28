<%@ include file="/Header/TagHeader.jsp"%>
<html>
<head>
    <%@ include file="/GUSAWeb/web/header/MobileWebHead.jsp"%>

    <c:choose>
	<c:when test="${empty TAG_LANG}">
		<link rel="stylesheet" href="${ctx}/scripts/jQueryValidator/validationEngine.jquery.css" type="text/css"/>
		<script type="text/javascript">
		if("undefined"==typeof(jQuery))
			document.write('<script src="${ctx}/scripts/jquery.js"><\/script><script src="${ctx}/scripts/jquery-migrate.js"><\/script>');
		</script>
		<script type='text/javascript' src='${ctx}/scripts/jQueryValidator/languages/jquery.validationEngine-en.js'></script>
		<script type='text/javascript' src='${ctx}/scripts/jQueryValidator/jquery.validationEngine.js'></script>
	</c:when>
	<c:otherwise>
		<%@ include file="/Header/JQueryValidationHeader.jsp"%>
	</c:otherwise>
</c:choose>
<c:if test="${empty TAG_LANG}">
	<c:set property="TAG_LANG" value="en" var="TAG_LANG" />
</c:if>
<script type="text/javascript">

	jQuery(document).ready(function() {
		jQuery("#m6115ActivatePSSActionForm").validationEngine();
	});
	
	function gotoPrevPage(){
		$('#method').val('initializationPage');
		$('#m6115ActivatePSSActionForm')[0].submit();
	}
	
	function gotoNextPage(){
		$('#btnActivatePromotionCode').attr('disabled','disabled');
		if(jQuery("#m6115ActivatePSSActionForm").validationEngine("validate")){
			$('#method').val('activatePromotionCode');
			$('#m6115ActivatePSSActionForm').submit();
			return true;
		}
		$('#btnActivatePromotionCode').removeAttr('disabled');
		return false;
	}
	
	function validatePromotionCode(field,rules,i,option){
		var modelInitials = $("#model").val().substr(0,1);
		var promotionCodeInitials = $("#promotionCode").val().substr(0,1);
		//promotionCodeInitials != modelInitials ||
		if( modelInitials.length == 0 || promotionCodeInitials.length ==0){
	        return "* Wrong activation code!";
		}
	}
	
</script>
<link href="${ctx}/GUSAWeb/web/css/pssActivateStyle.css" rel="stylesheet" type="text/css" />
<!-- Google Font -->
<link rel="preconnect" href="https://fonts.googleapis.com" />
<link rel="preconnect" href="https://fonts.gstatic.com" crossorigin />
<link	href="https://fonts.googleapis.com/css2?family=Roboto:wght@400;500;700&display=swap"	rel="stylesheet" />
<!-- fontawsome -->
<link	rel="stylesheet"	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css"/>
<!-- custom mobile style -->
<link rel="stylesheet" href="${ctx}/GUSAWeb/web/css/custom_mobile.min.css" />

<body class="fix-sidebar  vsc-initialized">

	<!-- Preloader -->
	<!-- <div class="preloader">
		<div class="cssload-speeding-wheel"></div>
	</div> -->
	<!-- <div id="wrapper"> -->
		<!-- page content -->
		<!-- <div id="page-wrapper"> -->
			<div class="container-fluid">
				<div class="row bg-title">
                    <div class="col-lg-6 col-sm-8 col-xs-8">
						<h4 class="page-title"><mtag:message key="WEB.ActivatePromotionCode" /></h4>
					</div>
                    <div class="col-lg-6 col-md-4 col-xs-4">
						<c:if test="${m6115ActivatePSSActionForm.customerId=='698'}">
							<span class="breadcrumb">
							<img src="${ctx}/images/vw/VAS_LOGO.png" width="102" height="52">
							</span>
						</c:if>
						<c:if test="${m6115ActivatePSSActionForm.customerId!='698'}">
							<ol class="breadcrumb">
								<li class="active"><mtag:message key="WEB.ActivatePromotionCode" /></li>
							</ol>
						</c:if>
					</div>
				</div>
				<!-- .row -->

						<div class="white-box content-box">
							<div id="exampleValidator" class="wizard">
								<html:form action="/activatePSS.do"
									styleId="m6115ActivatePSSActionForm"
									styleClass="form-horizontal" method="post">
									<div class="border-box">
										 	<div class="form-group  m-b-0">
												<div class="col-md-10 text-left">
													<div class="row">
														<div class="col-md-6 col-xs-12">
															<div class="form-group">
																<label class="col-md-4 control-label"><mtag:message key="WEB.Serial_Number" /></label>
																<div class="col-md-8">
																	<p class="form-control-static">${m6115ActivatePSSActionForm.serialNumber}</p>
																</div>
															</div>
															<div class="form-group">
																<label class="col-md-4 control-label"><mtag:message key="WEB.Model" /></label>
																<div class="col-md-8">
																	<p class="form-control-static">${m6115ActivatePSSActionForm.model}</p>
																</div>
															</div>
															<div class="form-group">
																<label class="col-md-4 control-label "><font style="color:red;">*</font><mtag:message key="WEB.PromotionCode" /></label>
																<div class="col-md-8">
																	<html:text styleClass="max-width-md form-control  validate[required,funcCall[validatePromotionCode]]" property="promotionCode" styleId="promotionCode" maxlength="100" />
																</div>
															</div>
															<div class="form-group">
																<label class="col-md-4 control-label"><font style="color:red;">*</font><mtag:message key="WEB.M1190GUSAUSERADDRESS.COMPANY_NAME" /></label>
																<div class="col-md-8">
																	<html:text styleClass="max-width-md form-control validate[required]" property="companyName" styleId="companyName" maxlength="100" />
																</div>
															</div>
															<div class="form-group">
																<label class="col-md-4 control-label"><font style="color:red;">*</font><mtag:message key="WEB.M3210CREATEPARTSORDERCONFIRMATION.CONTACT_EMAIL" /></label>
																<div class="col-md-8">
																	<html:text styleClass="max-width-md form-control validate[required,custom[email]]" property="contactEmail" styleId="contactEmail" maxlength="100" />
																</div>
															</div>
															<c:if test="${not empty m6115ActivatePSSActionForm.message}">
																<div class="form-group">
																	<label class="col-md-4 control-label"></label>
																	<div id="errorMsgTxt" class="col-md-8 errorMsgTxt">${m6115ActivatePSSActionForm.message}</div>
																</div>
															</c:if>
                                                            <div class="d-block d-md-none">
                                                                <a
                                                                    class="btn-text-collapse collapsed"
                                                                    role="button"
                                                                    data-toggle="collapse"
                                                                    href="#collapseExample1"
                                                                    aria-expanded="false"
                                                                    aria-controls="collapseExample1"
                                                                >
                                                                    <h3 class="box-title m-b-0">
                                                                        <mtag:message key="WEB.M3210CREATEPARTSORDERCONFIRMATION.TERMS_CONDITIONS"/>
                                                                        <i class="fa-solid fa-sort-down"></i>
                                                                    </h3>
                                                                </a>

                                                                <div class="collapse" id="collapseExample1">
                                                                    <div class="well">
                                                                        <mtag:message key="WEB.PSS_ACTIVATION.TERMS_DETAIL"/>
                                                                    </div>
                                                                </div>
                                                            </div>

															<div class="form-group">
																<label class="col-md-4 control-label"></label>
																<div class="col-md-8">
																	<div class="wizard-buttons p-l-0" style="float: left;">
																		<a class="wizard-back btn w-xs" href="javascript:return;" role="button" onclick="gotoPrevPage()"><mtag:message key="WEB.M3340CREATERMAPROBLEM.BACK" /></a> &nbsp;
																		<button type="button" onclick="gotoNextPage()" id="btnActivatePromotionCode" class="btn  w-md wizard-next btn-custom"><mtag:message key="WEB.Acrivate" /></button>
																	</div>
																</div>
															</div>
															<html:hidden property="method" styleId="method"/>
															<html:hidden property="model" styleId="model" />
															<html:hidden property="serialNumber" styleId="serialNumber" />
                                                            <html:hidden property="customerId" styleId="customerId"  />
														</div>
														
														<div class="col-md-6 col-xs-12">
                                                            <div class="d-none d-md-block">
                                                                <a
                                                                    class="btn-text-collapse collapsed"
                                                                    role="button"
                                                                    data-toggle="collapse"
                                                                    href="#collapseExample"
                                                                    aria-expanded="false"
                                                                    aria-controls="collapseExample"
                                                                >
                                                                    <h3 class="box-title m-b-0">
                                                                        <mtag:message key="WEB.M3210CREATEPARTSORDERCONFIRMATION.TERMS_CONDITIONS"/>
                                                                        <i class="fa-solid fa-sort-down"></i>
                                                                    </h3>
                                                                </a>

                                                                <div class="collapse" id="collapseExample">
                                                                    <div class="well">
                                                                    <mtag:message key="WEB.PSS_ACTIVATION.TERMS_DETAIL"/>
                                                                    </div>
                                                                </div>
                                                            </div>
									 
														</div>														
													</div>
												</div>
											</div>
									</div>
								</html:form>
							</div>
						</div>

			</div>
			<footer class="footer text-center"><mtag:message key="WEB.CONTACT-APAC.COPRIGHT_RESERVED" /></footer>
		<!-- </div> -->
	<!-- </div> -->
</body>
</html>