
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
								<p><!-- Call --><mtag:message key="WEB.CONTACT-APAC.CALL"/>: +44 (0)1952 207 228</p>
								<p>
									<!-- E-Mail --><mtag:message key="WEB.CONTACT-APAC.EMAIL"/>: <a href="mailto:GetacSupport_UK@getac.com" class="text_link_gray">GetacSupport_UK@getac.com</a>
								</p>
								<p>
									<mtag:message key="WEB.CONTACT-APAC.VISIT"/><!-- Visit Getac's --> <a href="http://en.getac.com/support/support.html" target="_blank"><!-- Support page --><mtag:message key="WEB.CONTACT-APAC.SUPPORT"/></a> 
									<mtag:message key="WEB.CONTACT-APAC.FOR_SOFTWARE_GUIDES_REGISTRATION"/>
									<!-- for Q&amp;A,
									drivers and software, manuals and user guides, service requests and product registration. -->
								</p>
							</div>
							<div class="clearfix"></div>
							<hr>
							 
							<div class="col-md-6">
								<iframe width="100%" height="260" frameborder="0" scrolling="no" marginheight="0" marginwidth="0"
									src="https://maps.google.com/maps?hl=en&client=safari&oe=UTF-8&q=Synnex+House%2FNedge+Hill+Telford+TF3+3AH,+United+Kingdom&ie=UTF8&hq=&hnear=Synnex+House,+Telford+TF3+3AH,+United+Kingdom&gl=us&t=m&z=16&vpsrc=0&iwloc=&output=embed"
									class="m-t-20"> </iframe>
							</div>
							<div class="col-md-6 p-l-20">
								<h2><mtag:message key="WEB.CONTACT_EMEA.GETAC_UK_OFFICE"/><!-- Getac UK Office --></h2>
								<p>
									<mtag:message key="WEB.CONTACT_EMEA.GETAC_CENTRE"/><!-- Getac European Service Centre --><br>
									Mitac House, Nedge Hill,<br> Telford,Shropshire, TF3 3AH, UK
								</p>
								<p>
									<a href="https://maps.google.com/maps?hl=en&client=safari&oe=UTF-8&q=Synnex+House%2FNedge+Hill+Telford+TF3+3AH,+United+Kingdom&ie=UTF8&hq=&hnear=Synnex+House,+Telford+TF3+3AH,+United+Kingdom&gl=us&t=m&z=16&vpsrc=0&iwloc=&output=embed"
										target="_blank" class="btn btn-danger"><mtag:message key="WEB.CONTACT-APAC.GET_DIRECTIONS"/><!-- Get Directions --></a>
								</p>
								<p><!-- Phone --><mtag:message key="WEB.CONTACT-APAC.PHONE"/>: +44 (0) 1952 207 222</p>
								<p>
									<!-- General Inquiries --><mtag:message key="WEB.CONTACT_EMEA.GENERAL_INQUIRIES"/>: <a href="mailto:Getac_EU@getac.com" class="text_link_gray">Getac_EU@getac.com</a>
								</p>
								<p>
									<!-- Sales --><mtag:message key="WEB.CONTACT-APAC.SALES"/>: <a href="mailto:Sales-Getac-UK@getac.com" class="text_link_gray"> Sales-Getac-UK@getac.com</a>
								</p>
								<p>
									<!-- Service --><mtag:message key="WEB.CONTACT-APAC.SERVICE"/>: <a href="mailto:GetacSupport_UK@getac.com" class="text_link_gray">GetacSupport_UK@getac.com</a>
								</p>
							</div>
							<div class="clearfix"></div>
						</div>
					</div>
				</div>
				<!-- /.row -->

			</div>
			<!-- /.container-fluid -->
			<footer class="footer text-center"><!-- Copyright &copy; Getac Inc. All rights reserved --><mtag:message key="WEB.CONTACT-APAC.COPRIGHT_RESERVED"/>. </footer>
		</div>
		<!-- /#page-wrapper -->


	</div>
	<script type="text/javascript">
		$('#liContactUs').addClass('active');
	</script>
</body>
</html>