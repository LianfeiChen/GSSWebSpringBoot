<%@ include file="/Header/TagHeader.jsp"%>
<html>
<head>
    <%@ include file="/GUSAWeb/web/header/MobileWebHead.jsp"%>
	<c:if test="${empty TAG_LANG}">
		<c:set property="TAG_LANG" value="en" var="TAG_LANG" />
	</c:if>
	<%@ include file="/Header/JQueryValidationHeader.jsp"%>
<script type="text/javascript">

	jQuery(document).ready(function() {
		jQuery("#m6115ActivatePSSActionForm").validationEngine();
	});
	
	function gotoPrevPage(){
		$('#method').val('initializationPage');
		$('#snFile').remove();
		$('#m6115ActivatePSSActionForm')[0].submit();
	}
	
	function uploadSNs(){
		$('#btnActivatePromotionCode').attr('disabled','disabled');
		if(jQuery("#m6115ActivatePSSActionForm").validationEngine("validate")){
			$('#m6115ActivatePSSActionForm').submit();
			return true;
		}
		$('#btnActivatePromotionCode').removeAttr('disabled');
		return false;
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
	<title>Upload Serial and PSS Code</title>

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
								<form:form action="${ctx}/activatePSS" id="m6115ActivatePSSActionForm" cssClass="form-horizontal"  enctype="multipart/form-data" method="post" modelAttribute="m6115ActivatePSSActionForm">
									<div class="border-box">
										 	<div class="form-group  m-b-0">
												<div class="col-md-10 text-left">
													<div class="row">
														<div class="col-md-6 col-xs-12">
															<div class="form-group">
																<label class="col-md-4 control-label requiredLabel"><mtag:message key="WEB.M1190GUSAUSERADDRESS.COMPANY_NAME" /></label>
																<div class="col-md-8">
																	<form:input cssClass="max-width-md form-control validate[required]" path="companyName" id="companyName" maxlength="100" />
																</div>
															</div>
															<div class="form-group">
																<label class="col-md-4 control-label requiredLabel"><mtag:message key="WEB.M3210CREATEPARTSORDERCONFIRMATION.CONTACT_EMAIL" /></label>
																<div class="col-md-8">
																	<form:input cssClass="max-width-md form-control validate[required,custom[email]]" path="contactEmail" id="contactEmail" maxlength="100" />
																</div>
															</div>
															<div class="form-group">
																<label class="col-md-4 control-label requiredLabel"><mtag:message key="WEB.M3230REGISTERPRODUCT.EXCEL_SHEET" /></label>
																<div class="col-md-8">
																	<a href="/MSS/downloadFileAction.do?REFERENCE_ID=PSS_CODE_UPLOAD_TEMPLATE"><mtag:message key="WEB.DownloadExample" /></a><br>
																	<form:input type="file" cssClass="max-width-md form-control validate[required]" path="snFile" id="snFile"   />
																</div>
															</div>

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
																		<button type="button" onclick="uploadSNs()" id="btnActivatePromotionCode" class="btn  w-md wizard-next btn-custom"><mtag:message key="WEB.UPLOAD" /></button>
																	</div>
																</div>
															</div>
															<form:hidden path="method" id="method" value="uploadSNs"/>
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
								</form:form>
							</div>
						</div>

			</div>
			<footer class="footer text-center"><mtag:message key="WEB.CONTACT-APAC.COPRIGHT_RESERVED" /></footer>
		<!-- </div> -->
	<!-- </div> -->
</body>
</html>
