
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

<style>
@media print {
	.table > tbody > tr > td, .table > tbody > tr > th, .table > tfoot > tr > td, .table > tfoot > tr > th, .table > thead > tr > td, .table > thead > tr > th {
		padding: 1px 8px;
	}
	.wizard-content, .white-box{
		padding: 1px;
		margin-bottom: 1px;
	}
	.form-horizontal .form-group{
		margin-bottom:1px;
	}
	#page-wrapper{
		padding-bottom: 5px;
	}
	blockquote{
		padding: 1px 10px;
		margin:  1px 0px;
	}
}	
</style>
	<script type="text/javascript">
		function printContent() {
			$('nav').hide();
			$('div[role="navigation"]').hide();
			$('ul[role="tablist"]').hide();
			$('div.bg-title').hide();
			$('#divPrintButton').hide();
			$('footer').hide();
			$('tr[id^="trNoPrint"]').hide();	
			window.print();
			$('nav').show();
			$('div[role="navigation"]').show();
			$('ul[role="tablist"]').show();
			$('div.bg-title').show();
			$('#divPrintButton').show();
			$('footer').show();
			$('tr[id^="trNoPrint"]').show();
	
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
					<div class="col-lg-3 col-md-4 col-sm-4 col-xs-12">
						<h4 class="page-title"><mtag:message key="WEB.M1801SEARCHSN.CREATE_MRA"/><!--Create RMA--></h4>
					</div>
					<div class="col-lg-9 col-sm-8 col-md-8 col-xs-12">
						<ol class="breadcrumb">
							<li><a href="../index.html"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.HOME"/><!--Home--></a></li>
							<li class="active"><mtag:message key="WEB.M1801SEARCHSN.CREATE_MRA"/><!--Create RMA--></li>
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

								<html:form action="/m3340CreateRMAAction.do" styleId="m3340CreateRMAForm" styleClass="form-horizontal" method="post">
									<div class="wizard-content" id="divPrint">
										<div class="wizard-pane active" role="tabpanel">

											<div class="form-group">
												<div class="col-md-12">
													<h3 class="box-title m-b-0">
														<mtag:message key="WEB.M3340CREATEPACRMASUCCESS.RMA"/><!--RMA-->
														 <label class="lead">${m3340CreateRMAForm.rmaId}</label> 
														<mtag:message key="WEB.M3210CREATEPARTSORDERSUCCESS.IS_CREATED_SUCCESSFULLY"/><!--is created successfully!-->
														
													</h3>

													<blockquote>
														<p>
															<mtag:message key="WEB.M3340CREATEPACRMASUCCESS.SHIP_TO"/><!--Ship to:-->
															 ${m3340CreateRMAForm.tpmAddress.COMPANY_NAME}<br>
															<c:if test="${not empty m3340CreateRMAForm.tpmAddress.ADDRL1}">
																<B>${m3340CreateRMAForm.tpmAddress.ADDRL1}</B>
																<BR>
															</c:if>
															<c:if test="${not empty m3340CreateRMAForm.tpmAddress.ADDRL2}">
																<B>${m3340CreateRMAForm.tpmAddress.ADDRL2}</B>
																<BR>
															</c:if>
															<c:if
																test="${not empty m3340CreateRMAForm.tpmAddress.CITY or not empty m3340CreateRMAForm.tpmAddress.POSTCODE or not empty m3340CreateRMAForm.tpmAddress.STATE}">
																<B>${m3340CreateRMAForm.tpmAddress.CITY}&nbsp;${m3340CreateRMAForm.tpmAddress.STATE}&nbsp;&nbsp;${m3340CreateRMAForm.tpmAddress.POSTCODE}</B>
																<BR>
															</c:if>
															<c:if test="${not empty m3340CreateRMAForm.tpmAddress.COUNTRY}">
																<B>${m3340CreateRMAForm.tpmAddress.COUNTRY}</B>
																<BR>
															</c:if>
														</p>

													</blockquote>
													<blockquote>
														<p>
														<mtag:message key="WEB.M3340CREATEPACRMASUCCESS.COLLECT_FROM"/><!--Collect from:-->
															 :${m3340CreateRMAForm.pickupCompanyName}<br>
															<c:if test="${not empty m3340CreateRMAForm.pickupAddress1}">
																<B>${m3340CreateRMAForm.pickupAddress1}</B>
																<BR>
															</c:if>
															<c:if test="${not empty m3340CreateRMAForm.pickupAddress2}">
																<B>${m3340CreateRMAForm.pickupAddress2}</B>
																<BR>
															</c:if>
															<c:if
																test="${not empty m3340CreateRMAForm.pickupCity or not empty m3340CreateRMAForm.pickupPostalcode or not empty m3340CreateRMAForm.pickupState}">
																<B>${m3340CreateRMAForm.pickupCity}&nbsp;${m3340CreateRMAForm.pickupState}&nbsp;&nbsp;${m3340CreateRMAForm.pickupPostalcode}</B>
																<BR>
															</c:if>
															<c:if test="${not empty m3340CreateRMAForm.pickupCountry}">
																<B>${m3340CreateRMAForm.pickupCountry}</B>
																<BR>
															</c:if>
														</p>

													</blockquote>
													<br /> 
								 					<c:if test="${not empty m3340CreateRMAForm.trackingNumber}">
													 	<small>
														    <br>
															<mtag:message key="WEB.M3340CREATEPACRMASUCCESS.TRACKING_PICK" escapeString="logisticsCom=${m3340CreateRMAForm.logisticsCom},trackingNumber=${m3340CreateRMAForm.trackingNumber}" />


															<c:if test="${m3340CreateRMAForm.logisticsCom=='DHL'}">
																<mtag:message key="WEB.M3340CREATEPACRMASUCCESS.DHL_INSTRUCTION" />
															</c:if>
														    <c:if test="${m3340CreateRMAForm.logisticsCom=='UPS'}">
																<mtag:message key="WEB.M3340CREATEPACRMASUCCESS.UPS_INSTRUCTION" />
                                                            </c:if>
														</small>
													</c:if>
													
													<c:if test="${empty m3340CreateRMAForm.trackingNumber }">
														<small>
														<c:if test="${m3340CreateRMAForm.restCountryCARFlag!='Y'}">
														<mtag:message key="WEB.M3340CREATERRMASHIPMENT.SORRY_SHIP_HELPDESK" />
													 	<!-- Sorry, system is unable to create a ship label for you. Please contact Getac helpdesk at -->
															${gro_service_contact} <mtag:message key="WEB.M3340CREATERRMASHIPMENT.PLEASE_NUMBER" /> <!-- to arrange the shipment. 
															Please refer your RMA Number: --><label class="lead">${m3340CreateRMAForm.rmaId}</label>
														</c:if>
														<c:if test="${m3340CreateRMAForm.restCountryCARFlag=='Y'}">
															Getac Service Team will collect your device to repair.
														</c:if>	
														</small>	
													 </c:if>													
													

													<div id="divPrintButton" class="form-group text-right">
														<button onClick="javascript:printContent();" class="btn btn-danger" type="button">
															<span><c:if test="${not empty isVWLogin}"><mtag:message key="WEB.PRINT_SR"/></c:if>
															    <c:if test="${empty isVWLogin}"><mtag:message key="WEB.M3210CREATEPARTSORDERSUCCESS.PRINT"/></c:if>
															    <i class="fa fa-print"></i></span>
														</button>
													</div>

													<h3 class="box-title text-danger"><mtag:message key="WEB.M3340CREATEPACRMASUCCESS.PRODUCT_INFORMATION"/><!--Product Information--></h3>
													<div class="col-lg-12">
														<div class="table-responsive">
															<table class="table">
																<tbody>
																	<tr>
																		<td class="col-lg-4"><mtag:message key="WEB.M1801SEARCHSN.SERIAL_NUMBER"/><!--Serial Number--></td>
																		<td>${m3340CreateRMAForm.sn}</td>
																	</tr>
																	<tr>
																		<td><mtag:message key="WEB.M3210CREATEPARTSCART.MODEL"/><!--Model--></td>
																		<td>${m3340CreateRMAForm.model}</td>
																	</tr>
																	<c:if test="${m3340CreateRMAForm.funcId!='M3341'}">
																		<tr>
																			<td><mtag:message key="WEB.M3340CREATEPACRMASUCCESS.MANUFACTURES_PART_NUMBER"/><!--Manufactures' Part Number--></td>
																			<td>${m3340CreateRMAForm.pn}</td>
																		</tr>
																		<tr>
																			<td><mtag:message key="WEB.M3340CREATEPACRMASUCCESS.WARRANTY_STATUS"/><!--Warranty Status--></td>
																			<td>${m3340CreateRMAForm.warranty}</td>
																		</tr>
																	</c:if>
																	<c:if test="${m3340CreateRMAForm.funcId=='M3341'}">
																		<tr>
																			<td><mtag:message key="WEB.M3340CREATEPACRMASUCCESS.UPGRADE_OPTION"/><!--Upgrade option--></td>
																			<td>${m3340CreateRMAForm.quoteInfo}</td>
																		</tr>
																	</c:if>
																</tbody>
															</table>
														</div>

													</div>

													<h3 class="box-title text-danger"><mtag:message key="WEB.M3340CREATEPACRMASUCCESS.ISSUE_REPORT"/><!--Issue Report--></h3>
													<div class="col-lg-12">
														<div class="table-responsive">
															<table class="table">
																<tbody>
																	<tr>
																		<td class="col-lg-4"><mtag:message key="WEB.M3340CREATEPACRMASUCCESS.PROBLEM_DESCRIPTION"/><!--Problem description--></td>
																		<td>${m3340CreateRMAForm.problemDescription}</td>
																	</tr>
																	<tr>
																		<td>Accesories Shipping with Device for Repair</td>
																		<td><c:if test="${not empty m3340CreateRMAForm.accList}">
																				<c:forEach items="${m3340CreateRMAForm.accList}" var="item" varStatus="itemIndex">
																					<label class="checkbox-inline"> <html:multibox property="accItem" disabled="true"
																							value="${item.value}" />${item.label}
																					</label>
																				</c:forEach>
																			</c:if></td>
																	</tr>

																	<tr>
																		<td><mtag:message key="WEB.M3340CREATERMACONFIRMATION.NOTES_ENTERED"/><!--Notes Entered--></td>
																		<td>${m3340CreateRMAForm.problemNotes}</td>
																	</tr>
																	<tr id="trNoPrint1">
																		<td><mtag:message key="WEB.M3340CREATEPACRMASUCCESS.WINDOWS_USERNAME"/><!--Windows Username--></td>
																		<td>${m3340CreateRMAForm.windowsUsername}</td>
																	</tr>
																	<tr id="trNoPrint2">
																		<td><mtag:message key="WEB.M3340CREATEPACRMASUCCESS.WINDOWS_PASSWORD"/><!--Windows Password--></td>
																		<td>${m3340CreateRMAForm.windowsPassword}</td>
																	</tr>
																</tbody>
															</table>
														</div>
													</div>

												</div>
											</div>
										</div>
									</div>
									<html:hidden property="funcId" styleId="funcId" />
									<html:hidden property="method" styleId="method" value="layoutProduct" />
									<html:hidden property="formEncode" styleId="formEncode" value="" />
								</html:form>
							</div>

						</div>
					</div>
				</div>
				<!-- /.row -->

			</div>
			<!-- /.container-fluid -->
			<footer class="footer text-center"><mtag:message key="WEB.M3340CREATERMAADDRESS.COPYRIGHT"/><!--Copyright--> &copy; <mtag:message key="WEB.M3340CREATERMACONFIRMATION.GETAC_INC"/><!--Getac Inc. All rights reserved.--> </footer>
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