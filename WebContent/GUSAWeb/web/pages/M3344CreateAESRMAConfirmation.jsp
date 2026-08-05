
<%@ include file="/Header/TagHeader.jsp"%>
<html>
<c:if test="${isVideo=='true'}">
<%@ include file="/Video/header/WebHead.jsp"%>
</c:if>

<c:if test="${is_KA!='Y' and isVideo!='true'}">
<%@ include file="/GUSAWeb/web/header/WebHead.jsp"%>
</c:if>

<body class="fix-sidebar">
	<%@ include file="/Header/JQueryValidationHeader.jsp"%>
	<script type="text/javascript">
		//init validator
		jQuery(document).ready(function() {
			jQuery("#m3344CreateAESRMAForm").validationEngine();
			$('#method').val("finishRMA");

		});
		function updateButtonStatus(isChecked) {
			$('#btnFinish').prop('disabled', !isChecked);
		}

		function gotoPrevPage() {

			$('#method').val('layoutAddress');
			$('#m3344CreateAESRMAForm')[0].submit();
		}
	</script>
    <style type="text/css">
		a{
			text-decoration: underline;
		}
	</style>
	<!-- Preloader -->
	<div class="preloader">
		<div class="cssload-speeding-wheel"></div>
	</div>
	<div id="wrapper">

<c:if test="${isVideo=='true'}">
		<%@ include file="/Video/header/WebTop.jsp"%>
		<%@ include file="/Video/header/WebLeftNav.jsp"%>
</c:if>
<c:if test="${is_KA!='Y' and isVideo!='true'}">
		<%@ include file="/GUSAWeb/web/header/WebTop.jsp"%>
		<%@ include file="/GUSAWeb/web/header/WebLeftNav.jsp"%>
</c:if>
		<!-- page content -->
		<div id="page-wrapper">
			<div class="container-fluid">
				<div class="row bg-title">
					<div class="col-lg-3 col-md-4 col-sm-4 col-xs-12">
						<h4 class="page-title"><mtag:message key="WEB.M3344CREATEAESRMAADDRESS.CREATE" /></h4>
					</div>
					<div class="col-lg-9 col-sm-8 col-md-8 col-xs-12">
						<ol class="breadcrumb">
							<li><a href="../index.html"><!--Home --><mtag:message key="WEB.M1110ADDMODIFYBRANCH.HOME" /></a></li>
							<li class="active"><!--Create Getac Video RMA --><mtag:message key="WEB.M3344CREATEAESRMAADDRESS.CREATE" /></li>
						</ol>
					</div>
					<!-- /.col-lg-12 -->
				</div>
				<!-- .row -->
				<div class="row">
					<div class="col-sm-12">
						<div class="white-box">
							<div id="exampleValidator" class="wizard">

								<form:form action="${ctx}/m3344CreateAESRMAAction" id="m3344CreateAESRMAForm" cssClass="form-horizontal"
									method="post" modelAttribute="m3344CreateAESRMAForm">
									<div class="wizard-content">
										<div class="wizard-pane active" role="tabpanel">

											<div class="form-group">
												<div class="col-md-12">
													<h3 class="box-title m-b-0"><mtag:message key="WEB.M3340CREATERMACONFIRMATION.HOME" /></h3>
													<h3 class="box-title text-danger"><!-- Step 1: Product Information--><mtag:message key="WEB.M3340CREATERMACONFIRMATION.STEP1" /></h3>
													<div class="col-lg-12">
														<div class="table-responsive">
															<table class="table">
																<tbody>
																	<tr>
																		<td class="col-lg-4"><mtag:message key="WEB.M1801SEARCHSN.SERIAL_NUMBER" /></td>
																		<td>${m3344CreateAESRMAForm.sn}</td>
																	</tr>
																	<tr>
																		<td><mtag:message key="WEB.M3344CREATEAESRMACONFIRMATION.ITEM" /> </td>
																		<td>${m3344CreateAESRMAForm.itemName}</td>
																	</tr>
																	<tr>
																		<td><mtag:message key="WEB.M3340CREATERRMAPROBLEM.PROBLEM" /></td>
																		<td>${m3344CreateAESRMAForm.problemNotes}</td>
																	</tr>
																	<c:if test="${m3344CreateAESRMAForm.warrantyId=='1'}">
																	<tr>
																		<td>Warranty</td>
																		<td>${m3344CreateAESRMAForm.warranty}</td>
																	</tr>
																	<tr>
																		<td>Price</td>
																		<td>${m3344CreateAESRMAForm.totalPrice}</td>
																	</tr>
																	</c:if>
																</tbody>
															</table>
														</div>
													</div>
												</div>
												<div class="col-md-12">
													<h3 class="box-title text-danger"><mtag:message key="WEB.M3340CREATERRMASHIPMENT.SHIPPING_INFORMATION" /></h3>
													<div class="col-lg-12">
														<div class="table-responsive">
															<table class="table">
																<tbody>
																	<tr>
																		<td class="col-lg-4"><mtag:message key="WEB.M3210CREATEPARTSORDERCONFIRMATION.CONTACT_NAME" /></td>
																		<td>${m3344CreateAESRMAForm.contactName}</td>
																	</tr>
																	<tr>
																		<td><mtag:message key="WEB.M3210CREATEPARTSORDERCONFIRMATION.CONTACT_PHONE" /></td>
																		<td>${m3344CreateAESRMAForm.phone}</td>
																	</tr>
																	<tr>
																		<td><mtag:message key="WEB.M3210CREATEPARTSORDERCONFIRMATION.CONTACT_EMAIL" /></td>
																		<td>${m3344CreateAESRMAForm.email}</td>
																	</tr>
																	<tr>
																		<td><mtag:message key="WEB.M1190GUSAUSERADDRESS.COMPANY_NAME" /></td>
																		<td>${m3344CreateAESRMAForm.companyName}</td>
																	</tr>
																	<tr>
																		<td><mtag:message key="WEB.M1190GUSAUSERADDRESS.COUNTRY" /></td>
																		<td>${m3344CreateAESRMAForm.country}</td>
																	</tr>
																	<tr>
																		<td><mtag:message key="WEB.M1190GUSAUSERADDRESS.ADDRESS_1" /></td>
																		<td>${m3344CreateAESRMAForm.address1}</td>
																	</tr>
																	<tr>
																		<td><mtag:message key="WEB.M1110ADDMODIFYBRANCH.ADDRESS_2" /></td>
																		<td>${m3344CreateAESRMAForm.address2}</td>
																	</tr>
																	<tr>
																		<td><mtag:message key="WEB.M1190GUSAUSERADDRESS.CITY" /></td>
																		<td>${m3344CreateAESRMAForm.city}</td>
																	</tr>
																	<tr>
																		<td><mtag:message key="WEB.M1190GUSAUSERADDRESS.STATE/PROVINCE" /></td>
																		<td>${m3344CreateAESRMAForm.stateName}</td>
																	</tr>
																	<tr>
																		<td><mtag:message key="WEB.M3210CREATEPARTSORDERCONFIRMATION.POSTAL_CODE" /></td>
																		<td>${m3344CreateAESRMAForm.postalcode}</td>
																	</tr>

																</tbody>
															</table>
														</div>
													</div>
												</div>
												<div class="col-md-12">
													<h3 class="box-title text-danger"><mtag:message key="WEB.M3344CREATEAESRMACONFIRMATION.STEP_3_CONFIRM_RMA" /></h3>
													<div class="col-lg-12">
														<p> <mtag:message key="WEB.M3344CREATEAESRMACONFIRMATION.PLEASE_READ" /></p>
														<div class="checkbox checkbox-info">
															<input id="checkbox6" type="checkbox" onclick="updateButtonStatus(this.checked)" /> <label
																for="checkbox6"><mtag:message key="WEB.M3344CREATEAESRMACONFIRMATION.HAVE_SERVICE" /></label>
														</div>
														<div class="wizard-buttons">
															<a class="wizard-back" href="javascript:return;" role="button" onclick="gotoPrevPage()"><!--Back -->
																<mtag:message key="WEB.M3340CREATERMAPROBLEM.BACK" /></a> &nbsp;
															<button type="submit" name="btnFinish" id="btnFinish" class="btn btn-danger " disabled="disabled">
																<c:if test="${empty m3344CreateAESRMAForm.totalPrice}">
																	<mtag:message key="WEB.SAVE_AND_FINISH" />
																</c:if>
																<c:if test="${not empty m3344CreateAESRMAForm.totalPrice}">
																	<mtag:message key="WEB.PAY_FEE_FINISH" />
																</c:if>
															</button>
														</div>

													</div>

												</div>
											</div>
										</div>


									</div>
									<form:hidden path="method" id="method" />
									<form:hidden path="formEncode" id="formEncode" />
								</form:form>
							</div>

						</div>
					</div>
				</div>
				<!-- /.row -->

			</div>
			<!-- /.container-fluid -->
			<footer class="footer text-center"><mtag:message key="WEB.CONTACT-APAC.COPRIGHT_RESERVED" /> </footer>
		</div>
	</div>
	<script type="text/javascript">
		$('#liVeretos').addClass('active');
	</script>
</body>
</html>
