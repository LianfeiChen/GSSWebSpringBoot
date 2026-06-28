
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
		var shipService = $("input[name='shipService']:checked"). val();
		showPackagingMsg("Y"==shipService);
		
		//auto select shipping options
		$('input[name="shipService"][value="${m3340CreateRMAForm.shipService}"]').prop('checked',true);
	});
	
	function showPackagingMsg(bShow){
		if(bShow)
			$('#trPackagingMsg').show();
		else
			$('#trPackagingMsg').hide();
	}	

	function gotoNextPage(){
		 
		$('#method').val('layoutConfirmation');
		$('#m3340CreateRMAForm').submit();
	}
	function gotoPrevPage(){
		$('#method').val('layoutAddress');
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

		<link rel="stylesheet" href="${ctx}/GUSAWeb/web/css/main.css">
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
							<li><a href="../index.html"><!-- Home  --> <mtag:message key="WEB.M1110ADDMODIFYBRANCH.HOME" /></a></li>
							<li class="active">
								<c:if test="${m3340CreateRMAForm.funcId!='M3341'}">
										<mtag:message key="WEB.M1801SEARCHSN.CREATE_MRA" />
								</c:if>
								<c:if test="${m3340CreateRMAForm.funcId=='M3341'}">
									<mtag:message key="WEB.TOP.CREATE_UPGRADE" />
								</c:if>
							<%--  ${m3340CreateRMAForm.funcId!='M3341'?'RMA':'Upgrade'} --%></li>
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

								<html:form action="/m3340CreateRMAAction.do" styleId="m3340CreateRMAForm"   styleClass="form-horizontal" method="post"  >								
									<div class="wizard-content">
										<div class="row wizard-pane active" role="tabpanel">
											
											<div class="col-md-6 col-sm-12">
												<h3 class="box-title m-b-0"><!-- Please pick the shipping option  --> <mtag:message key="WEB.M3340CREATERMASHIPMENT.PLEASE_PICK" /></h3>
												<table class="tablesaw table-bordered table-hover table">
													<tr>
														<td><b> <!-- Select Service --> <mtag:message key="WEB.M3340CREATERRMASHIPMENT.SELECT_SERVICE" />  </b></td>
														<td><mtag:message key="WEB.M3340CREATERMASHIPMENT.RATES" /><!-- Rates --> (${m3340CreateRMAForm.currencyName})</td>
													</tr>
													<c:if test="${not empty m3340CreateRMAForm.shipServiceList}">
														<c:if test="${not empty isVWLogin}">
															<c:set var="firstShipId" value="${m3340CreateRMAForm.shipServiceList[0].SELECT_ID}" />
															<c:forEach items="${m3340CreateRMAForm.shipServiceList}" var="item" varStatus="itemIndex">
																<c:if test="${firstShipId!='PAC' or item.SELECT_ID=='PAC'}">
																<tr>
																	<td class="title tablesaw-cell-persist"><input type="radio" class="validate[required] radio-inline"
																		name="shipService" id="shipService${itemIndex.index}" value="${item.SELECT_ID}" 
																			${fn:length(m3340CreateRMAForm.shipServiceList)==1?"checked='checked'":""} /> <label>
																			<mtag:message key="SELECT.RMA_DELIVERY_OPTIONS.${item.SELECT_ID}" /></label></td>
																	<td>${item.SELECT_CODE}</td>
																</tr>
																</c:if>
															</c:forEach>
														</c:if>
														<c:if test="${empty isVWLogin}">
															<c:forEach items="${m3340CreateRMAForm.shipServiceList}" var="item" varStatus="itemIndex">
																<tr>
																	<td class="title tablesaw-cell-persist"><input type="radio" class="validate[required] radio-inline"
																		name="shipService" id="shipService${itemIndex.index}" value="${item.SELECT_ID}" 
																			${fn:length(m3340CreateRMAForm.shipServiceList)==1?"checked='checked'":""} /> <label>
																			<mtag:message key="SELECT.RMA_DELIVERY_OPTIONS.${item.SELECT_ID}" /></label></td>
																	<td>${item.SELECT_CODE}</td>
																</tr>
															</c:forEach>
														</c:if>


														<tr class="hide-me check-address">
                                                            <td colspan="2">
                                                                <div class="check-address">
                                                               <table style="width:100%;">
																	<tr>
																		<td class="content" cols="2"> <mtag:message key="WEB.M3340CREATERRMASHIPMENT.PICKUP_ADDRESS" /> <br>
																			${m3340CreateRMAForm.pickupCompanyName} <br>
																			${m3340CreateRMAForm.pickupAddress1} <br> 
																			<c:if test="${not empty m3340CreateRMAForm.pickupAddress2}">${m3340CreateRMAForm.pickupAddress2}<br> </c:if> 
																			${m3340CreateRMAForm.city} ${m3340CreateRMAForm.stateName}, ${m3340CreateRMAForm.postalcode}<br>
																			${m3340CreateRMAForm.country}<br> <br> Contact:
																			${m3340CreateRMAForm.contactName}/${m3340CreateRMAForm.phone}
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
																			<td><html:text styleClass="validate[required] form-control" property="pickupContactName" />
																			</td>
																		</tr>
																		<tr>
																			<td><!-- Company Name:  --> <mtag:message key="WEB.M1190GUSAUSERADDRESS.COMPANY_NAME" /></td>
																			<td><html:text styleClass="validate[required] form-control" property="pickupCompanyName" />
																			</td>
																		</tr>
																		<tr>
																			<td><!-- Country:  --> <mtag:message key="WEB.M1190GUSAUSERADDRESS.COUNTRY" /></td>
																			
																			<td><html:select property="pickupCountry" styleClass="validate[required] form-control"  styleId="pickupCountry"  >
																					<html:optionsCollection property="countryList" />
																				</html:select>  </td>
																		</tr>
																		<tr>
																			<td><!--  Address 1: --> <mtag:message key="WEB.M1190GUSAUSERADDRESS.ADDRESS_1" /></td>
																			<td><html:text styleClass="validate[required]  form-control" property="pickupAddress1" /></td>
																		</tr>
																		<tr>
																			<td><!--  Address 2: --> <mtag:message key="WEB.M1110ADDMODIFYBRANCH.ADDRESS_2" /></td>
																			<td><html:text styleClass="form-control" property="pickupAddress2" /></td>
																		</tr>
																		<tr>
																			<td><!-- City:  --> <mtag:message key="WEB.M1190GUSAUSERADDRESS.CITY" /></td>
																			<td><html:text styleClass="validate[required] form-control" property="pickupCity" /></td>
																		</tr>
																		<tr>
																			<td><!--  State/Province: --> <mtag:message key="WEB.M1110ADDMODIFYBRANCH.STATE/PROVINCE" /></td>
																			<td><html:text   property="pickupState" styleClass="form-control" styleId="pickupState" />
																			</td>
																		</tr>

																		<tr>
																			<td><!-- Zip/Postal Code:  --> <mtag:message key="WEB.M1190GUSAUSERADDRESS.ZIP/POSTAL_CODE" /></td>
																			<td><html:text styleClass="validate[required] form-control width" property="pickupPostalcode" />
																			</td>
																		</tr>
																		<tr>
																			<td><!-- Contact Phone:  --> <mtag:message key="WEB.M3210CREATEPARTSORDERCONFIRMATION.CONTACT_PHONE" /></td>
																			<td><html:text styleClass="validate[required] form-control width" property="pickupPhone" />
																			</td>
																		</tr>
																		<tr>
																			<td><!--  Contact Email: --> <mtag:message key="WEB.M3210CREATEPARTSORDERCONFIRMATION.CONTACT_EMAIL" /></td>
																			<td><html:text styleClass="validate[required,custom[email]] form-control width" maxlength="100"  property="pickupEmail" />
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
												<c:if test="${m3340CreateRMAForm.country =='USA'||m3340CreateRMAForm.country =='CANADA'}">
													<c:if test="${m3340CreateRMAForm.warrantyId=='0'}">
													<div><mtag:message key="WEB.M3340CREATERRMASHIPMENT.SHIPPED_WARRANTY" />
														 <!-- The Product under Getac standard warranty will be shipped at no cost. You may select to upgrade your
														services through this page at Getac Service Site. Please also contact Getac at:
														GUSACUSTOMERSERVICE@GETAC.COM to receive a quote to add Priority or Express Care to your entire fleet for
														the remaining term of your warranty.  --><br/>&nbsp;</div>
													<div><b><!-- Standard Care --> <mtag:message key="WEB.M3340CREATERRMASHIPMENT.STANDARD_CARE" /> </b><mtag:message key="WEB.M3340CREATERRMASHIPMENT.GROUND_ARRIVAL" />  <!-- (included) - provides round trip ground shipping with a 3 to 5 days In-House
														Turn-Around from the date of arrival at the repair center. -->  </div>
													<div><b><!-- Express Care  --> <mtag:message key="WEB.M3340CREATERMASHIPMENT.EXPRESS_CARE" /></b> <!-- - provides Two Day Air shipping with a 48 hour In-House Turn-Around from date of
														arrival at the repair center.  --> <mtag:message key="WEB.M3340CREATERMASHIPMENT.PROVIDES_TWO" /></div>
													<div><b><!-- Priority Care  --> <mtag:message key="WEB.M3340CREATERMASHIPMENT.PRIORITY_CARE" /></b> <!-- - provides Standard Overnight shipping with a 24 hour In-House Turn-Around from date of arrival at the repair center.  --> <mtag:message key="WEB.M3340CREATERMASHIPMENT.PROVIDES" /></div>
													</c:if>
													<c:if test="${m3340CreateRMAForm.warrantyId=='1'}">
														<div><mtag:message key="WEB.M3340CREATERRMASHIPMENT.REPAIR_SHIPPING" />
													<!-- Repair costs include standard Ground Shipping.&nbsp; -->  <br/>
														&nbsp;<br/>
														&nbsp;<br/>&nbsp;<br/>&nbsp;<br/>
														</div> 
													</c:if>
												</c:if>
												<c:if test="${m3340CreateRMAForm.country !='USA'&&m3340CreateRMAForm.country !='CANADA'}">
													<c:forEach items="${m3340CreateRMAForm.shipServiceList}" var="item" varStatus="itemIndex">
														<c:if test="${item.SELECT_ID=='CAR'}"><c:set var="shipTagKey" value="WEB.M3340CREATERMASHIPMENT.CAR" /></c:if>
														<c:if test="${item.SELECT_ID=='RTB'}"><c:set var="shipTagKey" value="WEB.M3340CREATERRMASHIPMENT.RETURN_SHIPPED_FROM" /></c:if>
														<div>
															<!--  Collect and Return: Getac provides collection and return shipment. -->
															<!-- Return to Base: Getac only provides the logistics for the unit to be shipped from Getac Repair Center to you. -->
															<mtag:message key="${shipTagKey}" /> <br>&nbsp;</div>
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
									<html:hidden property="specialSerialNumber" styleId="specialSerialNumber" />
									<input type="hidden" name="selfPackaging" id="selfPackaging1" value="N" />
									<html:hidden property="funcId" styleId="funcId" />
									<html:hidden property="method" styleId="method" />
									<html:hidden property="formEncode" styleId="formEncode" />
								</html:form>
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
		$('#liCreate${m3340CreateRMAForm.funcId!="M3341"?"RMA":"Upgrade"}').addClass('active');
		$('#liEnterSNTab').addClass('done');
		$('#liProblemTab').addClass('done');
		$('#liAddressTab').addClass('done');
		$('#liShipTab').addClass('current');


		var checkAddy = $('.check-address');
        checkAddy.hide();

        var newAddress = $('.new-address');
        newAddress.hide();

        $('input:radio[name="shipService"]').change(
            function () {
                if ($(this).is(':checked') && $(this).val() == 'CAR') {
                    checkAddy.show('slow');
                }
            });
        $('input:radio[name="shipService"]').change(
            function () {
                if (!($(this).is(':checked') && $(this).val() == 'CAR')) {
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