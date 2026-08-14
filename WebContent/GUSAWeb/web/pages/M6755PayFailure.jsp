
<%@ include file="/Header/TagHeader.jsp"%>
<html>
<%@ include file="/GUSAWeb/web/header/WebHead.jsp"%>


<body class="fix-sidebar">
	<%@ include file="/Header/JQueryValidationHeader.jsp"%>
	<script type="text/javascript">
	function gotoPrevPage(){
		 
		$('#method').val('enterRMAQuote');
		$('#m6755MyQuotesForm')[0].submit();
	}

	</script>
	<!-- Preloader -->
	<div class="preloader">
		<div class="cssload-speeding-wheel"></div>
	</div>
	<div id="wrapper">

		<%@ include file="/GUSAWeb/web/header/WebTop.jsp"%>
		<%@ include file="/GUSAWeb/web/header/WebLeftNav.jsp"%>

		<!-- page content -->
		<div id="page-wrapper">
			<div class="container-fluid">
				<div class="row bg-title">
					<div class="col-lg-3 col-md-4 col-sm-4 col-xs-12">
						<h4 class="page-title"><!-- My Account --><mtag:message key="WEB.M1110ADDMODIFYBRANCH.MY_ACCOUNT" /></h4>
					</div>
					<div class="col-lg-9 col-sm-8 col-md-8 col-xs-12">
						<ol class="breadcrumb">
							<li><a href="../index.html"><!-- Home --><mtag:message key="WEB.M1110ADDMODIFYBRANCH.HOME" /></a></li>
							<li class="active"><!-- My Account --><mtag:message key="WEB.M1110ADDMODIFYBRANCH.MY_ACCOUNT" /></li>
						</ol>
					</div>
					<!-- /.col-lg-12 -->
				</div>
				<!-- .row -->
				<div class="row">
					<div class="col-sm-12">
						<div class="white-box">
							<div id="exampleValidator" class="wizard">
								<%@ include file="/GUSAWeb/web/pages/MyAccountInc.jsp"%>
								<form:form action="${ctx}/m6755MyQuotesAction" id="m6755MyQuotesForm" cssClass="form-horizontal" method="post" modelAttribute="m6755MyQuotesForm">
									<div class="wizard-content" >
										<div class="wizard-pane active" role="tabpanel">
											<div class="text-center font_orange">
												<h3><!-- Failed to Pay Quote! --><mtag:message key="WEB.M6755PAYFAILURE.FAILED_TO_PAY_QUOTE" /></h3>
											</div>
											<div>${m6755MyQuotesForm.message}</div>

											<div class="wizard-buttons">
												<a class="wizard-back" href="javascript:return;" role="button" onclick="gotoPrevPage()"><!-- Back --><mtag:message key="WEB.M3340CREATERMAPROBLEM.BACK" /></a> 
											</div>
										</div>
									</div>
									<form:hidden path="method" id="method" value="enterRMAQuote" />
									<form:hidden path="quoteId" id="quoteId"   />
								</form:form>
							</div>

						</div>
					</div>
				</div>
				<!-- /.row -->

			</div>
			<!-- /.container-fluid -->
			<footer class="footer text-center">Copyright &copy; Getac Inc. All rights reserved.<!--Copyright &copy; Getac Inc. All rights reserved.  --><mtag:message key="WEB.CONTACT-APAC.COPRIGHT_RESERVED" /> </footer>
		</div>
	</div>
	<script type="text/javascript">
		$('#liMyAccount').addClass('active');
		$('#liMyQuotesTab').addClass('active tab');
	</script>
</body>
</html>