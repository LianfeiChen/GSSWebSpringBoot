<%@ include file="/Header/TagHeader.jsp"%>
<html>
<%@ include file="/GUSAWeb/web/header/WebHead.jsp"%>

<body class="fix-sidebar">
	<%@ include file="/Header/JQueryValidationHeader.jsp"%>
	<script type="text/javascript">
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
						<h4 class="page-title">
							<mtag:message key="WEB.M1801SEARCHSN.CREATE_MRA" />
						</h4>
					</div>
					<div class="col-lg-9 col-sm-8 col-md-8 col-xs-12">
						<ol class="breadcrumb">
							<li><a href="../index.html"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.HOME"/></a></li>
							<li class="active">	<mtag:message key="WEB.M1801SEARCHSN.CREATE_MRA" />
</li>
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

								<form:form action="${ctx}/m3342CreateVWRMAAction" id="m3342CreateVWRMAForm" cssClass="form-horizontal"
									method="post" modelAttribute="m3342CreateVWRMAForm">
									<div class="wizard-content" id="divPrint">
										<div class="wizard-pane active" role="tabpanel">

											<div class="form-group">
												<div class="col-md-12">
													<h3 class="box-title m-b-0">
														<mtag:message key="WEB.QUOTE"/> <label class="lead"> ${m3342CreateVWRMAForm.preRMAQuoteId}</label> <mtag:message key="WEB.M3340CREATEQUOTERESULT.QUOTE"/>
													</h3>
													<div>
														<mtag:message key="WEB.M3344CREATEAESRMASUCCESS.DEAR_CUSTOMER"/>,<br />
														<br /> <mtag:message key="WEB.QUOTE_SAVE_SUCCESSFULLY"/> <br /> 
														<mtag:message key="WEB.CONTINUE_RMA"/><br />
														<mtag:message key="WEB.PAY_THE_QYOTE"/><br>
													</div>
													<div>
														<br>
														<table class="table table-bordered">
															<tr>
																<td><b><mtag:message key="WEB.M6755APPROVEQUOTESUCCESS.QUOTE_INFORMATION"/></b></td>
																<td></td>
															</tr>
															<tr>
																<td><mtag:message key="WEB.M6755APPROVEQUOTESUCCESS.QUOTE_NUMBER"/>:</td>
																<td>${m3342CreateVWRMAForm.preRMAQuoteId}</td>
															</tr>
															<tr>
																<td><mtag:message key="WEB.M1801SEARCHSN.SERIAL_NUMBER"/>:</td>
																<td>${m3342CreateVWRMAForm.sn}</td>
															</tr>
															<tr>
																<td><mtag:message key="WEB.RMA_PROBLEM"/>:</td>
																<td>${m3342CreateVWRMAForm.problemDescription}</td>
															</tr>
															<tr>
																<td><mtag:message key="WEB.M6755APPROVEQUOTESUCCESS.RMA_QUOTE_FEE"/>:</td>
																<td>${m3342CreateVWRMAForm.totalFee}</td>
															</tr>
														</table>

													</div>
													<div style="text-align: center;">
														<input type="button" class="btn waves-effect waves-light btn-danger btn-custom collapseble" value='<mtag:message key="WEB.PRINT"/>' 
														onclick="window.open('/MSS/m6215PreRMAQuoteAction.do?method=printListQuote&quoteNo=${m3342CreateVWRMAForm.preRMAQuoteId}')"/>&nbsp;&nbsp;
														<input type="submit" class="btn waves-effect waves-light btn-danger btn-custom collapseble" value='<mtag:message key="WEB.CONTINE_SERVICE_REQUEST"/>' />
													</div>
													<br>
													<div><mtag:message key="WEB.M3340CREATEQUOTERESULT.CONTACT"/> ${gro_service_contact} <mtag:message key="WEB.M3340CREATEQUOTERESULT.QUESTION"/>  
														</div>
												</div>
											</div>

										</div>
										<form:hidden path="method" id="method" value="layoutConfirmation" />
										<form:hidden path="formEncode" id="formEncode"   />
									</div>
								</form:form>
							</div>

						</div>
					</div>
				</div>
				<!-- /.row -->

			</div>
			<!-- /.container-fluid -->
			<footer class="footer text-center"><mtag:message key="WEB.M3340CREATERMAADDRESS.COPYRIGHT"/>  &copy; <mtag:message key="WEB.M3340CREATERMACONFIRMATION.GETAC_INC"/> </footer>
		</div>
	</div>
	<script type="text/javascript">
		$('#liCreateRMA').addClass('active');
		$('#liEnterSNTab').addClass('done');
		$('#liProblemTab').addClass('done');
		$('#liAddressTab').addClass('done');
		$('#liShipTab').addClass('done');
		$('#liConfirmTab').addClass('done');
		$('#liPrintTab').addClass('current');
	</script>
</body>
</html>