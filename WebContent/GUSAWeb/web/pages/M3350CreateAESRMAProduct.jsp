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
});	
 
	function searchSN(form) {
		$('#method').val('layoutProduct');
		$('#divUnitInfo').hide();
		$('#m3340CreateRMAForm').submit();
	}

	  
	function gotoProblemPage() {
		  

		$('#method').val('layoutProblem');
		$('#m3340CreateRMAForm').submit();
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
							<li><a href="../index.html">
									<!--  Home --> <mtag:message key="WEB.M1110ADDMODIFYBRANCH.HOME" />
							</a></li>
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

								<html:form action="/m3350CreateAESRMAAction.do" styleId="m3340CreateRMAForm"
									styleClass="form-horizontal form-inline" method="post">
									<div class="wizard-content">
										<div class="wizard-pane active" role="tabpanel">
											<div class="form-group">
												<label for="inputName1" class="control-label">
													<!-- Serial Number --> <mtag:message key="WEB.M1801SEARCHSN.SERIAL_NUMBER" />
												</label>
												<div class="input-group m-t-10">
													<html:text styleId="sn" property="sn" onchange="$('#divUnitInfo').hide();$('#docking_sn').hide();"
														styleClass="validate[required] form-control AUTO_UPPERCASE" />
													<span class="input-group-btn">
														<button type="button" onclick="searchSN(this.form)"
															class="btn waves-effect waves-light btn-danger btn-custom collapseble">
															<!--  Search -->
															<mtag:message key="WEB.M1801SEARCHSN.SEARCH" />
														</button>
													</span>

												</div>
												<c:if test="${not empty m3340CreateRMAForm.message}">
													<div class="errorMsgTxt">${m3340CreateRMAForm.message}</div>
												</c:if>
												<p>
													<span class="help-block"><a href="#" data-toggle="modal" data-target="#responsive-modal">
															<!--  How do
															I find my product serial number? --> <mtag:message key="WEB.M1801SEARCHSN.HOW_NUMBER" />
													</a> <!--a href="#">| Auto detect the product serial number.</a--></span>
												</p>
												<%@ include file="/GUSAWeb/web/header/DivFindSN.jsp"%>
												<!-- /.row -->

											</div>
											<c:if test="${not empty m3340CreateRMAForm.pn and empty m3340CreateRMAForm.message}">
												<div class="m-t-15 collapseblebox" id="divUnitInfo">
													<div class="well nonborder">
														<div class="successMessage"><mtag:message key="WEB.M3350AESRMA.AES_CONFIRMED" /></div>
														<div class="table-responsive">
															<table class="table ">
																<tbody>
																	<tr>
																		<td><label>
																				<!--   Model Number --> <mtag:message key="WEB.M3340CREATERMAPRODUCT.MODEL_NUMBER" />
																		</label></td>
																		<td>${m3340CreateRMAForm.model}</td>
																	</tr>
																	<tr>
																		<td><label> <!--  Manufactures Part Number --> <mtag:message
																					key="WEB.M3340CREATERMAPRODUCT.MANUFACTURES_PART_NUMBER" /></label></td>
																		<td>${m3340CreateRMAForm.pn}</td>
																	</tr>
																	<tr>
																		<td><label>
																				<!-- Warranty Expired On -->
																				<mtag:message key="WEB.M3340CREATERRMAPROBLEM.WARRANTY_EXPIRED" />
																		</label></td>
																		<td><fmt:formatDate type="date" value="${m3340CreateRMAForm.warrantyExpiryDate}" /></td>
																	</tr>
																	<tr>
																		<td><label> <!--  Warranty --> <mtag:message key="WEB.WEBTOP.WARRANTY" /></label></td>
																		<td>${m3340CreateRMAForm.warranty}</td>
																	</tr>



																	<tr>
																		<td colspan="2">
																			<!-- IW repair disclaimer-->

																			<p class="text-muted m-b-30 font-13">
																				<!-- I hereby verify the information provided is correct. -->
																				<mtag:message key="WEB.M3340CREATERMAPRODUCT.IHEREBY" />
																			</p>
																		</td>
																	</tr>



																	<tr>
																		<td></td>
																		<td>
																			<div style="margin: 10px 0 10px 0;" class="wizard-buttons">

																				<a role="button" class="wizard-next" onclick="gotoProblemPage()">
																					<!-- Next -->
																					<!--  Create --> <mtag:message key="WEB.M3210CREATEPARTSORDERADDRESS.NEXT" />
																				</a>
																			</div>
																		</td>
																	</tr>
																</tbody>
															</table>
														</div>


														<!-- /.box-->
													</div>
												</div>
											</c:if>

										</div>



									</div>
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
			<footer class="footer text-center">
				<!--  Copyright &copy; Getac Inc. All rights reserved. -->
				<mtag:message key="WEB.CONTACT-APAC.COPRIGHT_RESERVED" />
			</footer>
		</div>
	</div>
	<script type="text/javascript">
		$('#liCreateAESRMA').addClass('active');
		$('#liEnterSNTab').addClass('active current');
	</script>
</body>
</html>