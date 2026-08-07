<%@ include file="/Header/TagHeader.jsp"%>
<html>
<%@ include file="/GUSAWeb/web/header/WebHead.jsp"%>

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
						<h4 class="page-title"><!--Create Getac Video RMA --><mtag:message key="WEB.M3344CREATEAESRMAADDRESS.CREATE" /></h4>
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

								<form:form action="${ctx}/m3346CreateVideoSwapRMAAction.do" id="m3344CreateAESRMAForm" cssClass="form-horizontal"
									method="post" modelAttribute="m3344CreateAESRMAForm">
									<div class="wizard-content">
										<div class="wizard-pane active" role="tabpanel">

											<div class="form-group">
												<div class="col-md-12">
													<h3 class="box-title m-b-0"><!--Please confirm your service request --><mtag:message key="WEB.M3340CREATERMACONFIRMATION.HOME" /></h3>
													<h3 class="box-title text-danger"><!-- Step 1: Product Information--><mtag:message key="WEB.M3340CREATERMACONFIRMATION.STEP1" /></h3>
													<div class="col-lg-12">
														<div class="table-responsive">
															<table class="table">
																<tbody>
																	<tr>
																		<td class="col-lg-4"><!--Serial Number --><mtag:message key="WEB.M1801SEARCHSN.SERIAL_NUMBER" /></td>
																		<td>${m3344CreateAESRMAForm.sn}</td>
																	</tr>
																	<tr>
																		<td><mtag:message key="WEB.M3344CREATEAESRMACONFIRMATION.ITEM" /><!-- Item --> </td>
																		<td>${m3344CreateAESRMAForm.itemName}</td>
																	</tr>
																	<tr>
																		<td><mtag:message key="WEB.M3340CREATERRMAPROBLEM.PROBLEM" /><!-- Problem --></td>
																		<td>${m3344CreateAESRMAForm.problemNotes}</td>
																	</tr>
																</tbody>
															</table>
														</div>
													</div>
												</div>
												<div class="col-md-12">
													<h3 class="box-title text-danger"><mtag:message key="WEB.M3340CREATERRMASHIPMENT.SHIPPING_INFORMATION" /><!-- Step 2: Shipping Address Information --></h3>
													<div class="col-lg-12">
														<div class="table-responsive">
															<table class="table">
																<tbody>
																	<tr>
																		<td class="col-lg-4"><!--Contact Name --><mtag:message key="WEB.M3210CREATEPARTSORDERCONFIRMATION.CONTACT_NAME" /></td>
																		<td>${m3344CreateAESRMAForm.contactName}</td>
																	</tr>
																	<tr>
																		<td><!-- Contact Phone--><mtag:message key="WEB.M3210CREATEPARTSORDERCONFIRMATION.CONTACT_PHONE" /></td>
																		<td>${m3344CreateAESRMAForm.phone}</td>
																	</tr>
																	<tr>
																		<td><!-- Contact Email--><mtag:message key="WEB.M3210CREATEPARTSORDERCONFIRMATION.CONTACT_EMAIL" /></td>
																		<td>${m3344CreateAESRMAForm.email}</td>
																	</tr>
																	<tr>
																		<td><!--Company Name --><mtag:message key="WEB.M1190GUSAUSERADDRESS.COMPANY_NAME" /></td>
																		<td>${m3344CreateAESRMAForm.companyName}</td>
																	</tr>
																	<tr>
																		<td><!-- Country--><mtag:message key="WEB.M1190GUSAUSERADDRESS.COUNTRY" /></td>
																		<td>${m3344CreateAESRMAForm.country}</td>
																	</tr>
																	<tr>
																		<td><!-- Address1--><mtag:message key="WEB.M1190GUSAUSERADDRESS.ADDRESS_1" /></td>
																		<td>${m3344CreateAESRMAForm.address1}</td>
																	</tr>
																	<tr>
																		<td><!--Address2 --><mtag:message key="WEB.M1110ADDMODIFYBRANCH.ADDRESS_2" /></td>
																		<td>${m3344CreateAESRMAForm.address2}</td>
																	</tr>
																	<tr>
																		<td><!--City --><mtag:message key="WEB.M1190GUSAUSERADDRESS.CITY" /></td>
																		<td>${m3344CreateAESRMAForm.city}</td>
																	</tr>
																	<tr>
																		<td><!--State/Province --><mtag:message key="WEB.M1190GUSAUSERADDRESS.STATE/PROVINCE" /></td>
																		<td>${m3344CreateAESRMAForm.stateName}</td>
																	</tr>
																	<tr>
																		<td><!--Postal code --><mtag:message key="WEB.M3210CREATEPARTSORDERCONFIRMATION.POSTAL_CODE" /></td>
																		<td>${m3344CreateAESRMAForm.postalcode}</td>
																	</tr>

																</tbody>
															</table>
														</div>
													</div>
												</div>
												<div class="col-md-12">
													<h3 class="box-title text-danger"><mtag:message key="WEB.M3344CREATEAESRMACONFIRMATION.STEP_3_CONFIRM_RMA" /><!-- Step 3: Confirm RMA --></h3>
													<div class="col-lg-12">
														<p><!--Please read and accept the Getac Terms and Conditions of Service: Repaired Product still under
															Getac Limited warranty will be shipped at no cost to Customer. Repairing Customer's Product may require
															the technician to re-image Customer's hard drive. Customer will back up his important information before
															sending the Product to Getac Repair Center. Getac Repair Center has the right to re-image Customer HDD if
															necessary during repair. Customer will back up his personal data before sending the Product to Getac
															Repair Center. --><mtag:message key="WEB.M3344CREATEAESRMACONFIRMATION.PLEASE_READ" /></p>
														<div class="checkbox checkbox-info">
															<input id="checkbox6" type="checkbox" onclick="updateButtonStatus(this.checked)" /> <label
																for="checkbox6"><!--I have read and accept the Getac Terms and Conditions of Service. --><mtag:message key="WEB.M3210CREATEPARTSORDERCONFIRMATION.HAVE_SERVICE" /></label>
														</div>
														<div class="wizard-buttons">
															<a class="wizard-back" href="javascript:return;" role="button" onclick="gotoPrevPage()"><!--Back --><mtag:message key="WEB.M3340CREATERMAPROBLEM.BACK" /></a> &nbsp; <input
																type="submit" name="btnFinish" id="btnFinish" class="btn btn-danger " disabled="disabled"
																value="Create Service Request">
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
			<footer class="footer text-center"><!--Copyright &copy; Getac Inc. All rights reserved. --><mtag:message key="WEB.CONTACT-APAC.COPRIGHT_RESERVED" /> </footer>
		</div>
	</div>
	<script type="text/javascript">
		$('#liVeretos').addClass('active');
	</script>
</body>
</html>