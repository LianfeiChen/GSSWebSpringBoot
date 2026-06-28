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
		//$('#h3TC').append('<i class="fa-solid fa-sort-down" />');
	});

	function searchSN() {
		$('#method').val('searchSerialNumber');
		$('#m6115ActivatePSSActionForm').submit();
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

<body class="fix-sidebar   vsc-initialized">
	
	<!-- page content -->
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


					<div class="white-box  content-box">
						<div id="exampleValidator" class="wizard">
							<html:form action="/activatePSS.do"
								styleId="m6115ActivatePSSActionForm"
								styleClass="form-inline" method="post">
								<div class="border-box">
										<div class="form-inline">
											<label for="serialNumber" class="control-label"><mtag:message key="WEB.Serial_Number" /></label>
											<div class="input-group  max-width-md">
												<html:text styleId="serialNumber" property="serialNumber" onchange="$('#errorMsgTxt').empty();" styleClass="validate[required] form-control AUTO_UPPERCASE" />
												<span class="input-group-btn">
													<button type="button" onclick="$('#errorMsgTxt').empty();searchSN();" class="btn waves-effect waves-light btn-danger btn-custom collapseble">
														<mtag:message key="WEB.M1801SEARCHSN.SEARCH" />
													</button>
												</span>
											</div>
											<c:if test="${not empty m6115ActivatePSSActionForm.message}">
												<div id="errorMsgTxt" class="errorMsgTxt">${m6115ActivatePSSActionForm.message}</div>
											</c:if>
											<p>
												<!--span class="help-block"><a href="#" data-toggle="modal" data-target="#responsive-modal"> <mtag:message key="WEB.M1801SEARCHSN.HOW_NUMBER" /> </a></span-->
											</p>
											<!--%@ include file="/GUSAWeb/web/header/DivFindSN.jsp"%  -->
											<div class="mb-70"></div>
											<a
												class="btn-text-collapse collapsed"
												role="button"
												data-toggle="collapse"
												href="#collapseExample"
												aria-expanded="false"
												aria-controls="collapseExample"
											>
												<h3 id="h3TC" class="box-title m-b-0"><mtag:message key="WEB.M3210CREATEPARTSORDERCONFIRMATION.TERMS_CONDITIONS"/>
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
								<html:hidden property="method" styleId="method"/>
								<html:hidden property="contactEmail" styleId="contactEmail" />
								<html:hidden property="companyName" styleId="companyName" />
                                <html:hidden property="customerId" styleId="customerId"  />
							</html:form>
						</div>
					</div>

		</div>
		<footer class="footer text-center">
			<mtag:message key="WEB.CONTACT-APAC.COPRIGHT_RESERVED" />
		</footer>
</body>
</html>