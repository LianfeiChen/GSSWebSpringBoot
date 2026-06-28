<%@ include file="/Header/TagHeader.jsp"%>
<html>
<c:if test="${isVideo=='true'}">
<%@ include file="/Video/header/WebHead.jsp"%>
</c:if>

<c:if test="${isVideo!='true'}">
<%@ include file="/GUSAWeb/web/header/WebHead.jsp"%>
</c:if>


<body class="fix-sidebar">
	<%@ include file="/Header/JQueryValidationHeader.jsp"%>
	<style type="text/css">
	.product-overview > tbody > tr > td {
 	 	padding: 5px 8px;
	}
	</style>
	<script type="text/javascript">
	//init validator
	var gProblemList=null;		
	jQuery(document).ready(function() {
		jQuery("#m3344CreateAESRMAForm").validationEngine();
		getProblemList();
	});
	function gotoNextPage(){
		$('#method').val('layoutAddress');
		$('form').submit();
	}
	function gotoPrevPage(){

		$('#method').val('layoutProduct');
		$('form')[0].submit();
	}	
	
	function getProblemList(){
		//update problem list
		var param = {
			method : "getProblemList",
			chosenVRItemId: '${m3344CreateAESRMAForm.chosenVRItemId}'
		};
		//callJQueryAjax("m3344CreateAESRMAAction.do", param, callBackAddress, "Fail to Validate Address Detail!" );
		jQuery.ajax({
		    url: "m3344CreateAESRMAAction.do",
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
	        	}
	        },
		    async:false
		});
	}

	//load problem and price list
	//show price if it is oow
	function changeProblemCode(problemCode){
		//show price
		if($('#lbTotalPrice').length>0){
			$('#lbTotalPrice').text('');
			problemCode = new String(problemCode);
			if(problemCode!='' && gProblemList!=null){
				//get problem code
				for(var iPtr=0;iPtr<gProblemList.length;iPtr++){
					var item = gProblemList[iPtr];
					if(item.SYMPTOM_CODE==problemCode){
						var price = new Number(item.PRICE).toFixed(2);//round to 2 digits
						$('#lbTotalPrice').text(price);
						break;
					}
				}
			}
		}
	}
	
	</script>
	<!-- Preloader -->
	<div class="preloader">
		<div class="cssload-speeding-wheel"></div>
	</div>
	<div id="wrapper">

<c:if test="${isVideo=='true'}">
		<%@ include file="/Video/header/WebTop.jsp"%>
		<%@ include file="/Video/header/WebLeftNav.jsp"%>
</c:if>
<c:if test="${isVideo!='true'}">
		<%@ include file="/GUSAWeb/web/header/WebTop.jsp"%>
		<%@ include file="/GUSAWeb/web/header/WebLeftNav.jsp"%>
</c:if>

		<!-- page content -->
		<div id="page-wrapper">
			<div class="container-fluid">
				<div class="row bg-title">
					<div class="col-lg-4 col-md-4 col-sm-4 col-xs-12">
						<h4 class="page-title"><mtag:message key="WEB.M3344CREATEAESRMAPRODUCT.ADVANCED_EXCHANGE" /><!-- Video - Advanced Exchange --></h4>
					</div>
					<div class="col-lg-8 col-sm-8 col-md-8 col-xs-12">
						<ol class="breadcrumb">
							<li><a href="../index.html"><!-- Home --><mtag:message key="WEB.M1110ADDMODIFYBRANCH.HOME" /></a></li>
							<li class="active"><mtag:message key="WEB.M3344CREATEAESRMAPRODUCT.ADVANCED_EXCHANGE" /><!-- Video - Advanced Exchange --> </li>
						</ol>
					</div>
					<!-- /.col-lg-12 -->
				</div>
				<!-- .row -->
				<div class="row">
					<div class="col-sm-12">
						<div class="white-box">
							<div id="exampleValidator" class="wizard">

								<html:form action="/m3344CreateAESRMAAction.do" styleId="m3344CreateAESRMAForm"
									styleClass="form-horizontal" method="post">
									<div class="wizard-content">
										<div class="wizard-pane active" role="tabpanel">
											<div class="form-group">
												<div class="col-md-10 text-left">
													<h3 class="box-title m-b-0"><mtag:message key="WEB.M3340CREATERRMAPROBLEM.REPORT_A_PROBLEM" /></h3>
													<p class="text-muted m-b-30 font-13">
														<mtag:message key="WEB.M3340CREATERMAPROBLEM.REPORT_TELL_PRODUCTS" />
														<!-- Please Tell us what issue on your products.  -->
														<code><!-- * must required --><mtag:message key="WEB.M3210CREATEPARTSORDERADDRESS.MUST_REQUIRED" /> </code>
													</p>

													<div class="row">
														<div class="col-sm-12 col-xs-12">
															<label class="col-md-3"> *<mtag:message key="WEB.M3340CREATERRMAPROBLEM.PROBLEM" /> </label>
															<div class="col-md-9">
																<html:select property="problemCode" styleClass="validate[required] form-control"
																	onchange="changeProblemCode(this.value);" styleId="problemCode">
																	<html:optionsCollection property="problemList" />
																</html:select>
															</div>
														</div>
														<c:if test="${m3344CreateAESRMAForm.warrantyId=='1' }">
															<div class="col-sm-12 col-xs-12">
																<label class="col-md-3"><mtag:message key="WEB.M3340CREATERRMAPROBLEM.TOTAL" /> </label>
																<div class="col-md-9">
																	USD <span id="lbTotalPrice"></span>
																</div>
															</div>
														</c:if>
														<div class="col-sm-12 col-xs-12">
															<br/>
															<label >*<mtag:message key="WEB.M3340CREATERMAPROBLEM.ENTER_PROBLEM" />
															</label><br />
															<html:textarea styleClass="validate[required] form-control" property="problemNotes" />
														</div>
													</div>


											</div>
										</div>
											<div class="wizard-buttons">
												<a class="wizard-back" href="javascript:return;" role="button" onclick="gotoPrevPage()">
													<!--  Back --> <mtag:message key="WEB.M3340CREATERMAPROBLEM.BACK" />
												</a> &nbsp; <a role="button" href="javascript:return;" class="wizard-next" onclick="gotoNextPage()">
													<!--  Next --> <mtag:message key="WEB.M3210CREATEPARTSORDERADDRESS.NEXT" />
												</a>
											</div>
										</div>
									</div>
									<html:hidden property="method" styleId="method" />
									<html:hidden property="formEncode" styleId="formEncode" />
									<html:hidden property="chosenVRItemId" styleId="chosenVRItemId" />
								</html:form>
							</div>

						</div>
					</div>
				</div>
				<!-- /.row -->

			</div>
			<!-- /.container-fluid -->
			<footer class="footer text-center"><!-- Copyright &copy; Getac Inc. All rights reserved.--><mtag:message key="WEB.CONTACT-APAC.COPRIGHT_RESERVED" /> </footer>
		</div>
	</div>
	<script type="text/javascript">
		$('#liVeretos').addClass('active');
	</script>
</body>
</html>
