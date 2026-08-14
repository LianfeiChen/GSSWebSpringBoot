
<%@ include file="/Header/TagHeader.jsp"%>
<html>
<%@ include file="/GUSAWeb/web/header/WebHead.jsp"%>

<body class="fix-sidebar">
<%@ include file="/Header/JQueryValidationHeader.jsp"%>
<script type="text/javascript">

//init validator
var initProblem=true;
jQuery(document).ready(function() {
	jQuery("#m3347CreateROWRMAForm").validationEngine();
	if($('#primaryFaultArea').val() && 'other'!=$('#primaryFaultArea').val()){
		updateProblemList($('#primaryFaultArea').val());
	}

});

var gProblemList=null;
function updateProblemList(primaryFault){
	//clear price
	$('#lbTotalPrice').text('');
	//$('#btnSaveQuote').hide();
	var POWER_CATEGORY_ID="power";
	gProblemList=null;
	var problemCtrl=$('#problemCode').empty();
	problemCtrl.append("<option value=''>Please Select</option>");
	if(primaryFault!=""){
		//show problem message
		if(""==$('#problemCode').val()){
			$('#problemMessage').text('');//clear message
		}
		else if(POWER_CATEGORY_ID==primaryFault){
			$('#problemMessage').text('Power-Related Problem: Please include your A/C adaptor and power cord  when you ship your device.');
		}
		else{
			$('#problemMessage').text('Not a Power-related problem. Please do NOT include your A/C adapter and power cord when you ship your device.');
		}
		//update problem list
		var param = {
				method : "getProblemList",
				primaryFaultArea: primaryFault,
				country: '${org_country}',
				currency: $('#currency').val(),
				pn: '${m3347CreateROWRMAForm.pn}',
			};
		jQuery.ajax({
		    url: "m3340CreateRMAAction",
		    type: "post",
	        dataType: "json",
	        data: param,
	        timeout:  20000,
	        error: function(data) {
	        	alert("Fail to get problem list!");
	        	bRet = false;
	        },
	        success: function(data, status) {
	        	if(data.success){
	        		//update list
	        		gProblemList=data.problemList;
	        		if(gProblemList){
	        			var oldSymCode = "";
		        		for(var iPtr=0;iPtr<gProblemList.length;iPtr++){
		        			if(oldSymCode!=gProblemList[iPtr].SYMPTOM_CODE){
		        				problemCtrl.append("<option value='" + gProblemList[iPtr].SYMPTOM_CODE+ "'>" + gProblemList[iPtr].SYMPTOM + "</option>");
		        				oldSymCode=gProblemList[iPtr].SYMPTOM_CODE;
		        			}
		        		}

		        		//init problem
		        		if(initProblem){
		        			$('#problemCode').val('${m3347CreateROWRMAForm.problemCode}');
		        			initProblem=false;
		        		}
	        		}
	        	}
	        },
		    async:false
		  });
	}

}
//show price if it is oow
function changeProblemCode(problemCode){
	//show price
	if($('#lbTotalPrice').length>0){
		$('#lbTotalPrice').text('');
		problemCode = new String(problemCode);
		if(gProblemList!=null){
			//get problem code
			for(var iPtr=0;iPtr<gProblemList.length;iPtr++){
				var item = gProblemList[iPtr];
				if(item.SYMPTOM_CODE==problemCode && 
						item.CURRENCY_ID==$('#currency').val()){
					var price = new Number(item.PRICE).toFixed(2);//round to 2 digits
					$('#lbTotalPrice').text(price);
					//$('#btnSaveQuote').show();
					break;
				}
			}

		}
	}
}


function gotoNextPage(){

	$('#method').val('layoutAddress');
	$('#m3347CreateROWRMAForm').submit();
}
function gotoPrevPage(){

	$('#method').val('layoutProduct');
	$('#m3347CreateROWRMAForm')[0].submit();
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
						<h4 class="page-title">
								<mtag:message key="WEB.M1801SEARCHSN.CREATE_MRA" />
						</h4>
					</div>
					<div class="col-lg-9 col-sm-8 col-md-8 col-xs-12">
						<ol class="breadcrumb">
							<li><a href="../index.html"><!--  Home --> <mtag:message key="WEB.M1110ADDMODIFYBRANCH.HOME" /></a></li>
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
											<div class="form-group">

												<div class="col-md-10 text-left">
													<h3 class="box-title m-b-0"> <!-- Report a Problem --><mtag:message key="WEB.M3340CREATERRMAPROBLEM.REPORT_A_PROBLEM" /></h3>
													<p class="text-muted m-b-30 font-13">
														<mtag:message key="WEB.M3340CREATERMAPROBLEM.REPORT_TELL_PRODUCTS" />
														<!-- Please Tell us what issue on your products.  -->
														<code><!-- * must required --><mtag:message key="WEB.M3210CREATEPARTSORDERADDRESS.MUST_REQUIRED" /> </code>
													</p>

													<div class="row">
														<div class="col-sm-12 col-xs-12">
																<div class="form-group">
																	<label class="control-label col-md-3"> *<!-- Primary Fault --><mtag:message key="WEB.M3340CREATERRMAPROBLEM.FAULT" /> </label>
																	<div class="col-md-9">
																								<form:select path="primaryFaultArea" onchange="updateProblemList(this.value)"
																									cssClass="validate[required] form-control" id="primaryFaultArea">
																									<form:options items="${m3347CreateROWRMAForm.faultAreaList}" itemValue="value" itemLabel="label" />
																								</form:select>
																	</div>
																</div>
																<div class="form-group">
																	<label class="control-label col-md-3"> *<!-- Problem --><mtag:message key="WEB.M3340CREATERRMAPROBLEM.PROBLEM" /> </label>
																	<div class="col-md-9">
																								<form:select path="problemCode" cssClass="validate[required] form-control" onchange="changeProblemCode(this.value);" id="problemCode">
																									<form:options items="${m3347CreateROWRMAForm.problemList}" itemValue="value" itemLabel="label" />
																								</form:select>
																	</div>
																</div>
																<c:if test="${m3347CreateROWRMAForm.warrantyId=='1'}">
																<div class="col-md-offset-3">
																	<h2><!-- Total: --><mtag:message key="WEB.M3347_CREATE_ROWRMA_PROBLEM.ESTIMATED_FEE" />
																	<input type="hidden" name="currency" id="currency" value="2" />
                                                                    ${m3347CreateROWRMAForm.currencyName}<span id="lbTotalPrice"></span></h2>
																</div>
																</c:if>
																<div class="form-group">
																	<div class="col-md-12">
																		<div class="form-group">
																			<label class="control-label col-md-3"> <mtag:message key="WEB.M3340CREATERRMAPROBLEM.ACCESORIES_FOR_REPAIR" /> <!-- Accesories Shipping with Device for Repair  --></label>
																			<div class="col-md-9">
																				<div class="checkbox-list">
																					<c:if test="${not empty m3347CreateROWRMAForm.accList}">
																						<c:forEach items="${m3347CreateROWRMAForm.accList}" var="item" varStatus="itemIndex">
																																			<label class="checkbox-inline">
																																			<form:checkbox path="accItem"
																																				id="accItem${itemIndex.index}" value="${item.value}" /> ${item.label}</label>
																						</c:forEach>
																					</c:if>
																				</div>
																			</div>
																		</div>
																	</div>
																</div>
																<div class="form-group">
																	<label class="control-label col-md-3"> *<mtag:message key="WEB.M3340CREATERRMAPROBLEM.REIMAGE_PERMISSION" /> </label>
																	<div class="col-md-9">
																		<label class="radio-inline" ><input type="radio" name="reImage" value="1" class=" validate[required]"> <mtag:message key="WEB.M3340CREATERRMAPROBLEM.YES" />  </label>
																		<label class="radio-inline" ><input type="radio" name="reImage" value="0" class=" validate[required]"> <mtag:message key="WEB.M3340CREATERRMAPROBLEM.NO" />  </label>
																	</div>
																</div>
																<div class="form-group">
																	<label class="control-label col-md-3"> *<mtag:message key="WEB.M3340CREATERRMAPROBLEM.REBIOS_PERMISSION" /> </label>
																	<div class="col-md-9">
																		<label class="radio-inline" ><input type="radio" name="reBios" value="1" class=" validate[required]"> <mtag:message key="WEB.M3340CREATERRMAPROBLEM.YES" />  </label>
																		<label class="radio-inline" ><input type="radio" name="reBios" value="0" class=" validate[required]"> <mtag:message key="WEB.M3340CREATERRMAPROBLEM.NO" />  </label>
																	</div>
																</div>
																<div class="form-group">
																	<label class="control-label col-md-3"><mtag:message key="WEB.M3340CREATERRMAPROBLEM.REFERENCE_NO" /> <!-- Reference No. (optional) --> </label>
																	<div class="col-md-9">
																								<form:input path="customerRefNo" cssClass=" form-control validate[maxSize[20]]" maxlength="20"/>
																	</div>
																</div>
															<div class="form-group">
																<label class="control-label col-md-3"> *
																	<mtag:message key="WEB.M3340CREATERRMAPROBLEM.PROBLEM" />
																	<mtag:message key="WEB.M3340CREATERRMAPROBLEM.NOTES" /> </label>
																<div class="col-md-9">
																							<form:textarea cssClass="validate[required,maxSize[500]] form-control "  path="problemNotes"/>
																</div>
															</div>
															<c:if test="${m3347CreateROWRMAForm.warrantyId=='0'}">
																<!-- IW repair disclaimer-->
																<h3 class="box-title m-b-0"><!-- Disclaimer --><mtag:message key="WEB.M1801SEARCHSN.DISCLAIMER" /></h3>
																<p class="text-muted m-b-30 font-13"><mtag:message key="WEB.M3340CREATERRMAPROBLEM.TO_YOU_THE_YOU_REQUEST" /> <!-- To protect your data from any loss and damages, you shall back up
																	your personal data before returning the Product(s). Getac assumes no liability for any loss or damages
																	of data in connection with, or arising out of, the services (including but not limited to test
																	performance and repair) you hereby request. --></p>
																<h3 class="box-title m-b-0"><!-- Notice--> <mtag:message key="WEB.M1801SEARCHSN.NOTICE" /></h3>
																<p class="text-muted m-b-30 font-13"><mtag:message key="WEB.M3340CREATERRMAPROBLEM.TO_YOU_YOU_FOR" /><!-- To achieve the best result for repair, Getac will conduct
																	necessary test(s) for root cause determination. Should there be any discrepancy between root cause
																	found by Getac and the problem stated hereunder, you hereby authorize Getac's personnel to contact you,
																	based on the personal information provided hereunder, for your further instruction. --></p>
															</c:if>
															<c:if test="${m3347CreateROWRMAForm.warrantyId=='1'}">
																<!-- OOW repair disclaimer-->
																<h3 class="box-title m-b-0"><!--  Disclaimer --> <mtag:message key="WEB.M1801SEARCHSN.DISCLAIMER" /></h3>
																<p class="text-muted m-b-30 font-13"> <mtag:message key="WEB.M3340CREATERRMAPROBLEM.TO_YOU_THE_YOU_REQUEST" /><!-- To protect your data from any loss and damages, you shall back up
																	your personal data before returning the Product(s). Getac assumes no liability for any loss or damages
																	of data in connection with, or arising out of, the services (including but not limited to test
																	performance and repair) you hereby request. --> </p>
																<h3 class="box-title m-b-0"><!--  Notice --> <mtag:message key="WEB.M1801SEARCHSN.NOTICE" /></h3>
																<p class="text-muted m-b-30 font-13"><mtag:message key="WEB.M3340CREATERRMAPROBLEM.THE_PLEASE_FURTHER" /><!--  The costs for out-of-warranty repair revealed hereunder are for
																	estimate only. To resume product's normal function, some additional services may be required, and
																	therefore Getac will suspend all repairs until your further instructions are made. Please be advised
																	that such additional services may require extra payment, and you may request Getac to return the
																	Product if you select not to process further.--> <%-- <mtag:message key="WEB.M1110ADDMODIFYUSER.CREATE" /> --%></p>
															</c:if>

															<hr>

															<h3 class="box-title m-b-0"><mtag:message key="WEB.M3340CREATERRMAPROBLEM.WINDOWS_LOGIN_AND_PASSWORD" /> <!-- Windows Login And Password --> </h3>
															<p class="text-muted m-b-30 font-13"> <mtag:message key="WEB.M3340CREATERRMAPROBLEM.PROVIDING_GENERIC_REPAIR" /> <!-- Providing customer windows login and password allows the
																service technicians to test this product with the original hard drive. The login credentials will only
																be viewed by the service technicians. It would be considered best practice to change the password to something generic. Please be aware,
																should the windows login/password not be provided, it may lead to delays in processing your service
																request/upgrade/repair. --> </p>


															<div class="form-group">
																<label class="control-label col-md-3"><mtag:message key="WEB.M3340CREATERRMAPROBLEM.WINDOWS_USERNAME" /><!-- Windows Username (optional)  --></label>
																<div class="col-md-9">
																				<form:input cssClass="form-control" path="windowsUsername" id="windowsUserName" maxlength="100"/>
																</div>
															</div>


															<div class="form-group">
																<label class="control-label col-md-3"><mtag:message key="WEB.M3340CREATERRMAPROBLEM.WINDOWS_PASSWORD" /> <!-- Windows Password (optional) --> </label>
																<div class="col-md-9">
																				<form:input cssClass="form-control" path="windowsPassword" id="windowsPassword"  maxlength="100"/>
																</div>
															</div>

															<div class="wizard-buttons">
																<a class="wizard-back" href="javascript:return;"   role="button" onclick="gotoPrevPage()"><!--  Back --> <mtag:message key="WEB.M3340CREATERMAPROBLEM.BACK" /></a> &nbsp;
																<a role="button" href="javascript:return;"  class="wizard-next" onclick="gotoNextPage()"><!--  Next --> <mtag:message key="WEB.M3210CREATEPARTSORDERADDRESS.NEXT" /></a>
															</div>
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
			<footer class="footer text-center"><!--  Copyright &copy; Getac Inc. All rights reserved.  --> <mtag:message key="WEB.CONTACT-APAC.COPRIGHT_RESERVED" /></footer>
		</div>
	</div>
	<script type="text/javascript">
		$('#liCreateRMA').addClass('active');
		$('#liEnterSNTab').addClass('done');
		$('#liProblemTab').addClass('current');
	</script>
</body>
</html>
