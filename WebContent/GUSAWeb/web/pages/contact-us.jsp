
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
								<c:if test="${org_country=='CANADA' or org_country=='USA'}">
									<p><!-- Call --><mtag:message key="WEB.CONTACT-APAC.CALL"/>: 866-394-3822 (24/7)</p>
									<p>
										<!-- E-Mail --><mtag:message key="WEB.CONTACT-APAC.EMAIL"/>: <a href="mailto:GetacSupport_US@getac.com" class="text_link_gray">GetacSupport_US@getac.com</a>
									</p>
									<p>
										<!-- Visit Getac's --><mtag:message key="WEB.CONTACT-APAC.VISIT"/> <a href="http://us.getac.com/support/support.html" target="_blank"><!-- Support page --><mtag:message key="WEB.CONTACT-APAC.SUPPORT"/></a> 
										<mtag:message key="WEB.CONTACT-APAC.FOR_SOFTWARE_GUIDES_REGISTRATION"/>
										<!-- for Q&amp;A,
										drivers and software, manuals and user guides, service requests and product registration. -->
									</p>
								</c:if>
								<c:if test="${country_group=='EEA'}">
									<p><mtag:message key="WEB.CONTACT-APAC.CALL"/><!-- Call -->: +44 1952 207228</p>
									<p>
										<mtag:message key="WEB.CONTACT-APAC.EMAIL"/><!-- E-Mail -->:
										    <table style="text-indent: 20px;">
                                            <tr><td>Technical DACH</td><td> <a href="mailto:GetacSupport_DACH@getac.com">GetacSupport_DACH@getac.com</a></td></tr>
                                            <tr><td>Technical Iberia</td><td> <a href="mailto:GetacSupport_IB@getac.com">GetacSupport_IB@getac.com</a></td></tr>
                                            <tr><td>Technical France</td><td> <a href="mailto:GetacSupport_FR@getac.com">GetacSupport_FR@getac.com</a></td></tr>
                                            <tr><td>Technical CEE</td><td> <a href="mailto:GetacSupport_CEE@getac.com">GetacSupport_CEE@getac.com</a></td></tr>
                                            <tr><td>Technical Italy</td><td> <a href="mailto:GetacSupport_IT@getac.com">GetacSupport_IT@getac.com</a></td></tr>
                                            <tr><td>Technical UK + Nordic</td><td> <a href="mailto:GetacSupport_uk@getac.com">GetacSupport_uk@getac.com</a><br>&nbsp;</td></tr>

                                            <tr><td colspan="2">All Service support (questions about RMAs, repairs etc) <a href="mailto:GetacService_EU@getac.com">GetacService_EU@getac.com</a></td></tr>
                                            </table>

										</a>
									</p>
									<p>
										<mtag:message key="WEB.CONTACT-APAC.VISIT"/><!-- Visit Getac's --> <a href="http://en.getac.com/support/support.html" target="_blank"><!-- Support page --><mtag:message key="WEB.CONTACT-APAC.SUPPORT"/></a> 
										<mtag:message key="WEB.CONTACT-APAC.FOR_SOFTWARE_GUIDES_REGISTRATION"/>
										<!-- for Q&amp;A,
										drivers and software, manuals and user guides, service requests and product registration. -->
									</p>
								</c:if>
								<c:if test="${country_group!='EEA' and org_country!='CANADA' and org_country!='USA'}">
									<p><mtag:message key="WEB.CONTACT-APAC.CALL"/><!-- Call -->: +86-512-57327550</p>
									<p>
										<mtag:message key="WEB.CONTACT-APAC.EMAIL"/><!-- E-Mail -->: 
										<a href="mailto:GetacSupport_APAC@getac.com" class="text_link_gray">GetacSupport_APAC@getac.com</a>
									</p>
									<p>
										<mtag:message key="WEB.CONTACT-APAC.VISIT"/><!-- Visit Getac's --> 
											<a href="http://en.getac.com/support/support.html" target="_blank"><!-- Support page --><mtag:message key="WEB.CONTACT-APAC.SUPPORT"/></a> 
										<mtag:message key="WEB.CONTACT-APAC.FOR_SOFTWARE_GUIDES_REGISTRATION"/>
									</p>
								</c:if>
							</div>
							<div class="clearfix"></div>
							<hr>
							
							<c:if test="${org_country=='CANADA' or org_country=='USA'}">
							<div class="col-md-6">
								<iframe width="100%" height="260" seamless="seamless" style="border:0;"
									src="https://www.google.com/maps/embed?pb=!1m18!1m12!1m3!1d3320.5042833481393!2d-117.7694584847949!3d33.67000428071154!2m3!1f0!2f0!3f0!3m2!1i1024!2i768!4f13.1!3m3!1m2!1s0x80dcdd6b5db3fcfd%3A0x17b70cb7d7969629!2s15495+Sand+Canyon+Ave%2C+Irvine%2C+CA+92618!5e0!3m2!1sen!2sus!4v1524588904095"
									class="m-t-20"> </iframe>
							</div>
							<div class="col-md-6 p-l-20">
								<h2>North American Headquarters</h2>
								<p>
									Getac USA<br>15495 Sand Canyon Rd., Suite 350<br>Irvine, CA 92618 USA
								</p>
								<p>
									<a
										href="https://www.google.com/maps/embed?pb=!1m18!1m12!1m3!1d3320.5042833481393!2d-117.7694584847949!3d33.67000428071154!2m3!1f0!2f0!3f0!3m2!1i1024!2i768!4f13.1!3m3!1m2!1s0x80dcdd6b5db3fcfd%3A0x17b70cb7d7969629!2s15495+Sand+Canyon+Ave%2C+Irvine%2C+CA+92618!5e0!3m2!1sen!2sus!4v1524588904095"
										target="_blank" class="btn btn-danger"><mtag:message key="WEB.CONTACT-APAC.GET_DIRECTIONS"/><!-- Get Directions --></a>
								</p>
								<p><mtag:message key="WEB.CONTACT-APAC.PHONE"/><!-- Phone -->: 949-681-2900</p>
								<p>
									<mtag:message key="WEB.CONTACT_EMEA.GENERAL_INQUIRIES"/><!-- General Inquiries -->: <a href="mailto:Getac_US@getac.com" class="text_link_gray">Getac_US@getac.com</a>
								</p>
								<p>
									<mtag:message key="WEB.CONTACT-APAC.SALES"/><!-- Sales -->: <a href="mailto:GetacSales_US@getac.com" class="text_link_gray">GetacSales_US@getac.com</a>
								</p>
								<p>
									<mtag:message key="WEB.CONTACT-APAC.SERVICE"/><!-- Service -->: <a href="mailto:GetacSupport_US@getac.com" class="text_link_gray">GetacSupport_US@getac.com</a>
								</p>
							</div>
							</c:if>
							<c:if test="${country_group=='EEA'}">
								<div class="col-md-6">
								<iframe width="100%" height="260"  seamless="seamless" style="border:0;"
									src="https://www.google.com/maps/embed?origin=mfe&pb=!1m4!2m1!1sGetac+UK+Ltd/Stafford+Park+12+Telford+TF3+3BJ,+United+Kingdom!5e0!6i16!3m1!1sen!5m1!1sen"
									class="m-t-20"> </iframe>
								</div>
								<div class="col-md-6 p-l-20">
									<h2>Getac UK</h2>
									<p>
										Getac UK Ltd<br>Getac House, Stafford Park 12<br>Telford, TF3 3BJ, UK
									</p>
									<p>
										<a
											href="https://www.google.com/maps/embed?origin=mfe&pb=!1m4!2m1!1sGetac+UK+Ltd/Stafford+Park+12+Telford+TF3+3BJ,+United+Kingdom!5e0!6i16!3m1!1sen!5m1!1sen"
											target="_blank" class="btn btn-danger"><mtag:message key="WEB.CONTACT-APAC.GET_DIRECTIONS"/><!-- Get Directions --></a>
									</p>
									<p><mtag:message key="WEB.CONTACT-APAC.PHONE"/><!-- Phone -->: +44 1952 2070228</p>
								</div>
							</c:if>
							<c:if test="${country_group!='EEA' and org_country!='CANADA' and org_country!='USA'}">
								<div class="col-md-6">
		 
								</div>
								<div class="col-md-6 p-l-20">
									<h2>Getac China</h2>
									<p>
										Jiagongqu Building, No.300 1st Avenue,<br>
										Jiagongqu Dist. Kunshan, Jiangsu, China<br>
										(Export Processing Zone)<br>
									</p>
									<p>
										 
									</p>
									<p><mtag:message key="WEB.CONTACT-APAC.PHONE"/><!-- Phone -->: +86-512-57327550</p>
									<p>
										<mtag:message key="WEB.CONTACT-APAC.EMAIL"/><!-- Mail -->: 
											<a href="mailto:GetacSupport_APAC@getac.com" class="text_link_gray">GetacSupport_APAC@getac.com</a>
									</p>
								</div>
							</c:if>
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