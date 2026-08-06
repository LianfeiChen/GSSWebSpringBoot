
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
	.table>tbody>tr>td, .table>tbody>tr>th, .table>tfoot>tr>td, .table>tfoot>tr>th,
		.table>thead>tr>td, .table>thead>tr>th {
		padding: 1px 8px;
	}
	.wizard-content, .white-box {
		padding: 1px;
		margin-bottom: 1px;
	}
	.form-horizontal .form-group {
		margin-bottom: 1px;
	}
	#page-wrapper {
		padding-bottom: 5px;
	}
	blockquote {
		padding: 1px 10px;
		margin: 1px 0px;
	}
}

span.light_bar{
	display:inline-block;
	background:#FFFFFF;
	width: 1px;
    height: 20px;
}
span.dark_bar{
	display:inline-block;
	background:#000000;
	width: 1px;
    height: 20px;
}
</style>
	<script type="text/javascript">
	function printContent()
	{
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
					<div class="col-lg-6 col-md-4 col-sm-4 col-xs-12">
						<h4 class="page-title">
							<mtag:message key="WEB.CREATE_AES_RMA" />
						</h4>
					</div>
					<div class="col-lg-6 col-sm-8 col-md-8 col-xs-12">
						<ol class="breadcrumb">
							<li><<!--Home  -->
								<mtag:message key="WEB.M1110ADDMODIFYBRANCH.HOME" />
							</li>
							<li class="active"><mtag:message key="WEB.CREATE_AES_RMA" />  </li>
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
									<div class="wizard-content" id="divPrint">
										<div class="wizard-pane active" role="tabpanel">
											<div class="form-group">
											<div  class="col-md-12">
										            &nbsp;&nbsp;<b><mtag:message key="WEB.DearCustomer"/></B><BR><BR>
										            &nbsp;&nbsp;RMA#&nbsp;<B>${rmaInfo.RMA_LINE_SYS_ID}</B>&nbsp;<mtag:message key="WEB.Approve.Is"/>&nbsp;<B><mtag:message key="WEB.Approve.APPROVED"/></B> for 
										            <B><c:if test="${rmaInfo.REQ_TYPE=='4'}">Advanced Exchange Buffer Swap</c:if>
										            	<c:if test="${rmaInfo.REQ_TYPE=='7'}">Loan Unit Buffer Swap</c:if>
										            </B>
										            <BR>
										
										            &nbsp;&nbsp;<mtag:message key="WEB.Approve.FollowIntru"/><BR>
											            
										
													<ul>
															<li>
															<c:if test="${rmaInfo.REQ_TYPE=='4'}">
															<b>Advanced Exchange Unit</b><br/>
																The new device unit provided is a long term replacement. You should return your faulty device with the same items received with your Advanced Exchange unit.
															</c:if>	 
															<c:if test="${rmaInfo.REQ_TYPE=='7'}">
															<b>Loan Unit</b><br/>
																The new device unit provided is a short term loan and all items issued must be returned to Getac fully working once your original device is repaired and returned to you. 
															</c:if>	 
															</li>
															<li><b>Return of Faulty Device</b><br/>
																Make sure to <span class="underLine">print and enclose a copy of this email in your box</span>. Pack the unit in its original box using the original packing materials.
																 If this is not possible, <span class="underLine">make sure the returned items are packaged securely to prevent damage in shipping.</span>
															</li>
															<li><b>Faulty Device Shipping address</b><br/>
																<span class="underLine">The collection of your faulty device will be arranged by Getac. Please ensure the address on the package must appear as listed below or the package.</span>
																Either "cut and paste" the address below to print it or re-create it exactly as it appears making sure to include your correct RMA #. 
															</li>					
														</ul>
										             <BR>
										
										           
										            
													<div> 
										            +---------------------------------------------+<BR>
										            |&nbsp;&nbsp;<B></B><BR>
										            |&nbsp;&nbsp;<B><B>${orgInfo.COMPANY_NAME}</B></B><BR>
										            |&nbsp;&nbsp;<B><mtag:message key="WEB.SERVICEDEPARTMENT"/> [RMA#:&nbsp;${rmaInfo.RMA_LINE_SYS_ID}]</B><BR>
										            <c:if test="${not empty orgInfo.ADDRL1}">
										            |&nbsp;&nbsp;<B>${orgInfo.ADDRL1}</B>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;${rmaInfo.barcodeHtml}<BR>
										            </c:if>
										            
										            <c:if test="${not empty orgInfo.ADDRL2}">
										            |&nbsp;&nbsp;<B>${orgInfo.ADDRL2}</B><BR>
										            </c:if>
										            
										            <c:if test="${not empty orgInfo.CITY or not empty orgInfo.POSTCODE or not empty orgInfo.STATE}">
										            |&nbsp;&nbsp;<B>${orgInfo.CITY}&nbsp;&nbsp;&nbsp;${orgInfo.STATE}&nbsp;&nbsp;&nbsp;${orgInfo.POSTCODE}</B><BR>
										            </c:if>
										            
										            <c:if test="${not empty orgInfo.COUNTRY}">
										            |&nbsp;&nbsp;<B>${orgInfo.COUNTRY}</B><BR>
										            </c:if>
										     
										            <c:if test="${not empty orgInfo.CONTACT_FIRNAME}">
										            |&nbsp;&nbsp;<B>ATTN: ${orgInfo.CONTACT_FIRNAME}</B><BR>
										            </c:if>
										            
										            <c:if test="${not empty orgInfo.TELEPHONE}">
										            |&nbsp;&nbsp;<B>TEL: ${orgInfo.TELEPHONE}</B><BR>
										            </c:if>
										            +---------------------------------------------+<BR>
										           </div> 
										            <c:if test="${not empty orgInfo.ORG_TEL}">
										            <BR>
										            <div>
										            
										            <mtag:message key="WEB.Approve.Tip5"/>
										            <br>
										            <br>
										            <mtag:message key="WEB.Approve.Department"/> <br>
										            <mtag:message key="WEB.Approve.Hotline"/>:  ${orgInfo.ORG_TEL} <br>
										            <mtag:message key="WEB.Email"/>: ${orgInfo.ORG_MAIL}<br/>
										            <br />
										             <mtag:message key="WEB.Approve.Tip6"/>
													</div>
										            <BR/>
										            </c:if>
										            <br />
										            <div>
										            <B><mtag:message key="WEB.Approve.RegDetail"/>:</B><BR><br>
										            <table style="width:600px; border-width:1px; border-style:solid" >
										
										                <tr>
										                    <td width="25%">RMA <mtag:message key="WEB.Approve.Group"/>:</td>
										                    <td width="25%">${rmaInfo.RETURNBY}</td>
										                    <td width="25%">Getac <mtag:message key="WEB.Approve.Category"/>:</td>
										                    <td width="25%">${rmaInfo.MITAC_CATEGORY}</td>
										                </tr>
										                <tr>
										                    <td width="25%">Getac <mtag:message key="WEB.Model"/>:</td>
										                    <td width="25%">${rmaInfo.MITAC_MODEL}</td>
										                    <td width="25%">Getac <mtag:message key="WEB.PartNumber"/>:</td>
										                    <td width="25%">${rmaInfo.MITAC_PN}</td>
										                </tr>
										                <tr>
										                    <td width="25%">Getac <mtag:message key="WEB.Serial_Number"/>:</td>
										                    <td width="25%">${rmaInfo.SERIAL_NUMBER}</td>
										                    <td width="25%"><mtag:message key="WEB.SwapDeliveryTimeSlot"/>:</td>
										                    <td width="25%">${rmaInfo.LEG1_APPOINT_TIME_SLOT}</td>
										
										                </tr>
										
										
										                <tr>
										                    <td width="25%"><mtag:message key="WEB.Symptom"/>:</td>
										                    <td colspan="3">
										                        ${rmaInfo.SYMPTOM_CODE_1}<br>
										                        ${rmaInfo.SYMPTOM_DESC}</td>
										                </tr>
										                <tr>
										                    <td width="25%">&nbsp;</td>
										                    <td width="25%">&nbsp;</td>
										                    <td width="25%">&nbsp;</td>
										                    <td width="25%">&nbsp;</td>
										                </tr>
										                <tr>
										                    <td width="25%"><mtag:message key="WEB.Accessories"/>:</td>
										                    <td colspan="3">
										  					 
															<c:if test="${not empty accList}">
																<c:forEach items="${accList}" var="item">
																	${item.PART},
																</c:forEach>
															</c:if>
															</td>
										                </tr>
										
													<tr>
														<td width="25%"><mtag:message key="WEB.WarrantyStatus" />:</td>
														<td width="25%">${rmaInfo.APPROVEIOW}</td>
														<td width="25%"><mtag:message key="WEB.ReIm" />:</td>
														<td width="25%">
															<c:if test="${rmaInfo.RE_IMAGE=='1'}">
																<mtag:message key="WEB.YES" />
															</c:if> 
															<c:if test="${rmaInfo.RE_IMAGE=='0'}">
																<mtag:message key="WEB.NO" />
															</c:if>
														</td>
													</tr>
										
													<tr>
														<td width="25%"><mtag:message key="WEB.ReturnAddress" />:</td>
														<td colspan="3">
															&nbsp;&nbsp;${m3340CreateRMAForm.contactName}<BR>
															${m3340CreateRMAForm.companyName}<c:if test="${not empty m3340CreateRMAForm.companyName}"><BR></c:if>
															${m3340CreateRMAForm.address1}<c:if test="${not empty m3340CreateRMAForm.address1}"><BR></c:if>
															${m3340CreateRMAForm.address2}<c:if test="${not empty m3340CreateRMAForm.address2}"><BR></c:if> 
															${m3340CreateRMAForm.city}&nbsp;&nbsp;&nbsp;${m3340CreateRMAForm.stateName} &nbsp;&nbsp;&nbsp;${m3340CreateRMAForm.postalcode} <br>
															${m3340CreateRMAForm.country}
														</td>
													</tr>
										
												</table>
												</div>
												</div>
											
											<div id="divPrintButton" class="col-md-12 text-right">
												<button onClick="javascript:printContent();" class="btn btn-danger" type="button">
													<span><mtag:message key="WEB.M3210CREATEPARTSORDERSUCCESS.PRINT"/><i class="fa fa-print"></i></span>
												</button>
								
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
				<!--Copyright &copy; Getac Inc. All rights reserved.  -->
				<mtag:message key="WEB.CONTACT-APAC.COPRIGHT_RESERVED" />
			</footer>
		</div>
	</div>
	<script type="text/javascript">
		if(!$('#method').val()) {
			$('#method').val('layoutProduct');
		}
		if(!$('#formEncode').val()) {
			$('#formEncode').val('');
		}
		$('#liCreateAESRMA').addClass('active');
		$('#liEnterSNTab').addClass('done');
		$('#liProblemTab').addClass('done');
		$('#liAddressTab').addClass('done');
		$('#liShipTab').addClass('done');
		$('#liConfirmTab').addClass('done');
		$('#liPrintTab').addClass('current');
	</script>
</body>
</html>