<%@ include file="/Header/TagHeader.jsp"%>
<html>
<head>
<head>
<meta charset="utf-8">
<meta http-equiv="X-UA-Compatible" content="IE=edge">
<meta name="viewport" content="width=device-width, initial-scale=1">
<meta name="description" content="">
<meta name="author" content="">
<link rel="icon" type="image/png" sizes="16x16" href="${ctx}/images/logos/favicon.ico">
<title>Getac Online Service Center</title>
<!-- Bootstrap Core CSS -->
<link href="${ctx}/GUSAWeb/web/bootstrap/dist/css/bootstrap.min.css" rel="stylesheet">


<!-- Custom CSS -->
<link href="${ctx}/GUSAWeb/web/css/style.css?ver=1.2" rel="stylesheet">
<!-- color CSS -->
<link href="${ctx}/GUSAWeb/web/css/colors/default.css?ver=1.2" id="theme" rel="stylesheet">
<style type="text/css">
.form-horizontal .form-group {
	margin-bottom: 5px;
}
.wizard-content .form-control{
	height: 33px;
}
</style>
 

<!-- /#wrapper -->
<!-- jQuery -->
<script src="${ctx}/GUSAWeb/plugins/bower_components/jquery/dist/jquery.min.js"></script>
<script src="${ctx}/GUSAWeb/plugins/bower_components/jquery/dist/jquery-migrate-1.4.1.js"></script>




<!-- Bootstrap Core JavaScript -->
<script src="${ctx}/GUSAWeb/web/bootstrap/dist/js/bootstrap.min.js"></script>

<!-- GSS Util-->
<script src="${ctx}/scripts/utils.js"></script>

</head>
<body class="fix-sidebar">
	<%@ include file="/Header/JQueryValidationHeader.jsp"%>
	<%@ include file="/Header/GoogleGeoHeader.jsp"%>

	<script type="text/javascript">
		//init validator
		jQuery(document).ready(function() {
			initAddressForm('commonAddressForm', 'ship');
		});
	</script>

	<div id="wrapper">


		<form:form action="${ctx}/commonAddressAction" id="commonAddressForm" cssClass="form-horizontal" method="post" modelAttribute="commonAddressForm">
		<!-- page content -->
			<jsp:include page='/GUSAWeb/web/pages/misc/AddressTemplateInc.jsp'>
				<jsp:param name="addressPrefix" value="ship" />
			</jsp:include>
			<form:hidden path="method" id="method" />
			<form:hidden path="shipAddressId" id="shipAddressId" />
		</form:form>
	</div>

</body>
</html>
