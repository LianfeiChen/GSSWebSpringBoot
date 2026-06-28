
<%@ include file="/Header/TagHeader.jsp"%>
<html>
<c:if test="${isVideo=='true'}">
<%@ include file="/Video/header/WebHead.jsp"%>
</c:if>

<c:if test="${is_KA!='Y' and isVideo!='true'}">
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
	jQuery(document).ready(function() {
		jQuery("#m3344CreateAESRMAForm").validationEngine();
	});
	function searchSN(form){
		$('#method').val('layoutProduct');
		$('#divUnitInfo').hide();
		$(form).submit();
	}
	function searchBySystemSN(form){
		if(!$.trim($('#systemSn').val())){
			alert("please input system SN!");
			return;
		}
		searchSN(form);
	}
	function gotoProblemPage(form){
		$('#method').val('layoutProblem');
		$(form).submit();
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
<c:if test="${is_KA!='Y' and isVideo!='true'}">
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
												<label for="inputName1" class="control-label"><!--Serial Number --><mtag:message key="WEB.M1801SEARCHSN.SERIAL_NUMBER" /></label>
												<div class="input-group m-t-10">
													<html:text styleId="sn" property="sn" onchange="$('#divUnitInfo').hide();" styleClass="validate[required] form-control AUTO_UPPERCASE" />
													<span class="input-group-btn">
														<button type="button" onclick="searchSN(this.form)"
															class="btn waves-effect waves-light btn-danger btn-custom collapseble"><!--Search --><mtag:message key="WEB.M1801SEARCHSN.SEARCH" /></button>
													</span>

												</div>
												<c:if test="${not empty m3344CreateAESRMAForm.message}">
													<div class="text-danger">${m3344CreateAESRMAForm.message}</div>
												</c:if>
												<c:if test="${m3344CreateAESRMAForm.needSystemSN=='Y'}">
													<label for="inputName1" class="control-label">DVR Serial Number </label>
													<div class="input-group m-t-10">
														<html:text styleId="systemSn" property="systemSn" onchange="$('#divUnitInfo').hide();" 
															styleClass="form-control AUTO_UPPERCASE" />
														<span class="input-group-btn">
														<button type="button" onclick="searchBySystemSN(this.form)"
															class="btn waves-effect waves-light btn-danger btn-custom collapseble">Next</button>
														</span>
															
													</div>
												</c:if>

                                                <c:if test="${m3344CreateAESRMAForm.warrantyId=='1'}">
                                                    <div class="text-danger">Error: <br> CANNOT create Advance Exchange RMA for
                                                        this SERIAL NUMBER
                                                        because it is out of warranty. Please contact Getac Video Solutions sales team to place order.</div>
                                                </c:if>
                                                <c:if test="${m3344CreateAESRMAForm.warrantyId!='1'}">
												<c:if test="${not empty m3344CreateAESRMAForm.availableItems}">
													<br />
													<!-- /.row -->
													<div class="row">
														<c:if test="${m3344CreateAESRMAForm.warrantyId=='1'}">
														<div class="col-sm-12"> 
															<div class="table-responsive">
																<table class="table ">
																	<tr>
																		<td><label> Warranty Expired On </label></td>
																		<td><fmt:formatDate type="date" value="${m3344CreateAESRMAForm.warrantyExpiryDate}"/></td>
																	</tr>
																	<tr>
																		<td><label> Warranty </label></td>
																		<td>${m3344CreateAESRMAForm.warranty}</td>
																	</tr>
																	<tr>
																		<td colspan="2">
																			<p class="text-muted m-b-30 font-13">Your Getac Product is out of warranty and will require a
																				prepayment for repair/swap.  Getac will provide you with an quote for reference, and you may select whether to process further at your discretion.</p>
																			<h3 class="box-title m-b-0">EOL Disclaimer</h3>
																			<p class="text-muted m-b-30 font-13">
																				As to the EOL (End of life) units, Getac will not guarantee a timely repair due to lack of (or
																				limited volume of) materials . Please expect possible delay for returning EOL units .
																			</p>
																			<p class="text-muted m-b-30 font-13">I hereby verify the information provided is correct.</p>
	
																		</td>
																	</tr>
																	 
																</table>
															</div>													
														</div>
														</c:if>
													
														<div class="col-sm-12">
															<div class="white-box">
																<div class="table-responsive">
																	<table class="table product-overview" id="divUnitInfo">
																		<c:if test="${not empty m3344CreateAESRMAForm.systemSn}">
																		<tr>
																			<td><label>DVR Serial Number: ${m3344CreateAESRMAForm.systemSn}</label></td>
																		</tr>
																		</c:if>
																		<tr>
																			<td><label><mtag:message key="WEB.M3340CREATERMAPROBLEM.CHOOSE_ITEM" /> <!-- Please choose an item --></label></td>
																		</tr>
																		<c:forEach var="item" items="${m3344CreateAESRMAForm.availableItems}">
																			<tr>
																				<td>&nbsp; &nbsp; <input type="radio" style="display: inline-block;" name="chosenItem"
																					value="${item.ITEM_NUMBER}" class="validate[required] radio"
																					onclick="$('#chosenVRItemId').val('${item.VERETOS_ITEM_ID}')" />
																					<img src="${fn:replace(item.IMG_URL,'/WEB',ctx)}" width="72" height="72"/>
																					${item.ITEM_NAME}
																				</td>
																			</tr>
																		</c:forEach>
																		
																		<tr>
																			<td class="text-right"><input type="button" name="btnNext" class="btn waves-effect waves-light btn-danger btn-custom collapseble"
																				onclick="gotoProblemPage(this.form)" value="Next"></td>
																		</tr>
																	</table>
																</div>
															</div>
														</div>
													</div>
												</c:if>
                                                </c:if>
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
