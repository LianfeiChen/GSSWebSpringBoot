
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
		//init validator
		jQuery(document).ready(function() {
			jQuery("#m3340CreateRMAForm").validationEngine();
			if(!$('#method').val()) {
				$('#method').val('finishRMA');
			}
			$("#m3340CreateRMAForm").bind("jqv.form.result", function(event, errorFound) {
				if (!errorFound) {
					disableAllButtons();
				}
			});

		});
		function updateButtonStatus(isChecked) {
			$('#btnFinish').prop('disabled', !isChecked);
		}
		function gotoPrevPage() {

			$('#method').val('layoutShipment');
			$("#m3340CreateRMAForm").attr('enctype', 'application/x-www-form-urlencoded');
			$('#poFile').remove();
			$('#m3340CreateRMAForm')[0].submit();
		}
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
					<div class="col-lg-6 col-md-4 col-sm-4 col-xs-12">
						<h4 class="page-title">
							<mtag:message key="WEB.CREATE_AES_RMA" />
							<%-- ${m3340CreateRMAForm.funcId!='M3341'?'RMA':'Upgrade'} --%>
						</h4>
					</div>
					<div class="col-lg-6 col-sm-8 col-md-8 col-xs-12">
						<ol class="breadcrumb">
							<li><a href="../index.html"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.HOME" />
									<!--Home--></a></li>
							<li class="active"><mtag:message key="WEB.CREATE_AES_RMA" /> <%-- ${m3340CreateRMAForm.funcId!='M3341'?'RMA':'Upgrade'} --%></li>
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

								<form:form action="${ctx}/m3350CreateAESRMAAction" id="m3340CreateRMAForm" cssClass="form-horizontal"
									method="post" modelAttribute="m3340CreateRMAForm">
									<div class="wizard-content">
										<div class="wizard-pane active" role="tabpanel">

											<div class="form-group">
												<div class="col-md-12">
													<c:if test="${not empty m3340CreateRMAForm.message}">
														<h3 class="box-title m-b-0">${m3340CreateRMAForm.message}</h3>
													</c:if>
													<h3 class="box-title m-b-0">
														<mtag:message key="WEB.M3340CREATERMACONFIRMATION.HOME" />
														<!--Please confirm your service request-->
													</h3>
													<h3 class="box-title text-danger">
														<mtag:message key="WEB.M3340CREATERMACONFIRMATION.STEP1" />
														<!--Step 1: Product Information-->
													</h3>
													<div class="col-lg-12">
														<div class="table-responsive">
															<table class="table">
																<tbody>
																	<tr>
																		<td class="col-lg-4"><mtag:message key="WEB.M1801SEARCHSN.SERIAL_NUMBER" />
																			<!--Serial Number--></td>
																		<td>${m3340CreateRMAForm.sn}</td>
																	</tr>
																	<tr>
																		<td><mtag:message key="WEB.M3210CREATEPARTSCART.MODEL" />
																			<!--Model--></td>
																		<td>${m3340CreateRMAForm.model}</td>
																	</tr>
																	<tr>
																		<td><mtag:message key="WEB.M3340CREATEPACRMASUCCESS.MANUFACTURES_PART_NUMBER" />
																			<!--Manufactures' Part Number--></td>
																		<td>${m3340CreateRMAForm.pn}</td>
																	</tr>
																	<tr>
																		<td><mtag:message key="WEB.M3340CREATEPACRMASUCCESS.WARRANTY_STATUS" />
																			<!--Warranty Status--></td>
																		<td>${m3340CreateRMAForm.warranty}</td>
																	</tr>



																</tbody>
															</table>
														</div>
													</div>
													<div class="col-md-12">
														<h3 class="box-title text-danger">
															<mtag:message key="WEB.M3230REGISTERPRODUCT.STEP_2" />
															<!--Step 2:-->
															<mtag:message key="WEB.SERVICE_REQUEST" />
															<%--  ${m3340CreateRMAForm.funcId!='M3341'?'Problem':'Upgrade'} --%>
															<mtag:message key="WEB.M3340CREATERRMASHIPMENT.REPORT" />
															<!-- Report -->
														</h3>
														<div class="col-lg-12">
															<div class="table-responsive">
																<table class="table">
																	<tbody>
																		<tr>
																			<td class="col-lg-4"><mtag:message key="WEB.M3340CREATEPACRMASUCCESS.PROBLEM_DESCRIPTION" />
																				<!--Problem description--></td>
																			<td>${m3340CreateRMAForm.problemDescription}</td>
																		</tr>
																		<tr>
																			<td><mtag:message key="WEB.M3340CREATERMACONFIRMATION.ACCESSORIES" />
																				<!--Accessories--></td>
																			<td><c:if test="${not empty m3340CreateRMAForm.accList}">
																					<c:forEach items="${m3340CreateRMAForm.accList}" var="item" varStatus="itemIndex">
																																											<label class="checkbox-inline"> <form:checkbox path="accItem" disabled="true"
																																													value="${item.value}" />${item.label}
																						</label>
																					</c:forEach>
																				</c:if></td>
																		</tr>
																

																		<tr>
																			<td><mtag:message key="WEB.M3340CREATERMACONFIRMATION.NOTES_ENTERED" />
																				<!--Notes Entered--></td>
																			<td>${m3340CreateRMAForm.problemNotes}</td>
																		</tr>
																		<tr>
																			<td><mtag:message key="WEB.M3340CREATEPACRMASUCCESS.WINDOWS_USERNAME" />
																				<!--Windows Username--></td>
																			<td>${m3340CreateRMAForm.windowsUsername}</td>
																		</tr>
																		<tr>
																			<td><mtag:message key="WEB.M3340CREATEPACRMASUCCESS.WINDOWS_PASSWORD" />
																				<!--Windows Password--></td>
																			<td>${m3340CreateRMAForm.windowsPassword}</td>
																		</tr>
																	</tbody>
																</table>
															</div>
														</div>
													</div>
												</div>
												<div class="col-md-12">
													<h3 class="box-title text-danger">
														<mtag:message key="WEB.M3340CREATERRMASHIPMENT.SHIPPING_ADDRESS" />
														<!-- Step 3: Shipping Address Information -->
													</h3>
													<div class="col-lg-12">
														<div class="table-responsive">
															<table class="table">
																<tbody>
																	<tr>
																		<td class="col-lg-4"><mtag:message key="WEB.M3210CREATEPARTSORDERCONFIRMATION.CONTACT_NAME" />
																			<!--Contact Name--></td>
																		<td>${m3340CreateRMAForm.contactName}</td>
																	</tr>
																	<tr>
																		<td><mtag:message key="WEB.M3210CREATEPARTSORDERCONFIRMATION.CONTACT_PHONE" />
																			<!--Contact Phone--></td>
																		<td>${m3340CreateRMAForm.phone}</td>
																	</tr>
																	<tr>
																		<td><mtag:message key="WEB.M3210CREATEPARTSORDERCONFIRMATION.CONTACT_EMAIL" />
																			<!--Contact Email--></td>
																		<td>${m3340CreateRMAForm.email}</td>
																	</tr>
																	<tr>
																		<td><mtag:message key="WEB.M1190GUSAUSERADDRESS.COMPANY_NAME" />
																			<!--Company Name--></td>
																		<td>${m3340CreateRMAForm.companyName}</td>
																	</tr>
																	<tr>
																		<td><mtag:message key="WEB.M1190GUSAUSERADDRESS.COUNTRY" />
																			<!--Country--></td>
																		<td>${m3340CreateRMAForm.country}</td>
																	</tr>
																	<tr>
																		<td><mtag:message key="WEB.M1190GUSAUSERADDRESS.ADDRESS_1" />
																			<!--Address1--></td>
																		<td>${m3340CreateRMAForm.address1}</td>
																	</tr>
																	<tr>
																		<td><mtag:message key="WEB.M1110ADDMODIFYBRANCH.ADDRESS_2" />
																			<!--Address2--></td>
																		<td>${m3340CreateRMAForm.address2}</td>
																	</tr>
																	<tr>
																		<td><mtag:message key="WEB.M1190GUSAUSERADDRESS.CITY" />
																			<!--City--></td>
																		<td>${m3340CreateRMAForm.city}</td>
																	</tr>
																	<tr>
																		<td><mtag:message key="WEB.M1110ADDMODIFYBRANCH.STATE/PROVINCE" />
																			<!-- State/Province --></td>
																		<td>${m3340CreateRMAForm.stateName}</td>
																	</tr>
																	<tr>
																		<td><mtag:message key="WEB.M3210CREATEPARTSORDERCONFIRMATION.POSTAL_CODE" />
																			<!--Postal code--></td>
																		<td>${m3340CreateRMAForm.postalcode}</td>
																	</tr>

																</tbody>
															</table>
														</div>
													</div>
												</div>

												<div class="col-md-12">
													<h3 class="box-title text-danger">
														<mtag:message key="WEB.M3340CREATERMAINC.JSP.SHIP_OPYION" />
														<!-- Step 4: Shipment Info &amp; Fee -->
													</h3>
													<div class="col-lg-12">
														<div class="table-responsive">
															<table class="table">
																<tbody>
																	<tr>
																		<td class="col-lg-4">
																			<!-- Shipment Service -->
																			<mtag:message key="WEB.SwapDeliveryTimeSlot" />
																		</td>
																		<td>${m3340CreateRMAForm.appointedLeg1DeliveryDate}
																		<c:set var="appointedTime" value="${m3340CreateRMAForm.appointedLeg1DeliveryTime}" />
																		${appointedTime}:00-${appointedTime+2}:00  
																		</td>
																	</tr>
																</tbody>
															</table>
														</div>
													</div>
												</div>
												<div class="col-md-12">
													<h3 class="box-title text-danger">
														<mtag:message key="WEB.M3340CREATERRMASHIPMENT.CONFIRM_RMA" />
														<!-- Step 5: Confirm RMA -->
													</h3>
													<div class="col-lg-12">
														<p>
															<mtag:message key="WEB.M3340CREATERRMASHIPMENT.SHOULD_PLEASE_DELIVERED" />
															<!-- Should you have any problem to pay the fee via credit card, please contact Getac for other
					applicable payment arrangements and to obtain a shipping label for product to be returned. The Expedited
					Service shall commence upon the time when shipping label is delivered. -->
														</p>
														<div class="checkbox checkbox-info">
															<input id="checkbox6" type="checkbox" onclick="updateButtonStatus(this.checked)" /> <label
																for="checkbox6"><mtag:message key="WEB.M3210CREATEPARTSORDERCONFIRMATION.HAVE_SERVICE" />
																<!-- I have read and accept the Getac Terms and Conditions of Service. --></label>
														</div>
														<div class="wizard-buttons">
															<a class="wizard-back" href="javascript:return;" role="button" onclick="gotoPrevPage()"><mtag:message
																	key="WEB.M3340CREATERMAPROBLEM.BACK" />
																<!--Back--></a> &nbsp;
															<button type="button" class="btn btn-danger" name="btnSaveQuote" id="btnSaveQuote" style="display: none;"
																onclick="saveQuote()">
																<mtag:message key="WEB.M3340CREATERRMASHIPMENT.SAVE_QUOTE" />
																<!-- Save Quote -->
															</button>
															&nbsp;
															<button type="submit" name="btnFinish" id="btnFinish" class="btn btn-danger " disabled="disabled">
																<mtag:message key="WEB.SAVE_AND_FINISH" />
															</button>
															 
														</div>

													</div>

												</div>
											</div>
										</div>


									</div>
									<form:hidden path="funcId" id="funcId" />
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
			<footer class="footer text-center">
				<mtag:message key="WEB.M3340CREATERMAADDRESS.COPYRIGHT" />
				<!--Copyright-->
				&copy;
				<mtag:message key="WEB.M3340CREATERMACONFIRMATION.GETAC_INC" />
				<!--Getac Inc. All rights reserved.-->
			</footer>
		</div>
	</div>
	<script type="text/javascript">
		$('#liCreateAESRMA').addClass('active');
		$('#liEnterSNTab').addClass('done');
		$('#liProblemTab').addClass('done');
		$('#liAddressTab').addClass('done');
		$('#liShipTab').addClass('done');
		$('#liConfirmTab').addClass('current');
	</script>
</body>
</html>