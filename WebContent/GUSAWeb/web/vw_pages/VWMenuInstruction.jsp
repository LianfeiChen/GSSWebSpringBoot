
<%@ include file="/Header/TagHeader.jsp"%>
<html>
<%@ include file="/GUSAWeb/web/header/WebHead.jsp"%>

<c:if test="${empty com_sys_id}">
<!-- not login yet, or session out, go back to login page -->
	<c:redirect url = "/GUSAWeb/web/vw_pages/VWLogin.jsp"/>
</c:if>
<body class="fix-sidebar">
<link href="${ctx}/css/setting_layout.css" rel="stylesheet" type="text/css" />
<script  type="text/javascript" src="${ctx}/scripts/utils.js?ver=1.3.3"></script>
<style type="text/css">
div#popupGDPR {
    width: 80%;
    margin-left: -40%;
}
</style>

<script type="text/javascript">
	var gdprPopup = null;
	jQuery(document).ready(function(){
		if('${param.checkGDPR}'=='Y'){
			//init GDPR popup
			updatePrivacyPolicyLink();
			gdprPopup = new PopupWin('popupGDPR', $('#divGDPR').html());
			$('a.btn_close').hide();
			$('#wrapper').hide();
			gdprPopup.show();
			
			//binding gdpr buttons functions
			$('button[name="btnGDPRConsent"]').click(function(){
				gdprPopup.hide();
				//update gdpr
				var param = {
					method : "agreeGDPR",
					userEmpSysId : "${emp_sys_id}"
				};
				var fnCallBack = function(vResult) {
					if (vResult.success ) {
						$('#wrapper').show();
					} else {
						$('#wrapper').show();
					}
				}
				callJQueryAjax("${ctx}/M1110action.do", param, fnCallBack, "Fail to Update System!");
			});
			$('button[name="btnGDPRDecline"]').click(function(){
				$('#gdprAgreed').val('N');
				//clear selected country
				//hide the popup
				gdprPopup.hide();
				window.location.href ="${ctx}/logout.jsp"
				
				
			});
		}
	});
</script>
	<!--My admin Custom CSS -->
	<link href="${ctx}/GUSAWeb/plugins/bower_components/owl.carousel/owl.carousel.min.css" rel="stylesheet" type="text/css" />
	<link href="${ctx}/GUSAWeb/plugins/bower_components/owl.carousel/owl.theme.default.css" rel="stylesheet" type="text/css" />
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
									 
									<!-- div class="item">
										<a href="http://en.getac.com/notebooks/s410/features.html?utm_source=GSS&utm_medium=banner&utm_feature=S410"  target="_blank"><img src="../../plugins/images/heading-bg/ServiceSite-Main-Banners-S410.jpg"
											alt="Getac Rugged Solutions"></a>
									</div -->
								 	<div class="item">
										<a href="#"><img src="../../plugins/images/heading-bg/VW-banner.jpg" alt="Getac Rugged Solutions"></a>
									</div>

								</div>
							</div>
						</div>
					</div>
				</div>
				<!-- /.row -->
				 
				<!-- /.container-fluid -->
				<footer class="footer text-center"><mtag:message key="WEB.CONTACT-APAC.COPRIGHT_RESERVED"/><!-- Copyright &copy; Getac Inc. All rights reserved -->. </footer>


			</div>
		</div>

	</div>
<%@ include file="/Header/GDPRNotice.jsp"%>	
	<script type="text/javascript">
		$('#liHome').addClass('active');
	</script>
</body>
</html>
