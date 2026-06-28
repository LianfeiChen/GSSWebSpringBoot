
<%@ include file="/Header/TagHeader.jsp"%>
<html>
<%@ include file="/GUSAWeb/web/header/WebHead.jsp"%>


<body class="fix-sidebar"  >
	<%@ include file="/Header/JQueryValidationHeader.jsp"%>
	<script type="text/javascript">
		function printContent() {
			$('nav').hide();
			$('div[role="navigation"]').hide();
			$('ul[role="tablist"]').hide();
			$('ul.customtab').hide();
			$('div.bg-title').hide();
			window.print();
			$('nav').show();
			$('div[role="navigation"]').show();
			$('ul[role="tablist"]').show();
			$('ul.customtab').show();
			$('div.bg-title').show();
		}
		function initPage()
		{
			if('${m6755MyQuotesForm.method}'=='getEmailContent'){
				$('nav').hide();
				$('div[role="navigation"]').hide();
				$('ul[role="tablist"]').hide();
				$('ul.customtab').hide();
				$('div.bg-title').hide();
				$('#divPrint').hide();
			}
		}
	</script>
	<!-- Preloader -->
	<div class="preloader">
		<div class="cssload-speeding-wheel"></div>
	</div>
	<div id="wrapper">
<c:if test="${m6755MyQuotesForm.method!='getEmailContent'}">
		<%@ include file="/GUSAWeb/web/header/WebTop.jsp"%>
		<%@ include file="/GUSAWeb/web/header/WebLeftNav.jsp"%>
</c:if>
		<!-- page content -->
		<div id="page-wrapper">
			<div class="container-fluid">
			<c:if test="${m6755MyQuotesForm.method!='getEmailContent'}">
				<div class="row bg-title">
					<div class="col-lg-3 col-md-4 col-sm-4 col-xs-12">
						<h4 class="page-title"><!--My Account --><mtag:message key="WEB.M1110ADDMODIFYBRANCH.MY_ACCOUNT" /></h4>
					</div>
					<div class="col-lg-9 col-sm-8 col-md-8 col-xs-12">
						<ol class="breadcrumb">
							<li><a href="../index.html"><!-- Home--><mtag:message key="WEB.M1110ADDMODIFYBRANCH.HOME" /></a></li>
							<li class="active"><!--My Account --><mtag:message key="WEB.M1110ADDMODIFYBRANCH.MY_ACCOUNT" /></li>
						</ol>
					</div>
					<!-- /.col-lg-12 -->
				</div>
				</c:if>
				<!-- .row -->
				<div class="row">
					<div class="col-sm-12">
						<div class="white-box">
							<div id="exampleValidator" class="wizard">
								<c:if test="${m6755MyQuotesForm.method!='getEmailContent'}">
								<%@ include file="/GUSAWeb/web/pages/MyAccountInc.jsp"%>
								<div class="form-group text-right" id="divPrint">
									<button onClick="javascript:printContent();" class="btn btn-danger" type="button">
										<span><!-- Print --><mtag:message key="WEB.M3210CREATEPARTSORDERSUCCESS.PRINT" /> <i class="fa fa-print"></i></span>
									</button>
								</div>
								</c:if>
								<div class="wizard-content">
									<div class="mytext">
										<!-- Getac Product RMA Quote --><mtag:message key="WEB.M6755APPROVEQUOTESUCCESS.GETAC_PRODUCT_RMA_QUOTE" /><br><br><br>
										<b> We have received your approval of the Service Request quote : ${m6755MyQuotesForm.quoteId}
										<!-- for product service. RMA will be resumed to repair soon. -->
										<mtag:message key="WEB.M6755APPROVEQUOTESUCCESS.SERVICE_TO_SOON" /></b>
									</div>
									<c:set var="quoteInfo" value="${m6755MyQuotesForm.rmaQuoteInfo}" />
									<div>
										<br>
										<table class="table table-bordered">
											<tr>
												<td class="labelColumn"><b><mtag:message key="WEB.M6755APPROVEQUOTESUCCESS.QUOTE_INFORMATION" /><!-- RMA Quote INFORMATION --></b></td>
												<td></td>
											</tr>
											<tr>
												<td class="labelColumn"><mtag:message key="WEB.M6755APPROVEQUOTESUCCESS.QUOTE_NUMBER" /><!-- Quote Number: --></td>
												<td>${m6755MyQuotesForm.quoteId}</td>
											</tr>
											<tr>
												<td class="labelColumn"><mtag:message key="WEB.M6755APPROVEQUOTESUCCESS.RMA_NUMBER" /><!-- RMA Number: --></td>
												<td>${quoteInfo.RMA_LINE_SYS_ID}</td>
											</tr>

											<tr class="labelColumn">
												<td><!--Model --><mtag:message key="WEB.M3210CREATEPARTSCART.MODEL" /></td>
												<td>${quoteInfo.MODEL}</td>
											</tr>
											<tr>
												<td class="labelColumn"><!--Serial Number --><mtag:message key="WEB.M1801SEARCHSN.SERIAL_NUMBER" /></td>
												<td>${quoteInfo.SN}</td>
											</tr>
								 
											<tr>
												<td class="labelColumn"><mtag:message key="WEB.M6755CONFIRMQUOTES.REPORTED_PROBLEM" /> <!-- Reported Problem --></td>
												<td>${quoteInfo.REPORTED_PROBLEM}</td>
											</tr>

											<tr>
												<td class="labelColumn"><!-- Actual Problem --><mtag:message key="WEB.M6755APPROVEQUOTESUCCESS.ACTUAL_PROBLEM" /></td>
												<td>${quoteInfo.ACTUAL_SYMPTOM}</td>
											</tr>
											<!--tr>
												<td class="labelColumn"><mtag:message key="WEB.M6755APPROVEQUOTESUCCESS.RMA_QUOTE_FEE" /><-- RMA Quote Fee: ></td>
												<td>${quoteInfo.CURRENCY} ${quoteInfo.TOTAL_FEE}</td>
											</tr-->

										</table>

									</div>
								</div>
									 
							</div>

						</div>
					</div>
				</div>
				<!-- /.row -->

			</div>
			<!-- /.container-fluid -->
			<footer class="footer text-center"> <!-- Copyright &copy; Getac Inc. All rights reserved --><mtag:message key="WEB.CONTACT-APAC.COPRIGHT_RESERVED" /></footer>
		</div>
	</div>
	<script type="text/javascript">
		$('#liMyAccount').addClass('active');
		$('#liMyQuotesTab').addClass('active tab');
	</script>
</body>
</html>