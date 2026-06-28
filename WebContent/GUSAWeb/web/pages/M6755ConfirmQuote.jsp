
<%@ include file="/Header/TagHeader.jsp"%>
<html>
<%@ include file="/GUSAWeb/web/header/WebHead.jsp"%>


<body class="fix-sidebar">
	<%@ include file="/Header/JQueryValidationHeader.jsp"%>
	<script type="text/javascript">
		jQuery(document).ready(function() {
			jQuery("#m6755MyQuotesForm").validationEngine();
		});
		function quoteAction(actionMethod) {
			$('#method').val(actionMethod);
			$('#m6755MyQuotesForm').submit();
		}
		//when payment option is changed
		function changePayment(paymentOption) {
			if (paymentOption == 'PO') {
				$('#trPO').show();
			} else {
				$('#trPO').hide();
			}
		}
	</script>
	<style>
	td:nth-child(1) {  
  		width: 40%;
	}
	</style>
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
						<h4 class="page-title"><!--My Account  --><mtag:message key="WEB.M1110ADDMODIFYBRANCH.MY_ACCOUNT" /></h4>
					</div>
					<div class="col-lg-9 col-sm-8 col-md-8 col-xs-12">
						<ol class="breadcrumb">
							<li><a href="../index.html"><!--Home  --><mtag:message key="WEB.M1110ADDMODIFYBRANCH.HOME" /></a></li>
							<li class="active"><!--My Account  --><mtag:message key="WEB.M1110ADDMODIFYBRANCH.MY_ACCOUNT" /></li>
						</ol>
					</div>
					<!-- /.col-lg-12 -->
				</div>
				<!-- .row -->
				<div class="row">
					<div class="col-sm-12">
						<div class="white-box">

							<%@ include file="/GUSAWeb/web/pages/MyAccountInc.jsp"%>

							<c:set var="quoteInfo" value="${m6755MyQuotesForm.rmaQuoteInfo}" />


							<div class="tab-content">
								<div class="tab-pane active" role="tabpanel">
									<div class="clearfix"></div>
									<html:form action="/m6755MyQuotesAction.do" styleId="m6755MyQuotesForm" styleClass="form-horizontal" method="POST">
										<div class="form-group">
											<div class="col-md-12">
												<h3 class="box-title m-b-0"><!--Please confirm your RMA Quote  --><mtag:message key="WEB.M6755CONFIRMQUOTE.PLEASE_CONFIRM" /></h3>
												<h3 class="box-title text-danger"><!-- Product Information --><mtag:message key="WEB.M3340CREATEPACRMASUCCESS.PRODUCT_INFORMATION" /></h3>
												<div class="col-lg-12">
													<div class="table-responsive">
														<table class="table">
															<tbody>
																<tr>
																	<td><!--Serial Number --><mtag:message key="WEB.M1801SEARCHSN.SERIAL_NUMBER" /></td>
																	<td>${quoteInfo.SN}</td>
																</tr>
																<tr>
																	<td><!-- Model --><mtag:message key="WEB.M3210CREATEPARTSCART.MODEL" /></td>
																	<td>${quoteInfo.MODEL}</td>
																</tr>

															</tbody>
														</table>
													</div>
												</div>
											</div>
											<div class="col-md-12">
												<h3 class="box-title text-danger">  <mtag:message key="WEB.M6755CONFIRMQUOTES.PROBLEM_REPORT" /><!-- Problem Report --></h3>
												<div class="col-lg-12">
													<div class="table-responsive">
														<table class="table">
															<tbody>
																<tr>
																	<td><mtag:message key="WEB.M6755CONFIRMQUOTES.REPORTED_PROBLEM" /><!-- Reported Problem --></td>
																	<td>${quoteInfo.REPORTED_PROBLEM}</td>
																</tr>

																<tr>
																	<td><!-- Actual Problem --><mtag:message key="WEB.M6755APPROVEQUOTESUCCESS.ACTUAL_PROBLEM" /></td>
																	<td>${quoteInfo.ACTUAL_SYMPTOM}</td>
																</tr>

															</tbody>
														</table>
													</div>
												</div>
											</div>
											<div class="col-md-12">
												<h3 class="box-title text-danger"><mtag:message key="WEB.M3340CREATERRMASHIPMENT.QUOTE_FEE" /> <!-- Quote Fee --></h3>
												<div class="col-lg-12">
													<div class="table-responsive">
														<table class="table">
															<tbody>
																<tr>
																	<td><label ><mtag:message key="WEB.M6755CONFIRMQUOTES.TOTAL_AMOOUNT" /><!-- Total Amount: --></label></td>
																	<td><label >${quoteInfo.CURRENCY} ${quoteInfo.TOTAL_FEE}</label></td>
																</tr>
																<tr>
																	<td><label ><!-- Paid Amount: --><mtag:message key="WEB.M6755CONFIRMQUOTE.PAID_AMOUNT" /></label></td>
																	<td><label >${quoteInfo.CURRENCY} ${quoteInfo.PAID_AMOUNT}</label></td>
																</tr>
																<tr>
																	<td><label ><!--Amount to Pay:  --><mtag:message key="WEB.M6755CONFIRMQUOTE.AMOUNT_TO_PAY" /></label></td>
																	<td><label ><b>${quoteInfo.CURRENCY} ${quoteInfo.TOTAL_FEE- quoteInfo.PAID_AMOUNT}</b></label></td>
																</tr>
																<c:if test="${m6755MyQuotesForm.isPOCustomer=='1'}">
																	<tr>
																		<td><label class="lead"><!-- Payment Method: --><mtag:message key="WEB.M3340CREATERMACONFIRMATION.PAYMENT_METHOD" /></label></td>
																		<td >
                                                                            <input type="radio"
																			class="validate[required] radio-inline" name="paymentMethod"   value="PO"
																			onclick="changePayment(this.value)" /> <label><!-- PO --><mtag:message key="WEB.M3340CREATERMACONFIRMATION.PO" /></label></td>
																	</tr>
																	<tr id="trPO" style="display: none;">
																		<td><label class="requiredLabel"><!--PO Number:  --><mtag:message key="WEB.M3340CREATERMACONFIRMATION.PO_NUMBER:" /></label></td>
																		<td><html:text styleId="customerPo" styleClass="validate[required]" property="customerPo" /></td>
																	</tr>
																</c:if>
                                                                <c:if test="${m6755MyQuotesForm.isPOCustomer!='1'}">
                                                                    <tr>
                                                                        <td><label class="lead"><!-- Payment Method: --><mtag:message key="WEB.M3340CREATERMACONFIRMATION.PAYMENT_METHOD" /></label></td>
                                                                        <td >
                                                                            <input type="radio"
                                                                                   class="validate[required] radio-inline" name="paymentMethod"  value="BANK_TRANSFER"
                                                                                   onclick="changePayment(this.value)" /> <label><!-- Bank Transfer --><mtag:message key="WEB.M3340CREATERMACONFIRMATION.BANK_TRANSFER" /></label></td>
                                                                    </tr>
                                                                </c:if>
															</tbody>
														</table>
													</div>
												</div>
											</div>
											<div class="col-md-12">
												<h3 class="box-title text-danger"> <mtag:message key="WEB.M6755CONFIRMQUOTES.YOUR_REMARK" /></h3>
												<div class="col-lg-12">
													<html:textarea styleClass="form-control" property="customerRemark" styleId="customerRemark" />
												</div>
											</div>
											<div class="col-md-12">
												<div class="col-lg-12">
													<div class="wizard-buttons">
														<a class="wizard-back" href="javascript:return;" role="button" onclick="quoteAction('init')">
                                                            <!-- Back --><mtag:message key="WEB.M3340CREATERMAPROBLEM.BACK" /></a> &nbsp;
                                                        <input type="button" name="btnApprove" id="btnApprove" class="btn btn-danger "
															onclick="quoteAction('approveRMAQuote')" value="Approve & Pay"> &nbsp; &nbsp;
                                                        <input
															type="button" name="btnReject" id="btnReject" class="btn btn-danger "
															onclick="quoteAction('rejectRMAQuote')" value="Reject">
													</div>

												</div>

											</div>
										</div>
										<html:hidden property="quoteId" styleId="quoteId" />
										<input type="hidden" name="isPOCustomer" />
										<html:hidden property="method" styleId="method" value="payQuote" />
									</html:form>


								</div>


							</div>


						</div>
					</div>
				</div>
				<!-- /.row -->

			</div>
			<!-- /.container-fluid -->
			<footer class="footer text-center"><!-- Copyright &copy; Getac Inc. All rights reserved. --><mtag:message key="WEB.CONTACT-APAC.COPRIGHT_RESERVED" /> </footer>
		</div>
	</div>
	<script type="text/javascript">
		$('#liMyAccount').addClass('active');
		$('#liMyQuotesTab').addClass('active tab');
	</script>
</body>
</html>