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
	function gotoPrevPage(){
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
	<title>PSS Code Upload Successfully</title>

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

		<form:form action="${ctx}/activatePSS"  id="m6115ActivatePSSActionForm" cssClass="form-horizontal" method="post" modelAttribute="m6115ActivatePSSActionForm">
			<div class="border-box">
				<div class="form-group m-b-0">
						<div class="col-md-12 text-left">
							<div class="row">
								<div class="col-md-12">
									<div>
										<c:if test="${not empty m6115ActivatePSSActionForm.message}">
											<div class="form-group">
												<label class="col-md-4 control-label"></label>
												<div id="errorMsgTxt" class="col-md-8 errorMsgTxt">${m6115ActivatePSSActionForm.message}</div>
											</div>
										</c:if>
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label"></label>
									<div class="col-md-8">
										<div class="wizard-buttons p-l-0" style="float: left;">
											<a class="wizard-back btn w-xs" href="javascript:return;" role="button" onclick="gotoPrevPage()"><mtag:message key="WEB.M3340CREATERMAPROBLEM.BACK" /></a> &nbsp;
										</div>
									</div>
								</div>

								<form:hidden path="method" id="method" value="layoutUploadSNs"/>
								<form:hidden path="contactEmail" id="contactEmail"  />
								<form:hidden path="companyName" id="companyName"  />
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
