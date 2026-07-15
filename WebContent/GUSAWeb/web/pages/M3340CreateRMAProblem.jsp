
<%@ include file="/Header/TagHeader.jsp"%>
<html>
<c:if test="${is_KA=='Y'}">
<%@ include file="/GUSAWeb/web/kasp_header/kasp_WebHead.jsp"%>
</c:if>
<c:if test="${is_KA!='Y'}">
<%@ include file="/GUSAWeb/web/header/WebHead.jsp"%>
</c:if>

<body class="fix-sidebar">
<%@ include file="/Header/JQuerySelectBox.jsp"%>
<%@ include file="/Header/JQueryValidationHeader.jsp"%>
<script type="text/javascript">

//init validator
var initProblem=true;
var initSecondProblem=true;
jQuery(document).ready(function() {
	jQuery("#m3340CreateRMAForm").validationEngine();
	updateProblemList('','');
	// show picture if already uploaded
	if($('#pictureFileId').val() && $('#pictureFileName').val() ){
		var picHtml = 'File: '+ $('#pictureFileName').val()
			+ '<input type="button" class="btn btn-danger" value="remove" onclick="removePicture()">'
		$('#divPicture').html(picHtml)
	}

	$("#m3340CreateRMAForm").bind("jqv.form.result", function(event , errorFound){
		if(!errorFound){
			$('#problemPicture').remove();
		}
	})
});

var gProblemList=null;
var gSecondProblemList=null;
function updateProblemList(problemCtrlId, primaryFault){
	//clear price
	$('#lbTotalPrice').text('');
	if(problemCtrlId.startsWith('second'))
		gSecondProblemList=null;
	else
		gProblemList=null;
	var problemCtrl=$('#'+problemCtrlId).empty();
	problemCtrl.append("<option value=''>Please Select</option>");
	// if(primaryFault!=""){
		//update problem list
		var param = {
				method : "getProblemList",
				primaryFaultArea: primaryFault,
				country: '${org_country}',
				pn: '${m3340CreateRMAForm.pn}',
				specialSerialNumber:$('#specialSerialNumber').val()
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
	        		var theProblemList=data.problemList;
	        		if(problemCtrlId.startsWith('second'))
						gSecondProblemList=theProblemList;
					else
						gProblemList=theProblemList;
	        		if(theProblemList){
	        			var oldSymCode = "";
		        		for(var iPtr=0;iPtr<theProblemList.length;iPtr++){
		        			if(oldSymCode!=theProblemList[iPtr].SYMPTOM_CODE){
		        				problemCtrl.append("<option value='" + theProblemList[iPtr].SYMPTOM_CODE+ "'>" + theProblemList[iPtr].SYMPTOM + "</option>");
		        				oldSymCode=theProblemList[iPtr].SYMPTOM_CODE;
		        			}
		        		}
		        		// update the list
		        		$('#'+problemCtrlId).trigger('liszt:updated');

		        		//init problem
		        		if(initProblem){
							if(!problemCtrlId.startsWith('second')){
								problemCtrl.val('${m3340CreateRMAForm.problemCode}');
								changeProblemCode();
		        				initProblem=false;
		        			}
		        		}
		        		if(initSecondProblem){
							if(problemCtrlId.startsWith('second')){
								problemCtrl.val('${m3340CreateRMAForm.secondProblemCode}');
								changeProblemCode();
		        				initSecondProblem=false;
		        			}
		        		}
						if(!initSecondProblem)
							changeProblemCode();
	        		}
	        	}
	        },
		    async:false
		  });
	// }
	// else{
	//	if(!initSecondProblem)
	//		changeProblemCode();
	//}

}
//show price if it is oow
function changeProblemCode(){
	//show price
	if($('#lbTotalPrice').length>0){
		$('#lbTotalPrice').text('');
		if(gProblemList!=null){
            var totalPrice = 0.0;
            var problemCode = new String($('#problemCode').val());
			//get problem code
			$('#primaryPrice').text('');
			for(var iPtr=0;iPtr<gProblemList.length;iPtr++){
				var item = gProblemList[iPtr];
				if(item.SYMPTOM_CODE==problemCode && 
						item.CURRENCY_ID==$('#currency').val()){
					var price = new Number(item.PRICE);
					$('#primaryPrice').text('Price: '+price.toFixed(2));
					totalPrice +=price;
					break;
				}
			}
            var problemCode =$('#secondProblemCode').val();
			//get problem code
			if(problemCode){
				problemCode = new String(problemCode);
                for(var iPtr=0;iPtr<gProblemList.length;iPtr++){
                    var item = gProblemList[iPtr];
                    if(item.SYMPTOM_CODE==problemCode &&
                            item.CURRENCY_ID==$('#currency').val()){
                        var price = new Number(item.PRICE);
                        $('#secondPrice').text('Price: '+price.toFixed(2));
                        totalPrice +=price;
                        break;
                    }
                }
			}
            $('#lbTotalPrice').text(totalPrice.toFixed(2));//round to 2 digits
		}
	}
}

// show/hide button spanUpload if problemPicture has file or not
function problemPictureChanged(){
	if($('#problemPicture')[0].files.length > 0 && !$('#pictureFileId').val())
		$('#spanUpload').show()
	else
		$('#spanUpload').hide()
}
//upload picture to DB
function uploadPicture() {

	var files = $('#problemPicture')[0].files
	if(files.length>0) {
		const maxFileSize = 10 * 1024 * 1024; // 10MB in bytes
		// check file size
		if(files[0].size > maxFileSize){
			swal('Problem', 'File size exceeds the limit of ' +maxFileSize / (1024 * 1024) + ' MB');
			return;
		}

		var fd = new FormData();
		fd.append("method", "uploadPicture");
		fd.append("problemPicture",files[0]);
		// showLoading();
		var fadeOutLoading = function (){$(".preloader").fadeOut();}
		$(".preloader").fadeIn();
		callJQueryAjaxUpload("m3340CreateRMAAction", fd, uploadPictureBack,null,200000,fadeOutLoading);
	}
}

// processing after file has been uploaded
function uploadPictureBack(data)
{
	// hideLoading();
	$(".preloader").fadeOut();
	if(!data.success){
		swal('Problem', 'Failed to upload File');
	}
	else {
		// set picture file id
		$('#pictureFileId').val( data.pictureFileId)
		$('#pictureFileName').val( data.pictureFileName)

		var picHtml = 'File: '+ data.pictureFileName  + '<input type="button" class="btn btn-danger" value="remove" onclick="removePicture()">'
		$('#divPicture').html(picHtml)
		// hide upload button
		problemPictureChanged();
	}
}

function removePicture(){
	$('#divPicture').html('')
	$('#pictureFileId').val( '')
	$('#pictureFileName').val( '')
	// show/hide upload button
	problemPictureChanged();
}

function gotoNextPage(){
	//check problemCode since it can't be validated by engine
	if(''==$('#problemCode').val())
	{
		swal('Problem', 'Please select a problem to continue');
		return false;
	}
	$('#problemPicture').remove();
	$('#method').val('layoutAddress');
	$('#m3340CreateRMAForm').submit();
}
function gotoPrevPage(){

	$('#method').val('layoutProduct');
	$('#problemPicture').remove();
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
							<li><a href="../"><!--  Home --> <mtag:message key="WEB.M1110ADDMODIFYBRANCH.HOME" /></a></li>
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

								<form:form action="/m3340CreateRMAAction" id="m3340CreateRMAForm" class="form-horizontal" method="post"  >
									<div class="wizard-content">
										<div class="wizard-pane active" role="tabpanel">
											<div class="form-group">

												<div class="col-md-10 text-left">
													<h3 class="box-title m-b-0"> <!-- Report a Problem --><mtag:message key="WEB.M3340CREATERRMAPROBLEM.REPORT_A_PROBLEM" /></h3>
													<p class="text-muted m-b-30 font-13">
														<mtag:message key="WEB.M3340CREATERMAPROBLEM.CHOOSE_YOUR_PROBLEM" />
														<!-- Please Tell us what issue on your products.  -->
														<code><!-- * must required --><mtag:message key="WEB.M3210CREATEPARTSORDERADDRESS.MUST_REQUIRED" /> </code>
													</p>

													<div class="row">
														<div class="col-sm-12 col-xs-12">
															<c:if test="${m3340CreateRMAForm.funcId!='M3341'}">
																<!--div class="form-group">
																	<label class="control-label col-md-3"> *-- Primary Fault --<mtag:message key="WEB.M3340CREATERRMAPROBLEM.FAULT" /> </label>
																	<div class="col-md-7">
																		<form:select path="primaryFaultArea" onchange="updateProblemList('problemCode', this.value)"
																			class="validate[required] form-control" id="primaryFaultArea">

																			<form:options items="${faultAreaList}" itemValue="value" itemLabel="label" />
																		</form:select>
																	</div>
																</div -->
																<div class="form-group">
																	<label class="control-label col-md-3"> *<!-- Problem --><mtag:message key="WEB.M3340CREATERRMAPROBLEM.FAULT" />/<mtag:message key="WEB.M3340CREATERRMAPROBLEM.PROBLEM" /> </label>
																	<div class="col-md-7">
																		<form:select path="problemCode"  class="validate[required] form-control  chzn-select " onchange="changeProblemCode();" id="problemCode">
																			<form:options items="${problemList}" itemValue="value" itemLabel="label" />
																		</form:select>
																	</div>
																	<span class="col-md-2" id="primaryPrice"></span>
																</div>
                                                                <!--div class="form-group">
                                                                    <label class="control-label col-md-3"> -- Secondary Fault --<mtag:message key="WEB.M3340CREATERRMAPROBLEM.2ND_FAULT" /> </label>
                                                                    <div class="col-md-7">
                                                                        <form:select path="secondFaultArea" onchange="updateProblemList('secondProblemCode',this.value)"
                                                                                     class="form-control" id="secondFaultArea">
                                                                            
                                                                            <form:options items="${faultAreaList}" itemValue="value" itemLabel="label" />
                                                                        </form:select>
                                                                    </div>
                                                                </div-->
                                                                <div class="form-group">
                                                                    <label class="control-label col-md-3"> <!-- Secondary Problem --><mtag:message key="WEB.M3340CREATERRMAPROBLEM.2ND_FAULT" />/<mtag:message key="WEB.M3340CREATERRMAPROBLEM.PROBLEM" /> </label>
                                                                    <div class="col-md-7">
                                                                        <form:select path="secondProblemCode"  class="form-control  chzn-select " onchange="changeProblemCode();" id="secondProblemCode">
                                                                            <form:options items="${problemList}" itemValue="value" itemLabel="label" />
                                                                        </form:select>
                                                                    </div>

																	<span class="col-md-2" id="secondPrice"></span>
                                                                </div>
																<c:if test="${m3340CreateRMAForm.funcId!='M3341' and m3340CreateRMAForm.warrantyId=='1'}">
																<div class="col-md-offset-3">
																	<h2><!-- Total: --><mtag:message key="WEB.M3340CREATERRMAPROBLEM.TOTAL" />
                                                                            <form:select path="currency" id="currency" onchange="changeProblemCode()">
																				<form:options items="${currencyList}" itemValue="value" itemLabel="label" />
																			</form:select>
																			<span id="lbTotalPrice"></span></h2>
																</div>
																</c:if>

                                                                <div class="form-group">
                                                                    <label class="control-label col-md-3"> <mtag:message key="WEB.M3340CREATERRMAPROBLEM.ACCESORIES_FOR_REPAIR" /> <!-- Accesories Shipping with Device for Repair  --></label>
                                                                    <div class="col-md-9">
                                                                        <div class="checkbox-list">
                                                                            <c:if test="${not empty m3340CreateRMAForm.accList}">
                                                                                <c:forEach items="${m3340CreateRMAForm.accList}" var="item" varStatus="itemIndex">
                                                                                    <label class="checkbox-inline">
                                                                                    <form:checkbox path="accItem"
                                                                                        id="accItem${itemIndex.index}" value="${item.value}" /> ${item.label}</label>
                                                                                </c:forEach>
                                                                            </c:if>
                                                                        </div>
                                                                    </div>
                                                                </div>

																<div class="form-group">
																	<label class="control-label col-md-3"> *<mtag:message key="WEB.M3340CREATERRMAPROBLEM.REIMAGE_PERMISSION" /> </label>
																	<div class="col-md-9">
																		<label class="radio-inline" >
																			<form:radiobutton path="reImage" value="1" class=" validate[required]" />
																			<mtag:message key="WEB.M3340CREATERRMAPROBLEM.YES" />  </label>
																		<label class="radio-inline" ><form:radiobutton path="reImage" value="0" class=" validate[required]" />
																			<mtag:message key="WEB.M3340CREATERRMAPROBLEM.NO" />  </label>
																	</div>
																</div>
																<div class="form-group">
																	<label class="control-label col-md-3"> *<mtag:message key="WEB.M3340CREATERRMAPROBLEM.REBIOS_PERMISSION" /> </label>
																	<div class="col-md-9">
																		<label class="radio-inline" >
																			<form:radiobutton path="reBios" value="1" class=" validate[required]" />
																			<mtag:message key="WEB.M3340CREATERRMAPROBLEM.YES" />  </label>
																		<label class="radio-inline" >
																			<form:radiobutton path="reBios" value="0" class=" validate[required]" />
																			<mtag:message key="WEB.M3340CREATERRMAPROBLEM.NO" />  </label>
																	</div>
																</div>
																<div class="form-group">
																	<label class="control-label col-md-3"><mtag:message key="WEB.M3340CREATERRMAPROBLEM.REFERENCE_NO" /> <!-- Reference No. (optional) --> </label>
																	<div class="col-md-9">
																		<form:input path="customerRefNo" class=" form-control validate[maxSize[20]]" maxlength="20"/>
																	</div>
																</div>
															</c:if>
															<div class="form-group">
																<label class="control-label col-md-3"> *
																	<c:if test="${m3340CreateRMAForm.funcId!='M3341'}">
																		<mtag:message key="WEB.M3340CREATERRMAPROBLEM.PROBLEM" />
																	</c:if> 
																	<c:if test="${m3340CreateRMAForm.funcId=='M3341'}">
																		<mtag:message key="WEB.WEBTOP.UPGRADE" />
																	</c:if> <%-- ${m3340CreateRMAForm.funcId!='M3341'?'Problem':'Upgrade'} --%> <!-- Notes -->
																	<mtag:message key="WEB.M3340CREATERRMAPROBLEM.NOTES" /> </label>
																<div class="col-md-9">
																	<form:textarea class="validate[required,minSize[30],maxSize[500]] form-control "  path="problemNotes"/>
																</div>
															</div>
															<c:if test="${m3340CreateRMAForm.funcId!='M3341'}">
															<div class="form-group">
																<label class="control-label col-md-3"><mtag:message key="WEB.RMA.UPLOAD_PROBLEM_PICTURE"/>  </label>
																<div class="col-md-9">
																	<input type="file" style="display:inline-block;" id="problemPicture"   name="problemPicture" onchange="problemPictureChanged()"/>
																	<span id="spanUpload" style="display:none">
																		<input type="button" name="btnUpload" class="btn btn-danger" value='<mtag:message key="WEB.UPLOAD"/>' onclick="uploadPicture()">
																		<form:hidden id="pictureFileId" path="pictureFileId" />
																		<form:hidden id="pictureFileName" path="pictureFileName" />
																	</span>
																	<div id="divPicture">

																	</div>
																</div>
															</div>
															</c:if>
															<c:if test="${m3340CreateRMAForm.warrantyId=='0'}">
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
															<c:if test="${m3340CreateRMAForm.warrantyId=='1'}">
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
																	<form:input class="form-control" path="windowsUsername" id="windowsUserName" maxlength="100"/>
																</div>
															</div>


															<div class="form-group">
																<label class="control-label col-md-3"><mtag:message key="WEB.M3340CREATERRMAPROBLEM.WINDOWS_PASSWORD" /> <!-- Windows Password (optional) --> </label>
																<div class="col-md-9">
																	<form:input class="form-control" path="windowsPassword" id="windowsPassword"  maxlength="100"/>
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
									<form:hidden path="specialSerialNumber" id="specialSerialNumber" />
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
			<footer class="footer text-center"><!--  Copyright &copy; Getac Inc. All rights reserved.  --> <mtag:message key="WEB.CONTACT-APAC.COPRIGHT_RESERVED" /></footer>
		</div>
	</div>
	<script type="text/javascript">
		$('#liCreate${m3340CreateRMAForm.funcId!="M3341"?"RMA":"Upgrade"}').addClass('active');
		$('#liEnterSNTab').addClass('done');
		$('#liProblemTab').addClass('current');

		$(".chzn-select").chosen({search_contains: true});
		$(".chzn-select-deselect").chosen({
			allow_single_deselect : true,
			search_contains: true
		});
	</script>
</body>
</html>
