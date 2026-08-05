
<%@ include file="/Header/TagHeader.jsp"%>
<html>
<c:if test="${is_KA=='Y'}">
<%@ include file="/GUSAWeb/web/kasp_header/kasp_WebHead.jsp"%>
</c:if>
<c:if test="${is_KA!='Y'}">
<%@ include file="/GUSAWeb/web/header/WebHead.jsp"%>
</c:if>

<body class="fix-sidebar">
	<%@ include file="/Header/JQueryValidationHeader.jsp"%>
	<script type="text/javascript">
	</script>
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
		<!-- page content -->
		<div id="page-wrapper">
			<div class="container-fluid">
				<div class="row bg-title">
					<div class="col-lg-3 col-md-4 col-sm-4 col-xs-12">
						<h4 class="page-title">
							<c:if test="${m3340CreateRMAForm.funcId!='M3341'}">
									<mtag:message key="WEB.M1801SEARCHSN.CREATE_MRA" />
							</c:if>
							<c:if test="${m3340CreateRMAForm.funcId=='M3341'}">
								<mtag:message key="WEB.TOP.CREATE_UPGRADE" />
							</c:if>
						<%-- ${m3340CreateRMAForm.funcId!='M3341'?'RMA':'Upgrade'} --%></h4>
					</div>
					<div class="col-lg-9 col-sm-8 col-md-8 col-xs-12">
						<ol class="breadcrumb">
							<li><a href="../index.html"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.HOME"/><!-- Home--></a></li>
							<li class="active">
								<c:if test="${m3340CreateRMAForm.funcId!='M3341'}">
										<mtag:message key="WEB.M1801SEARCHSN.CREATE_MRA" />
								</c:if>
								<c:if test="${m3340CreateRMAForm.funcId=='M3341'}">
									<mtag:message key="WEB.TOP.CREATE_UPGRADE" />
								</c:if>
							<%-- ${m3340CreateRMAForm.funcId!='M3341'?'RMA':'Upgrade'} --%></li>
						</ol>
					</div>
					<!-- /.col-lg-12 -->
				</div>
				<!-- .row -->
				<div class="row">
					<div class="col-sm-12">
						<div class="white-box">
							<div id="exampleValidator" class="wizard">
								<%@ include file="/GUSAWeb/web/pages/M3340CreateRMAInc.jsp"%>

								<form:form action="${ctx}/m3340CreateRMAAction" id="m3340CreateRMAForm" class="form-horizontal" modelAttribute="m3340CreateRMAForm"
									method="post">
									<div class="wizard-content" id="divPrint">
										<div class="wizard-pane active" role="tabpanel">

											<div class="form-group">
												<div class="col-md-12">
													<h3 class="box-title m-b-0">
														<mtag:message key="WEB.QUOTE"/><!-- Quote --><label class="lead"> ${m3340CreateRMAForm.preRMAQuoteId}</label> <mtag:message key="WEB.M3340CREATEQUOTERESULT.QUOTE"/><!--has been saved!-->
													</h3>
													<div>
														<mtag:message key="WEB.M3344CREATEAESRMASUCCESS.DEAR_CUSTOMER"/><!--Dear Customer-->,<br />
														<br /> <mtag:message key="WEB.QUOTE_SAVE_SUCCESSFULLY"/><!-- Your Quote has been saved successfully. --> <br /> 
														<mtag:message key="WEB.CONTINUE_RMA"/><!-- If you want to continue the RMA now, click the bellow button "Continue RMA". --><br />
														<mtag:message key="WEB.PAY_THE_QYOTE"/><!-- If you want to continue the RMA later, please click the menu "My Quotes" and click the button "Pay the quote". --><br>
													</div>
													<div>
														<br>
														<table class="table table-bordered">
															<tr>
																<td><b><mtag:message key="WEB.M6755APPROVEQUOTESUCCESS.QUOTE_INFORMATION"/><!-- QUOTE INFORMATION --></b></td>
																<td></td>
															</tr>
															<tr>
																<td><mtag:message key="WEB.M6755APPROVEQUOTESUCCESS.QUOTE_NUMBER"/><!-- Quote Number -->:</td>
																<td>${m3340CreateRMAForm.preRMAQuoteId}</td>
															</tr>
															<tr>
																<td><mtag:message key="WEB.M1801SEARCHSN.SERIAL_NUMBER"/><!--Serial Number-->:</td>
																<td>${m3340CreateRMAForm.sn}</td>
															</tr>
															<tr>
																<td><mtag:message key="WEB.RMA_PROBLEM"/><!-- RMA Problem -->:</td>
																<td>${m3340CreateRMAForm.problemDescription}</td>
															</tr>
															<tr>
																<td><mtag:message key="WEB.M6755APPROVEQUOTESUCCESS.RMA_QUOTE_FEE"/><!-- RMA Quote Fee -->:</td>
																<td>${m3340CreateRMAForm.totalFee}</td>
															</tr>
														</table>

													</div>
													<div style="text-align: center;">
														<input type="button" class="btn waves-effect waves-light btn-danger btn-custom collapseble" value='<mtag:message key="WEB.PRINT"/> <mtag:message key="WEB.Quota.Quote"/>'
														onclick="window.open('/MSS/m6215PreRMAQuoteAction.do?method=printListQuote&quoteNo=${m3340CreateRMAForm.preRMAQuoteId}')"/>&nbsp;&nbsp;
														<input type="button" class="btn waves-effect waves-light btn-danger btn-custom collapseble" value='<mtag:message key="WEB.PRINT"/> <mtag:message key="WEB.M3340CREATEPACRMASUCCESS.PROFORMA_INVOICE"/>'
															   onclick="window.open('/MSS/m6220RMAQuoteAction.do?method=printPDFPreRMAPIReport&quotationSysId=${m3340CreateRMAForm.preRMAQuoteId}')"/>&nbsp;&nbsp;
														<input type="submit" class="btn waves-effect waves-light btn-danger btn-custom collapseble" value='<mtag:message key="WEB.CONTINE_SERVICE_REQUEST"/>' />
													</div>
													<br>
													<div><mtag:message key="WEB.M3340CREATEQUOTERESULT.CONTACT"/> ${gro_service_contact} <mtag:message key="WEB.M3340CREATEQUOTERESULT.QUESTION"/><!--Please contact the Getac helpdesk at  if you have any questions regarding this process.-->  
														</div>
												</div>
											</div>

										</div>
										<form:hidden path="funcId" id="funcId" />
										<form:hidden path="method" id="method" />
										<form:hidden path="formEncode" id="formEncode" />
									</div>
								</form:form>
							</div>

						</div>
					</div>
				</div>
				<!-- /.row -->

			</div>
			<!-- /.container-fluid -->
			<footer class="footer text-center"><mtag:message key="WEB.M3340CREATERMAADDRESS.COPYRIGHT"/> <!--Copyright--> &copy; <mtag:message key="WEB.M3340CREATERMACONFIRMATION.GETAC_INC"/><!--Getac Inc. All rights reserved.--> </footer>
		</div>
	</div>
	<script type="text/javascript">
		if(!$('#method').val()) {
			$('#method').val('layoutConfirmation');
		}
		$('#liCreate${m3340CreateRMAForm.funcId!="M3341"?"RMA":"Upgrade"}').addClass('active');
		$('#liEnterSNTab').addClass('done');
		$('#liProblemTab').addClass('done');
		$('#liAddressTab').addClass('done');
		$('#liShipTab').addClass('done');
		$('#liConfirmTab').addClass('done');
		$('#liPrintTab').addClass('current');
	</script>
</body>
</html>