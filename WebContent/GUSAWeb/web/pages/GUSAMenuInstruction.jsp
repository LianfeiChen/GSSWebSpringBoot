
<%@ include file="/Header/TagHeader.jsp"%>
<html>
<%@ include file="/GUSAWeb/web/header/WebHead.jsp"%>


<body class="fix-sidebar">
	<!--My admin Custom CSS -->
	<link href="${ctx}/GUSAWeb/plugins/bower_components/owl.carousel/owl.carousel.min.css" rel="stylesheet" type="text/css" />
	<link href="${ctx}/GUSAWeb/plugins/bower_components/owl.carousel/owl.theme.default.css" rel="stylesheet"
		type="text/css" />
	<!-- jQuery for carousel -->
	<script src="${ctx}/GUSAWeb/plugins/bower_components/owl.carousel/owl.carousel.min.js"></script>
	<script src="${ctx}/GUSAWeb/plugins/bower_components/owl.carousel/owl.custom.js"></script>
	<script type="text/javascript">

	</script>
	<!-- Preloader -->
	<div class="preloader">
		<div class="cssload-speeding-wheel"></div>
	</div>
	<div id="wrapper">

		<%@ include file="/GUSAWeb/web/header/WebTop.jsp"%>
		<%@ include file="/GUSAWeb/web/header/WebLeftNav.jsp"%>
		<!-- Page Content -->
		<div id="page-wrapper">
			<div class="container-fluid">
				<br />
				<!-- .row -->
				<div class="row">
					<div class="col-lg-12">
						<div class="panel panel-default">
							<div class="panel-heading"><mtag:message key="WEB.EMEAMENUINSTRUCTION.GETAC_SERVICE_CENTER"/><!-- Getac Service Center --></div>
							<div class="panel-wrapper p-b-10 collapse in">
								<div id="owl-demo" class="owl-carousel owl-theme">
									<div class="item">
										<a href="http://us.getac.com/notebooks/b300/features.html?utm_source=GSS&utm_medium=banner&utm_feature=B300" target="_blank">
											<img src="../../plugins/images/heading-bg/ServiceSite-Main-Banners-B300.jpg"
											alt="Getac Rugged Solutions"></a>
									</div>
									<div class="item">
										<a href="http://us.getac.com/tablets/rx10h/features.html?utm_source=GSS&utm_medium=banner&utm_feature=RX10H"  target="_blank">
											<img src="../../plugins/images/heading-bg/ServiceSite-Main-Banners-RX10H.jpg"
											alt="Getac Rugged Solutions"></a>
									</div>
									<div class="item">
										<a href="http://us.getac.com/notebooks/s410/features.html?utm_source=GSS&utm_medium=banner&utm_feature=S410"  target="_blank"><img src="../../plugins/images/heading-bg/ServiceSite-Main-Banners-S410.jpg"
											alt="Getac Rugged Solutions"></a>
									</div>
									<div class="item">
										<a href="http://us.getac.com/tablets/mx50/features.html?utm_source=GSS&utm_medium=banner&utm_feature=MX50" target="_blank"><img src="../../plugins/images/heading-bg/Getac-MX50.jpg"
											alt="Getac Rugged Solutions"></a>
									</div>
									<div class="item">
										<a href="http://us.getac.com/tablets/zx70/features.html?utm_source=GSS&utm_medium=banner&utm_feature=ZX70" target="_blank"><img src="../../plugins/images/heading-bg/Getac-ZX70.jpg"
											alt="Getac Rugged Solutions"></a>
									</div>

								</div>
							</div>
						</div>
					</div>
				</div>
				<!-- /.row -->
				<!-- .row -->
				<div class="row">
					<div class="col-lg-12">
						<div class="panel panel-default">
							<div class="panel-heading"><mtag:message key="WEB.EMEAMENUINSTRUCTION.GETAC_NEW_SERVICE_CENTER"/><!-- Getac NEW SERVICE CENTER that makes customers happy -->.</div>
							<div class="panel-wrapper p-b-10 collapse in">
								<div id="owl-demo2" class="owl-carousel owl-theme">
									<div class="item">
										<a href="https://www.getacestore.com/" target="_blank"><img
											src="${ctx}/GUSAWeb/plugins/images/big/ServiceSite-Small-Images-eStore.jpg " alt="Getac e-Store"></a>
									</div>
									<div class="item">
										<a href="http://us.getac.com/support/drivers.html" target="_blank"><img
											src="${ctx}/GUSAWeb/plugins/images/big/ServiceSite-Small-Images-Driver-download.jpg" alt="Getac Rugged Solutions"></a>
									</div>
									<div class="item">
										<a href="http://us.getac.com/solutions/veretos-mvs/veretos-mvs.html" target="_blank"><img
											src="${ctx}/GUSAWeb/plugins/images/big/ServiceSite-Small-Images-Video-Solution.jpg" alt="Video"></a>
									</div>
									<div class="item">
										<a href="${ctx}/GUSAWeb/web/pages/TechSupportFAQ.jsp"><img src="${ctx}/GUSAWeb/plugins/images/big/ServiceSite-Small-Images-FAQ.jpg" alt="Getac Service FAQ"></a>
									</div>
									<div class="item">
										<a href="/MSS/downloadFileAction.do?REFERENCE_ID=GETAC_SERVICE_DOC"><img src="${ctx}/GUSAWeb/plugins/images/big/ServiceSite-Small-Images-Service.jpg" alt="Getac Services"></a>
									</div>
									<div class="item">
										<a href="${ctx}/GUSAWeb/web/pages/UserManuals.jsp"><img src="${ctx}/GUSAWeb/plugins/images/big/ServiceSite-Small-Images-Manuals.jpg" alt="Getac Manual"></a>
									</div>

									<!--div class="item">
										<a href="#"><img src="../../plugins/images/big/ServiceSite-Small-Images-BWC.jpg"
											alt="Getac Reugged Solutions"></a>
									</div>
									<div class="item">
										<a href="#"><img src="../../plugins/images/big/ServiceSite-Small-Images-eStore.jpg"
											alt="Getac Reugged Solutions"></a>
									</div>
									<div class="item">
										<a href="#"><img src="../../plugins/images/big/ServiceSite-Small-Images-FAQ.jpg"
											alt="Getac Reugged Solutions"></a>
									</div>
									<div class="item">
										<a href="#"><img src="../../plugins/images/big/ServiceSite-Small-Images-BWC.jpg"
											alt="Getac Reugged Solutions"></a>
									</div>
									<div class="item">
										<a href="#"><img src="../../plugins/images/big/ServiceSite-Small-Images-FAQ.jpg"
											alt="Getac Reugged Solutions"></a>
									</div-->

								</div>
							</div>
						</div>
					</div>
				</div>
				<!-- /.row -->
				<!-- .row -->
				<!-- /.container-fluid -->
				<footer class="footer text-center"><mtag:message key="WEB.CONTACT-APAC.COPRIGHT_RESERVED"/><!-- Copyright &copy; Getac Inc. All rights reserved -->. </footer>


			</div>
		</div>

	</div>
	<script type="text/javascript">
		$('#liHome').addClass('active');
	</script>
</body>
</html>
