
<%@ include file="/Header/TagHeader.jsp"%>
<html>
 
<%@ include file="/GUSAWeb/web/header/WebHead.jsp"%>

<body class="fix-sidebar">
<%@ include file="/Header/JQueryValidationHeader.jsp"%>
<script type="text/javascript">
	//init validator
	var poChecked = false;
	jQuery(document).ready(function() {
		jQuery("#m3347CreateROWRMAForm").validationEngine();
		$("#m3347CreateROWRMAForm").bind("jqv.form.result", function(event , errorFound){
			if(!errorFound  && poChecked)  
			{
				disableAllButtons();
			}
		});
	});

	function updateButtonStatus(isChecked)
	{
		$('#btnFinish').prop('disabled',!isChecked);
	}

	function gotoPrevPage(){
		 
		$('#method').val('layoutShipment');
		$("#m3347CreateROWRMAForm").attr('enctype','application/x-www-form-urlencoded');
		$('#poFile').remove();		
		$('#m3347CreateROWRMAForm')[0].submit();
	}
	
</script>
<style type="text/css">
	div.table-responsive table.table input[type="radio"]  {
    	display: inline-block;
    	min-height: auto;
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
						<h4 class="page-title">
									<mtag:message key="WEB.M1801SEARCHSN.CREATE_MRA" />
						</h4>
					</div>
					<div class="col-lg-9 col-sm-8 col-md-8 col-xs-12">
						<ol class="breadcrumb">
							<li><a href="../index.html"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.HOME"/><!--Home--></a></li>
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

								<form:form action="${ctx}/m3347CreateROWRMAAction" id="m3347CreateROWRMAForm" cssClass="form-horizontal" method="post" modelAttribute="m3347CreateROWRMAForm">
									<div class="wizard-content">
									<div class="wizard-pane active" role="tabpanel">
                                
            <div 	class="form-group">
				<div class="col-md-12">
				<c:if test="${not empty m3347CreateROWRMAForm.message}">
				<h3 class="box-title m-b-0">${m3347CreateROWRMAForm.message}</h3>
				</c:if>
	            <h3 class="box-title m-b-0"><mtag:message key="WEB.M3340CREATERMACONFIRMATION.HOME"/><!--Please confirm your service request--></h3>
	                <h3 class="box-title text-danger"><mtag:message key="WEB.M3340CREATERMACONFIRMATION.STEP1"/><!--Step 1: Product Information--></h3>
	                <div class="col-lg-12">
	            <div class="table-responsive">
	              <table class="table">
	                <tbody>
	                  <tr>
	                    <td class="col-lg-4"><mtag:message key="WEB.M1801SEARCHSN.SERIAL_NUMBER"/><!--Serial Number--></td>
	                    <td>${m3347CreateROWRMAForm.sn}</td>
	                  </tr>
	                  <tr>
	                    <td><mtag:message key="WEB.M3210CREATEPARTSCART.MODEL"/><!--Model--></td>
	                    <td>${m3347CreateROWRMAForm.model}</td>
	                  </tr>
							<tr>
								<td><mtag:message key="WEB.M3340CREATEPACRMASUCCESS.MANUFACTURES_PART_NUMBER"/><!--Manufactures' Part Number--></td>
								<td>${m3347CreateROWRMAForm.pn}</td>
							</tr>
			                  <tr>
			                    <td><mtag:message key="WEB.M3340CREATEPACRMASUCCESS.WARRANTY_STATUS"/><!--Warranty Status--></td>
			                    <td>${m3347CreateROWRMAForm.warranty}</td>
			                  </tr>						
						 
	                  
	
	                </tbody>
	              </table>
	            </div>
	        </div>
	          <div class="col-md-12">
	                <h3 class="box-title text-danger"><mtag:message key="WEB.M3230REGISTERPRODUCT.STEP_2"/><!--Step 2:-->
								<mtag:message key="WEB.SERVICE_REQUEST" />
	                 	<mtag:message key="WEB.M3340CREATERRMASHIPMENT.REPORT"/> <!-- Report --></h3>
	                <div class="col-lg-12">
	            <div class="table-responsive">
	              <table class="table">
	                <tbody>
	                  <tr>
	                    <td class="col-lg-4"><mtag:message key="WEB.M3340CREATEPACRMASUCCESS.PROBLEM_DESCRIPTION"/><!--Problem description--></td>
	                    <td>${m3347CreateROWRMAForm.problemDescription}</td>
	                  </tr>
						<tr>
							<td><mtag:message key="WEB.M3340CREATERMACONFIRMATION.ACCESSORIES"/><!--Accessories--></td>
							<td><c:if test="${not empty m3347CreateROWRMAForm.accList}">
									<c:forEach items="${m3347CreateROWRMAForm.accList}" var="item" varStatus="itemIndex">
															<label class="checkbox-inline"> <form:checkbox path="accItem" disabled="true"
																	value="${item.value}" />${item.label}
										</label>
									</c:forEach>
								</c:if>
							</td>
						</tr>
						 
	                  <tr>
	                    <td><mtag:message key="WEB.M3340CREATERMACONFIRMATION.NOTES_ENTERED"/><!--Notes Entered--></td>
	                    <td>${m3347CreateROWRMAForm.problemNotes}</td>
	                  </tr>
	                  <tr>
	                    <td><mtag:message key="WEB.M3340CREATEPACRMASUCCESS.WINDOWS_USERNAME"/><!--Windows Username--></td>
	                    <td>${m3347CreateROWRMAForm.windowsUsername}</td>
	                  </tr>
	                  <tr>
	                    <td><mtag:message key="WEB.M3340CREATEPACRMASUCCESS.WINDOWS_PASSWORD"/><!--Windows Password--></td>
	                    <td>${m3347CreateROWRMAForm.windowsPassword}</td>
	                  </tr>
	                </tbody>
	              </table>
	            </div>
	        </div>
	        </div>        
	        </div>
				<div class="col-md-12">
			          <h3 class="box-title text-danger"><mtag:message key="WEB.M3340CREATERRMASHIPMENT.SHIPPING_ADDRESS"/>
			              <!-- Step 3: Shipping Address Information --></h3>
			          <div class="col-lg-12">
			          <div class="table-responsive">
			            <table class="table">
			              <tbody>
			                <tr>
			                  <td class="col-lg-4"><mtag:message key="WEB.M3210CREATEPARTSORDERCONFIRMATION.CONTACT_NAME"/><!--Contact Name--></td>
			                  <td>${m3347CreateROWRMAForm.contactName}</td>
			                </tr>
			                <tr>
			                  <td><mtag:message key="WEB.M3210CREATEPARTSORDERCONFIRMATION.CONTACT_PHONE"/><!--Contact Phone--></td>
			                  <td>${m3347CreateROWRMAForm.phone}</td>
			                </tr>
			                <tr>
			                  <td><mtag:message key="WEB.M3210CREATEPARTSORDERCONFIRMATION.CONTACT_EMAIL"/><!--Contact Email--></td>
			                  <td>${m3347CreateROWRMAForm.email}</td>
			                </tr>
			                <tr>
			                  <td><mtag:message key="WEB.M1190GUSAUSERADDRESS.COMPANY_NAME"/><!--Company Name--></td>
			                  <td>${m3347CreateROWRMAForm.companyName}</td>
			                </tr>
					<tr>
						<td><mtag:message key="WEB.M1190GUSAUSERADDRESS.COUNTRY"/><!--Country--> </td>
						<td>${m3347CreateROWRMAForm.country}</td>
					</tr>
					<tr>
						<td> <mtag:message key="WEB.M1190GUSAUSERADDRESS.ADDRESS_1"/><!--Address1--></td>
						<td>${m3347CreateROWRMAForm.address1}</td>
					</tr>
					<tr>
						<td> <mtag:message key="WEB.M1110ADDMODIFYBRANCH.ADDRESS_2"/><!--Address2--></td>
						<td>${m3347CreateROWRMAForm.address2}</td>
					</tr>
					<tr>
						<td><mtag:message key="WEB.M1190GUSAUSERADDRESS.CITY"/><!--City--> </td>
						<td>${m3347CreateROWRMAForm.city}</td>
					</tr>
					<tr>
						<td><mtag:message key="WEB.M1110ADDMODIFYBRANCH.STATE/PROVINCE"/><!-- State/Province --></td>
						<td> ${m3347CreateROWRMAForm.state}</td>
					</tr>
					<tr>
						<td> <mtag:message key="WEB.M3210CREATEPARTSORDERCONFIRMATION.POSTAL_CODE"/><!--Postal code--></td>
						<td>${m3347CreateROWRMAForm.postalcode}</td>
					</tr>                  
			              
			              </tbody>
			            </table>
			          </div>
			      </div>
			      </div>
	
				<div class="col-md-12">
				      <h3 class="box-title text-danger"><mtag:message key="WEB.M3340CREATERRMASHIPMENT.SHIPPMENT_FEE"/>
				         <!-- Step 4: Shipment Info &amp; Fee --></h3>
				     <div class="col-lg-12">
				 <div class="table-responsive">
				   <table class="table">
				     <tbody>
				       <tr>
				         <td class="col-lg-4"><!-- Shipment Service --><mtag:message key="WEB.M3340CREATERRMASHIPMENT.SHIPPMENT_SERVICE"/></td>
				         <td>
				             <c:choose>
				                 <c:when test="${m3347CreateROWRMAForm.shipService=='RTB'}"><mtag:message key="WEB.M3340CREATERRMASHIPMENT.RETURN_SHIPPED_FROM" /></c:when>
				                 <c:when test="${m3347CreateROWRMAForm.shipService=='CAR'}"><mtag:message key="WEB.M3340CREATERMASHIPMENT.CAR" /></c:when>
				             </c:choose>
				         </td>
				       </tr>
				       <c:if test="${m3347CreateROWRMAForm.shipService=='PAC' || m3347CreateROWRMAForm.shipService=='CAR'}">
				            <tr>
				<td colspan="2"> <!-- Pickup Address: -->
				<mtag:message key="WEB.M3340CREATERRMASHIPMENT.PICKUP_ADDRESS"/>
				${m3347CreateROWRMAForm.pickupCompanyName} <br>
				${m3347CreateROWRMAForm.pickupAddress1} <br>
				<c:if test="${not empty m3347CreateROWRMAForm.pickupAddress2}">${m3347CreateROWRMAForm.pickupAddress2}<br></c:if>
				${m3347CreateROWRMAForm.pickupCity}  ${m3347CreateROWRMAForm.pickupState}, ${m3347CreateROWRMAForm.pickupPostalcode}<br>
				${m3347CreateROWRMAForm.pickupCountry}<br>
				<br>
				<mtag:message key="WEB.M3340CREATERRMASHIPMENT.PICKUP_CONTACT"/><!-- Pickup Contact: --> ${m3347CreateROWRMAForm.pickupContactName}/${m3347CreateROWRMAForm.pickupPhone}
					</td>
				</tr>
				             </c:if>
				
				       <c:if test="${not empty m3347CreateROWRMAForm.totalFee}">
							<tr>
								<td><label class="lead"><mtag:message key="WEB.SERVICE_REQUEST" /> 
									<mtag:message key="WEB.M3347_CREATE_ROWRMA_PROBLEM.ESTIMATED_FEE" />
										<!-- Estimated Fee: --></label></td>
								<td><label class="lead" id="lblTotalFee">${m3347CreateROWRMAForm.currencyName} ${m3347CreateROWRMAForm.totalFee}</label></td>
							</tr>

						</c:if>
				        <c:if test="${not empty  m3347CreateROWRMAForm.tpmList}">
				        	<tr>
								<td><mtag:message key="WEB.RepairCenterAddress" /></td>
								<td>
									<c:forEach var="tpmItem" items="${m3347CreateROWRMAForm.tpmList }">
										<input type="radio" class="validate[required] radio" name="tpmId" value="${tpmItem.TPM_ID}" /> ${tpmItem.TPM_NAME} - ${tpmItem.SHIP_ADDRESS} <br/>
									</c:forEach>
								</td>
							</tr>
						</c:if>	
				        
				       </tbody>
				      </table>
				    </div>
				</div>
				</div>
				<div class="col-md-12">
					<div class="col-lg-12">
					<div class="wizard-buttons">
						<a class="wizard-back" href="javascript:return;"   role="button" onclick="gotoPrevPage()">
							<mtag:message key="WEB.M3340CREATERMAPROBLEM.BACK"/><!--Back--></a> &nbsp;
					<button type="submit" name="btnFinish" id="btnFinish"
						class="btn btn-danger " >
						<mtag:message key="WEB.SAVE_AND_FINISH"/>
						</button>
					</div>
				    </div>        
				             
	        	</div>
            </div>
          						</div>
                           
									
									</div>
															<form:hidden path="method" id="method" value="finishRMA" />
															<form:hidden path="formEncode" id="formEncode" />
														</form:form>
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
		$('#liConfirmTab').addClass('current');
	</script>
</body>
</html>