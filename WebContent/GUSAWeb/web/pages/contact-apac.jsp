
<%@ include file="/Header/TagHeader.jsp"%>
<html>
<c:if test="${is_KA=='Y'}">
<%@ include file="/GUSAWeb/web/kasp_header/kasp_WebHead.jsp"%>
</c:if>
<c:if test="${is_KA!='Y'}">
<%@ include file="/GUSAWeb/web/header/WebHead.jsp"%>
</c:if>


<body class="fix-sidebar">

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
		<!-- Page Content -->
		<div id="page-wrapper">
			<div class="container-fluid">
				<p></p>


				<!-- .row -->
				<div class="row">
					<div class="col-md-12">
						<div class="white-box">




							<div class="col-md-6">
								<h2><mtag:message key="WEB.CONTACT-APAC.SERVICE_SUPPORT"/><!-- Technical Support --></h2>
								<p><!-- To contact a Getac Service Representative --><mtag:message key="WEB.CONTACT-APAC.CONTACT_REPRESENTATIVE"/></p>
								<p><!-- Call --><mtag:message key="WEB.CONTACT-APAC.CALL"/>: +886-2-2785-7888</p>
								<p>
									<!-- E-Mail --><mtag:message key="WEB.CONTACT-APAC.EMAIL"/>: <a href="mailto:GetacSupport_APAC@getac.com" class="text_link_gray">GetacSupport_APAC@getac.com</a>
								</p>
								<p>
									<mtag:message key="WEB.CONTACT-APAC.VISIT"/><!-- Visit Getac's --> <a href="http://apac.getac.com/support/support.html" target="_blank"><!-- Support page --><mtag:message key="WEB.CONTACT-APAC.SUPPORT"/></a> 
									<mtag:message key="WEB.CONTACT-APAC.FOR_SOFTWARE_GUIDES_REGISTRATION"/>
									<!-- for Q&amp;A,
									drivers and software, manuals and user guides, service requests and product registration -->
								</p>
							</div>
							<div class="clearfix"></div>
							<hr>
							 
							<div class="col-md-6">
								<iframe width="100%" height="260" frameborder="0" scrolling="no" marginheight="0" marginwidth="0"
									src="https://www.google.com/maps/embed?pb=!1m12!1m8!1m3!1d218183.12800228907!2d121.0635605!3d31.30066670000001!3m2!1i1024!2i768!4f13.1!2m1!1z5rGf6IuP55yB5piG5bGx5biC6ZW_5rGf5Y2X6Lev5Ye65Y-j5Yqg5bel5Yy6!5e0!3m2!1szh-TW!2s!4v1403846689115"
									class="m-t-20"> </iframe>
							</div>
							<div class="col-md-6 p-l-20">
								<h2><mtag:message key="WEB.CONTACT-APAC.GETAC_CHINA_SUZHOU"/><!-- Getac China (Suzhou) --></h2>
								<p>
									Jiagongqu Building, No.300 1st Avenue, Jiagongqu Dist.
									<br>Kunshan, Jiangsu, China <br> <mtag:message key="WEB.CONTACT-APAC.EXPORT_ZONE"/><!-- (Export Processing Zone) -->
								</p>
								<p>
									<a href="https://www.google.com/maps/embed?pb=!1m12!1m8!1m3!1d218183.12800228907!2d121.0635605!3d31.30066670000001!3m2!1i1024!2i768!4f13.1!2m1!1z5rGf6IuP55yB5piG5bGx5biC6ZW_5rGf5Y2X6Lev5Ye65Y-j5Yqg5bel5Yy6!5e0!3m2!1szh-TW!2s!4v1403846689115"
										target="_blank" class="btn btn-danger"><mtag:message key="WEB.CONTACT-APAC.GET_DIRECTIONS"/><!-- Get Directions --></a>
								</p>
								<p><mtag:message key="WEB.CONTACT-APAC.PHONE"/><!-- Phone -->:  +886-2-2785-7888</p>
								 
								<p>
									<mtag:message key="WEB.CONTACT-APAC.SALES"/><!-- Sales -->: <a href="mailto:Sales-Getac-APAC@getac.com" class="text_link_gray"> Sales-Getac-APAC@getac.com</a>
								</p>
								<p>
									<mtag:message key="WEB.CONTACT-APAC.SERVICE"/><!-- Service -->: <a href="mailto:GetacSupport_APAC@getac.com" class="text_link_gray">GetacSupport_APAC@getac.com</a>
								</p>
							</div>
							<div class="clearfix"></div>
						</div>
					</div>
				</div>
				<!-- /.row -->

			</div>
			<!-- /.container-fluid -->
			<footer class="footer text-center"><mtag:message key="WEB.CONTACT-APAC.COPRIGHT_RESERVED"/><!-- Copyright &copy; Getac Inc. All rights reserved -->. </footer>
		</div>
		<!-- /#page-wrapper -->


	</div>
	<script type="text/javascript">
		$('#liContactUs').addClass('active');
	</script>
</body>
</html>