
<%@ include file="/Header/TagHeader.jsp"%>
<html>
 
<%@ include file="/GUSAWeb/web/header/WebHead.jsp"%>

<body class="fix-sidebar">
<%@ include file="/Header/JQueryValidationHeader.jsp"%>
<script type="text/javascript">
	//init validator
	jQuery(document).ready(function() {
		jQuery("#m3342CreateVWRMAForm").validationEngine();
		var shipService = $("input[name='shipService']:checked"). val();
		showPackagingMsg("Y"==shipService);
		
		//auto select shipping options
		$('input[name="shipService"][value="${m3342CreateVWRMAForm.shipService}"]').prop('checked',true);
	});
	
	function showPackagingMsg(bShow){
		if(bShow)
			$('#trPackagingMsg').show();
		else
			$('#trPackagingMsg').hide();
	}	

	function gotoNextPage(){
		 
		$('#method').val('layoutConfirmation');
		$('#m3342CreateVWRMAForm').submit();
	}
	function gotoPrevPage(){
		$('#method').val('layoutAddress');
		$('#m3342CreateVWRMAForm')[0].submit();
	}
</script>
	<!-- Preloader -->
	<div class="preloader">
		<div class="cssload-speeding-wheel"></div>
	</div>
	<div id="wrapper">

		<%@ include file="/GUSAWeb/web/header/WebTop.jsp"%>
		<%@ include file="/GUSAWeb/web/header/WebLeftNav.jsp"%>

		<link rel="stylesheet" href="${ctx}/GUSAWeb/web/css/main.css">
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
							<li><a href="../index.html"><!-- Home  --> <mtag:message key="WEB.M1110ADDMODIFYBRANCH.HOME" /></a></li>
							<li class="active">
																	<mtag:message key="WEB.M1801SEARCHSN.CREATE_MRA" />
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

								<form:form action="${ctx}/m3342CreateVWRMAAction" id="m3342CreateVWRMAForm"   cssClass="form-horizontal" method="post"   modelAttribute="m3342CreateVWRMAForm">								
									<div class="wizard-content">
										<div class="row wizard-pane active" role="tabpanel">
											
											<div class="col-md-6 col-sm-12">
												<h3 class="box-title m-b-0"> <mtag:message key="WEB.M3340CREATERMASHIPMENT.PLEASE_PICK" /></h3>
												<table class="tablesaw table-bordered table-hover table">
													<tr>
														<td><b> <!-- Select Service --> <mtag:message key="WEB.M3340CREATERRMASHIPMENT.SELECT_SERVICE" />  </b></td>
														<td><mtag:message key="WEB.M3340CREATERMASHIPMENT.RATES" /> (${m3342CreateVWRMAForm.currencyName})</td>
													</tr>
													<c:if test="${not empty m3342CreateVWRMAForm.shipServiceList}">
                                                        <c:forEach items="${m3342CreateVWRMAForm.shipServiceList}" var="item" varStatus="itemIndex">
                                                            <tr>
                                                                <td class="title tablesaw-cell-persist"><input type="radio" class="validate[required] radio-inline"
                                                                    name="shipService" id="shipService${itemIndex.index}" value="${item.SELECT_ID}"
                                                                        ${fn:length(m3342CreateVWRMAForm.shipServiceList)==1?"checked='checked'":""} /> <label>
                                                                        <mtag:message key="SELECT.RMA_DELIVERY_OPTIONS.${item.SELECT_ID}" /></label></td>
                                                                <td>${item.SELECT_CODE}</td>
                                                            </tr>
                                                        </c:forEach>


                                                        <c:set var="shipServiceId" value="${m3342CreateVWRMAForm.shipServiceList[0].SELECT_ID}" />
														<tr class="${shipServiceId=='REPLACEMENT'||shipServiceId=='AES_SWAP'||shipServiceId=='RTB'?'hide-me':''}  check-address">
                                                            <td colspan="2">
                                                               <div class="check-address">
                                                                   <table style="width:100%;">
                                                                        <tr>
                                                                            <td class="content" cols="2"> <mtag:message key="WEB.M3340CREATERRMASHIPMENT.PICKUP_ADDRESS" /> <br>
                                                                                ${m3342CreateVWRMAForm.pickupCompanyName} <br>
                                                                                ${m3342CreateVWRMAForm.pickupAddress1} <br>
                                                                                <c:if test="${not empty m3342CreateVWRMAForm.pickupAddress2}">${m3342CreateVWRMAForm.pickupAddress2}<br> </c:if>
                                                                                ${m3342CreateVWRMAForm.city} ${m3342CreateVWRMAForm.stateName}, ${m3342CreateVWRMAForm.postalcode}<br>
                                                                                ${m3342CreateVWRMAForm.country}<br> <br> Contact:
                                                                                ${m3342CreateVWRMAForm.contactName}/${m3342CreateVWRMAForm.phone}
                                                                            </td>
                                                                        </tr>
                                                                        <tr class="check">
                                                                            <td class="verify" colspan="2"><mtag:message key="WEB.M3340CREATERRMASHIPMENT.ADDRESS_INCORRECT" /> <!-- Is the above address incorrect? --> <input type="checkbox" id="address-incorrect" name="differentAddress" value="1"/>
                                                                            </td>
                                                                        </tr>
                                                                    </table>
                                                                </div>
                                                                <div class="new-address">
                                                                	<table>
																		<tr>
																			<td><!-- Contact Name:  --> <mtag:message key="WEB.M3210CREATEPARTSORDERCONFIRMATION.CONTACT_NAME" /></td>
																			<td><form:input cssClass="validate[required] form-control" path="pickupContactName" />
																			</td>
																		</tr>
																		<tr>
																			<td><!-- Company Name:  --> <mtag:message key="WEB.M1190GUSAUSERADDRESS.COMPANY_NAME" /></td>
																			<td><form:input cssClass="validate[required] form-control" path="pickupCompanyName" />
																			</td>
																		</tr>
																		<tr>
																			<td><!-- Country:  --> <mtag:message key="WEB.M1190GUSAUSERADDRESS.COUNTRY" /></td>
																			
																			<td><form:select path="pickupCountry" cssClass="validate[required] form-control"  id="pickupCountry"  >
																																	<form:options items="${m3342CreateVWRMAForm.countryList}" itemValue="value" itemLabel="label" />
																				</form:select>  </td>
																		</tr>
																		<tr>
																			<td><!--  Address 1: --> <mtag:message key="WEB.M1190GUSAUSERADDRESS.ADDRESS_1" /></td>
																			<td><form:input cssClass="validate[required]  form-control" path="pickupAddress1" /></td>
																		</tr>
																		<tr>
																			<td><!--  Address 2: --> <mtag:message key="WEB.M1110ADDMODIFYBRANCH.ADDRESS_2" /></td>
																			<td><form:input cssClass="form-control" path="pickupAddress2" /></td>
																		</tr>
																		<tr>
																			<td><!-- City:  --> <mtag:message key="WEB.M1190GUSAUSERADDRESS.CITY" /></td>
																			<td><form:input cssClass="validate[required] form-control" path="pickupCity" /></td>
																		</tr>
																		<tr>
																			<td><!--  State/Province: --> <mtag:message key="WEB.M1110ADDMODIFYBRANCH.STATE/PROVINCE" /></td>
																			<td><form:input   path="pickupState" cssClass="form-control" id="pickupState" />
																			</td>
																		</tr>

																		<tr>
																			<td><!-- Zip/Postal Code:  --> <mtag:message key="WEB.M1190GUSAUSERADDRESS.ZIP/POSTAL_CODE" /></td>
																			<td><form:input cssClass="validate[required] form-control width" path="pickupPostalcode" />
																			</td>
																		</tr>
																		<tr>
																			<td><!-- Contact Phone:  --> <mtag:message key="WEB.M3210CREATEPARTSORDERCONFIRMATION.CONTACT_PHONE" /></td>
																			<td><form:input cssClass="validate[required] form-control width" path="pickupPhone" />
																			</td>
																		</tr>
																		<tr>
																			<td><!--  Contact Email: --> <mtag:message key="WEB.M3210CREATEPARTSORDERCONFIRMATION.CONTACT_EMAIL" /></td>
																			<td><form:input cssClass="validate[required,custom[email]] form-control width" maxlength="100" path="pickupEmail" />
																			</td>
																		</tr>
																	</table>
                                                    
                                                                </div>

                                                            </td>
                                                        </tr>
													</c:if>
												</table>
											</div>
											<div class="col-md-6 col-sm-12">
												<h3 class="box-title m-b-0">&nbsp;</h3>
												<p class="text-muted m-b-30 font-13">
													<c:if test="${not empty m3342CreateVWRMAForm.shipServiceList}">
														<c:forEach items="${m3342CreateVWRMAForm.shipServiceList}" var="item" varStatus="itemIndex">
															<div>
																<c:choose>
																	<c:when test="${item.SELECT_ID=='REPLACEMENT'}"><mtag:message key="WEB.M3340CREATERMASHIPMENT.AES_SWAP" /></c:when>
																	<c:when test="${item.SELECT_ID=='RTB'}"><mtag:message key="WEB.M3340CREATERRMASHIPMENT.RETURN_SHIPPED_FROM" /></c:when>
																	<c:when test="${item.SELECT_ID=='PAC'}"><mtag:message key="WEB.M3340CREATERMASHIPMENT.PACK" /></c:when>
																	<c:when test="${item.SELECT_ID=='CAR'}"><mtag:message key="WEB.M3340CREATERMASHIPMENT.CAR" /></c:when>
																</c:choose>
																<br/>&nbsp;
															</div>
														</c:forEach>
													</c:if>
												</p>
											</div>

											<div class="col-md-12 col-sm-12 wizard-buttons">
												<a class="wizard-back" href="javascript:return;" role="button" onclick="gotoPrevPage()"><!--  Back --> <mtag:message key="WEB.M3340CREATERMAPROBLEM.BACK" /></a> &nbsp; 
												<a role="button" href="javascript:return;" class="wizard-next" onclick="gotoNextPage()"><!-- Next  --> <mtag:message key="WEB.M3210CREATEPARTSORDERADDRESS.NEXT" /></a>
											</div>
										</div>
									</div>
									<input type="hidden" name="selfPackaging" id="selfPackaging1" value="N" />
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
			<footer class="footer text-center"> <!-- Copyright &copy; Getac Inc. All rights reserved.  --> <mtag:message key="WEB.CONTACT-APAC.COPRIGHT_RESERVED" /></footer>
		</div>
	</div>
	<script type="text/javascript">
		$('#liCreateRMA').addClass('active');
		$('#liEnterSNTab').addClass('done');
		$('#liProblemTab').addClass('done');
		$('#liAddressTab').addClass('done');
		$('#liShipTab').addClass('current');


        var newAddress = $('.new-address');
        newAddress.hide();

        $('input:radio[name="shipService"]').change(
            function () {
                if ($(this).is(':checked') && $(this).val() == 'PAC') {
                    checkAddy.show('slow');
                }
                else {
                    checkAddy.hide('slow');                    
                }
            });

        $("#address-incorrect").change(function () {
            $("#address-incorrect").toggleClass("ca-badge-incorrect");            
            newAddress.toggle('slow');
        });


	</script>
</body>
</html>
