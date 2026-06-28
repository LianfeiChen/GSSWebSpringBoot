<head>
<meta charset="utf-8">
<meta http-equiv="X-UA-Compatible" content="IE=edge">
<!-- Tell the browser to be responsive to screen width -->
<meta name="viewport" content="width=device-width, initial-scale=1">
<meta name="description" content="">
<meta name="author" content="">
<!-- Favicon icon -->
<link rel="icon" type="image/png" sizes="16x16" href="${ctx}/images/logos/favicon.ico">
<title>Getac Online Service Center</title>
<!-- Bootstrap Core CSS -->
<link href="${ctx}/GUSAWeb/web/bootstrap/dist/css/bootstrap.min.css" rel="stylesheet">
<!-- Menu CSS -->
<link href="${ctx}/GUSAWeb/plugins/bower_components/sidebar-nav/dist/sidebar-nav.min.css" rel="stylesheet">
<!-- Wizard CSS -->
<link href="${ctx}/GUSAWeb/plugins/bower_components/jquery-wizard-master/css/kasp_wizard.css" rel="stylesheet">
<!--alerts CSS -->
<link href="${ctx}/GUSAWeb/plugins/bower_components/sweetalert/sweetalert.css" rel="stylesheet" type="text/css">

<!-- animation CSS -->
<link href="${ctx}/GUSAWeb/web/kasp_css/animate.css" rel="stylesheet">
<!-- Custom CSS -->
<link href="${ctx}/GUSAWeb/web/kasp_css/style.css" rel="stylesheet">
<!-- color CSS you can use different color css from css/colors folder -->
<!-- We have chosen the skin-blue (gray-dark.css) for this starter
         page. However, you can choose any other skin from folder css / colors .
         -->
<link href="${ctx}/GUSAWeb/web/kasp_css/colors/gray-dark.css" id="theme" rel="stylesheet">

<style>
.form-material .form-group {
	overflow: visible;
}
/*
.form-control {
	max-width: 90%;
}*/
</style>
<!-- HTML5 Shim and Respond.js IE8 support of HTML5 elements and media queries -->
<!-- WARNING: Respond.js doesn't work if you view the page via file:// -->
<!--[if lt IE 9]>
      <script src="https://oss.maxcdn.com/libs/html5shiv/3.7.0/html5shiv.js"></script>
      <script src="https://oss.maxcdn.com/libs/respond.js/1.4.2/respond.min.js"></script>
      <![endif]-->

<!-- jQuery -->
<script src="${ctx}/GUSAWeb/plugins/bower_components/jquery/dist/jquery.min.js"></script>
<script src="${ctx}/GUSAWeb/plugins/bower_components/jquery/dist/jquery-migrate-1.4.1.js"></script>

<!-- Bootstrap Core JavaScript -->
<script src="${ctx}/GUSAWeb/web/bootstrap/dist/js/bootstrap.min.js"></script>
<!-- Menu Plugin JavaScript -->
<script src="${ctx}/GUSAWeb/plugins/bower_components/sidebar-nav/dist/sidebar-nav.min.js"></script>
<!--slimscroll JavaScript -->
<script src="${ctx}/GUSAWeb/web/kasp_js/jquery.slimscroll.js"></script>
<!--Wave Effects -->
<script src="${ctx}/GUSAWeb/web/kasp_js/waves.js"></script>

<!-- Sweet-Alert  -->
<script src="${ctx}/GUSAWeb/plugins/bower_components/sweetalert/sweetalert.min.js"></script>
<script src="${ctx}/GUSAWeb/plugins/bower_components/sweetalert/jquery.sweet-alert.custom.js"></script>

<!-- Form Wizard JavaScript -->
<script src="${ctx}/GUSAWeb/plugins/bower_components/jquery-wizard-master/dist/jquery-wizard.min.js"></script>
<!-- FormValidation -->
<link rel="stylesheet"
	href="${ctx}/GUSAWeb/plugins/bower_components/jquery-wizard-master/libs/formvalidation/formValidation.min.css">

<!-- Sparkline chart JavaScript -->
<script src="${ctx}/GUSAWeb/plugins/bower_components/jquery-sparkline/jquery.sparkline.min.js"></script>
<script src="${ctx}/GUSAWeb/plugins/bower_components/jquery-sparkline/jquery.charts-sparkline.js"></script>
<script type="text/javascript">
	(function() {
		$('#exampleValidator').wizard({

		});
	})();
	
	var isChanged=false;
	//change RMA to SR
	$(document).ready(function(){
		if(!isChanged){
			isChanged=true;
			//change RMA to Service Request or RMAs to Service Requests
			// or change SR to Service Request
			var elements = document.getElementsByTagName('*');
			var strToMatch=/\bRMA([s|S]?)\b/g;
			var srStr2Match=/\bSR([s|S]?)\b/g;

			for (var i = 0; i < elements.length; i++) {
				var element = elements[i];

				for (var j = 0; j < element.childNodes.length; j++) {
					var node = element.childNodes[j];

					if (node.nodeType === 3) {
						var text = node.nodeValue;
						var replacedText = text.replace(strToMatch, "Service Request$1");
						replacedText = replacedText.replace(srStr2Match, "Service Request$1");

						if (replacedText !== text) {
							element.replaceChild(document.createTextNode(replacedText), node);
						}
					}
				}
			}

		}
	}); 
	
</script>

<!--Style Switcher -->
<script src="${ctx}/GUSAWeb/plugins/bower_components/styleswitcher/jQuery.style.switcher.js"></script>
<!-- GSS Util-->
<script src="${ctx}/scripts/utils.js?version=1"></script>

<!-- Bootstrap Core CSS -->
<link href="${ctx}/GUSAWeb/plugins/bower_components/datatables/jquery.dataTables.min.css" rel="stylesheet" type="text/css" />
<!-- morris CSS -->
<link href="${ctx}/GUSAWeb/plugins/bower_components/morrisjs/morris.css" rel="stylesheet">
<!-- Daterange picker plugins css -->
<link href="${ctx}/GUSAWeb/plugins/bower_components/timepicker/bootstrap-timepicker.min.css" rel="stylesheet">
<link href="${ctx}/GUSAWeb/plugins/bower_components/bootstrap-daterangepicker/daterangepicker.css" rel="stylesheet">
<!-- table buttom CSS -->
<link href="${ctx}/GUSAWeb/web/kasp_css/buttons.dataTables.min.css" rel="stylesheet">
<script>
  (function(i,s,o,g,r,a,m){i['GoogleAnalyticsObject']=r;i[r]=i[r]||function(){
  (i[r].q=i[r].q||[]).push(arguments)},i[r].l=1*new Date();a=s.createElement(o),
  m=s.getElementsByTagName(o)[0];a.async=1;a.src=g;m.parentNode.insertBefore(a,m)
  })(window,document,'script','https://www.google-analytics.com/analytics.js','ga');

  ga('create', 'UA-19175540-9', 'auto');
  ga('send', 'pageview');

</script>

<!--Counter js -->
<script src="${ctx}/GUSAWeb/plugins/bower_components/waypoints/lib/jquery.waypoints.js"></script>
<script src="${ctx}/GUSAWeb/plugins/bower_components/counterup/jquery.counterup.min.js"></script>
<!--Morris JavaScript -->
<script src="${ctx}/GUSAWeb/plugins/bower_components/raphael/raphael-min.js"></script>
<script src="${ctx}/GUSAWeb/plugins/bower_components/morrisjs/morris.js"></script>
<!-- Custom Theme JavaScript -->
<script src="${ctx}/GUSAWeb/web/kasp_js/custom.js"></script>

<!-- add data table-->
<script src="${ctx}/GUSAWeb/plugins/bower_components/datatables/jquery.dataTables.js"></script>

</head>
