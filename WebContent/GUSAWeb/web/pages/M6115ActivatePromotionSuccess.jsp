<%@ include file="/Header/TagHeader.jsp"%>
<html>
<head>
	<c:if test="${m6115ActivatePSSActionForm.method!='getEmailContent'}">
		<%@ include file="/GUSAWeb/web/header/MobileWebHead.jsp"%>
	</c:if>
<c:if test="${empty TAG_LANG}">
	<c:set property="TAG_LANG" value="en" var="TAG_LANG" />
</c:if>
<style>
	body {
		font-family: "Helvetica Neue", Helvetica, Arial, sans-serif;
		font-size: 14px;
		line-height: 1.42857143;
		color: #333;
		background-color: #fff;
	}
	label {
		display: inline-block;
		max-width: 100%;
		margin-bottom: 5px;
		font-weight: bold;
	}
	td{
		padding: 7px;
    }
	td.control-label{
		width:150px;
	}
	.form-horizontal .control-label {
		padding-top: 7px;
		margin-bottom: 0;
		text-align: right;
	}	
	.col-md-12 {
		width: 100%; 
		padding-left: 15px;
	}
	.col-md-8 {
		width: 66.66666667%;
	}
	.col-md-3 {
		width: 25%;
	}
	.col-md-6 {
		width: 50%;
	}
	.col-md-10 {
		width: 83.33333333%;
	}
	.col-md-3, .col-md-6, .col-md-8, .col-md-10 {
		float: left;
		position: relative;
		min-height: 1px;		
	}
	.row {
		margin-right: -15px;
		margin-left: -15px;
	}
	.container-fluid {
		padding-right: 15px;
		padding-left: 15px;
		margin-right: auto;
		margin-left: auto;
	}
	.text-left {
		text-align: left;
	}

	.form-horizontal .form-group {
		margin-right: -15px;
		margin-left: -15px;
	}
	.text-center {
		text-align: center;
	}
	footer {
		display: block;
	}
	
	a{
		color: rgb(0, 0, 238);
		text-decoration: underline;
	}
	p.form-control-static{
		padding-left: 15px;
	}
	div.bg-title	{
		margin-bottom: 0px;
	}
		
	.where_serial_block  td.red_cross{
		margin:0in;font-family:"Segoe UI Symbol";font-size:29.0pt;
	  color:red;text-align:center;
	  }
	.where_serial_block  td.green_tick{
		margin:0in;font-family:"Segoe UI Symbol";font-size:29.0pt;
	  color:#548235;text-align:center;
	}
	.where_serial_block table{
		border-collapse:collapse;
	}
	.where_serial_block th, .where_serial_block td {
		padding:5px;font-family:Calibri;font-size:16.0pt;color:black;font-weight:bold;
		border-style:solid;border-color:#7f7f7f;border-width:1pt;
	}
	.where_serial_block th{
		 background-color:#F79646;vertical-align:top; padding:4pt 4pt 4pt 4pt;
	}	
</style>

<script type="text/javascript">

	function activateAnotherPromotionCode(){
	    document.forms[0].submit();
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

</head>
<body class="fix-sidebar   vsc-initialized">

 
	<div class="container-fluid">
		<c:if test="${m6115ActivatePSSActionForm.method!='getEmailContent'}">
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
						<li class="active">
							<mtag:message key="WEB.ActivatePromotionCode" />
						</li>
					</ol>
				</c:if>						
				</div>
			</div>
		</c:if>
		<!-- .row -->

		<form:form action="${ctx}/activatePSS" id="m6115ActivatePSSActionForm" cssClass="form-horizontal" method="post" modelAttribute="m6115ActivatePSSActionForm">
			<div class="border-box">
				<div class="form-group m-b-0">
						<div class="col-md-12 text-left">
							<div class="row">
								<div class="col-md-12">
									<div>
										<span><b>
											<mtag:message key="WEB.ACTIVATE_PSS_CODE_PREFIX.SUCCESS" /> ${m6115ActivatePSSActionForm.serialNumber} <mtag:message key="WEB.ACTIVATE_PSS_CODE_SUFFIX.SUCCESS" />
											
											<br>
											<c:if test="${m6115ActivatePSSActionForm.method!='getEmailContent'}">
												You will receive an Email soon. Please save and/or print the Email as proof of purchase.
											</c:if>
											<!-- c:if test="${m6115ActivatePSSActionForm.customerId=='698' and m6115ActivatePSSActionForm.method=='getEmailContent'}">
												<br>Please check the activated service via <a href="https://support.getac.com/Portal/Page/786">support.getac.com</a> -&gt; Warranty check.
											 /c:if -->
											</b>
											<br> &nbsp;
										</span>
									</div>
									<c:if test="${m6115ActivatePSSActionForm.customerId==698}">
										<c:if test="${m6115ActivatePSSActionForm.method!='getEmailContent'}">
											<div class="d-block d-md-none m-b-20">
												<img class="device-img" src="${ctx}/images/vw/${m6115ActivatePSSActionForm.model}.jpg" />
											</div>
										</c:if>
									</c:if>
								</div>
								<div class="col-md-12 col-sm-12 col-xs-12">
								<table style="width:100%;">
									<tr>
									<td class="table-100 table-md-50 p-0">
										<table style="width: 100%">
										<tr>
											<td class= "control-label"> 
												<label class= "control-label"><mtag:message key="WEB.Serial_Number" /></label></td>
											<td><p class="form-control-static">${m6115ActivatePSSActionForm.serialNumber}</p></td>
										</tr>
										<tr>
											<td class= "control-label">
										<label class="control-label" ><mtag:message key="WEB.Model" /></label></td>
											<td><p class="form-control-static">${m6115ActivatePSSActionForm.model}</p></td>
										</tr>
										<tr>
											<td class= "control-label">
										<label class="control-label"><mtag:message key="WEB.PromotionCode" /></label></td>
											<td><p class="form-control-static">${m6115ActivatePSSActionForm.promotionCode}</p></td>
										</tr>
										<c:if test="${m6115ActivatePSSActionForm.customerId=='698' and not empty m6115ActivatePSSActionForm.promotionInfo and not empty m6115ActivatePSSActionForm.promotionInfo.SERVICE_DESCRIPTION}">
										<tr>
											<td class= "control-label"> <label class="control-label">Activated Service</label></td>
											<td>
											<c:if test="${m6115ActivatePSSActionForm.method!='getEmailContent'}">
												<p class="form-control-static">
												<span class="help-block"><a href="#" data-toggle="modal" data-target="#responsive-modal">
													${m6115ActivatePSSActionForm.promotionInfo.SERVICE_DESCRIPTION} 
												 </a>  </span>
												</p>
											</c:if>
											<c:if test="${m6115ActivatePSSActionForm.method=='getEmailContent'}">
											<p class="form-control-static">${m6115ActivatePSSActionForm.promotionInfo.SERVICE_DESCRIPTION} </p>
											</c:if>
											</td>
										</tr>
										<tr>
											<td class= "control-label">
										<label class="control-label">Warranty End Date</label></td>
											<td><p class="form-control-static">${m6115ActivatePSSActionForm.promotionInfo.WARRANTY_END_DATE}</p></td>
										</tr>
										</c:if>
										<tr>
											<td class= "control-label">
										<label class="control-label"><mtag:message key="WEB.M1190GUSAUSERADDRESS.COMPANY_NAME" /></label> </td>
											<td>
											<p class="form-control-static">${m6115ActivatePSSActionForm.companyName}</p>
											</td>
										</tr>
										<tr>
											<td class= "control-label">
										<label class="control-label"><mtag:message key="WEB.M3210CREATEPARTSORDERCONFIRMATION.CONTACT_EMAIL" /></label></td>
											<td>
											<p class="form-control-static">${m6115ActivatePSSActionForm.contactEmail}</p>
											</td>
										</tr>
										<c:if test="${m6115ActivatePSSActionForm.method!='getEmailContent'}">
											<tr>
												<td colspan="2">
													<!-- button -->
													<div class="wizard-buttons form-control-static m-t-10" >
														<button type="button" onclick="activateAnotherPromotionCode()" id="btnActivateAnotherPromotionCode" class="btn wizard-next btn-custom"><mtag:message key="WEB.ActivateAnotherPromotionCode" /></button>
													</div>
												</td>
											</tr>
										</c:if>
									</table>
										
									<c:if test="${m6115ActivatePSSActionForm.method!='getEmailContent'}">
										<%@ include file="/GUSAWeb/web/pages/DivWarrantyCompare.jsp"%>
									</c:if>
								</td>
								<td class="table-100 table-md-50">
									<c:if test="${m6115ActivatePSSActionForm.customerId==698}">
										<div class="d-none d-md-block">
											<c:if test="${m6115ActivatePSSActionForm.method!='getEmailContent'}">
												<img class="img-device"  src="${ctx}/images/vw/${m6115ActivatePSSActionForm.model}.jpg">
											</c:if>
											<c:if test="${m6115ActivatePSSActionForm.method=='getEmailContent'}">
												<%@ include file="/GUSAWeb/web/pages/FixedDivWarrantyCompare.jsp"%>
											</c:if>
										</div>
									</c:if>

								</td></tr></table>
									<form:hidden path="method" id="method" value="activateAnotherPromotionCode"/>
									<form:hidden path="contactEmail" id="contactEmail"  />
									<form:hidden path="companyName" id="companyName"  />
									<form:hidden path="customerId" id="customerId"  />
								</div>
								
							</div>
						</div>

				</div>
			</div>
		</form:form>
	</div>
	<c:if test="${m6115ActivatePSSActionForm.method!='getEmailContent'}">
	<footer class="footer text-center"><mtag:message key="WEB.CONTACT-APAC.COPRIGHT_RESERVED" /></footer>
	</c:if>
 
</body>
</html>