
<%@ include file="/Header/TagHeader.jsp"%>
<html>
<%@ include file="/GUSAWeb/web/header/WebHead.jsp"%>


<body class="fix-sidebar">
	<%@ include file="/Header/JQueryValidationHeader.jsp"%>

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
	function gotoAddressPage(form){
		$('#method').val('layoutAddress');
		$(form).submit();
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
					<div class="col-lg-4 col-md-4 col-sm-4 col-xs-12">
						<h4 class="page-title"><mtag:message key="WEB.M3344CREATEAESRMAADDRESS.CREATE" /></h4>
					</div>
					<div class="col-lg-8 col-sm-8 col-md-8 col-xs-12">
						<ol class="breadcrumb">
							<li><a href="../index.html"><!-- Home --><mtag:message key="WEB.M1110ADDMODIFYBRANCH.HOME" /></a></li>
							<li class="active"><mtag:message key="WEB.M3344CREATEAESRMAADDRESS.CREATE" /> </li>
						</ol>
					</div>
					<!-- /.col-lg-12 -->
				</div>
				<!-- .row -->
				<div class="row">
					<div class="col-sm-12">
						<div class="white-box">
							<div id="exampleValidator" class="wizard">

								<form:form action="${ctx}/m3346CreateVideoSwapRMAAction" id="m3344CreateAESRMAForm"
									cssClass="form-horizontal" method="post" modelAttribute="m3344CreateAESRMAForm">
									<div class="wizard-content">
										<div class="wizard-pane active" role="tabpanel">
											<div class="form-group">
												<label for="sn" class="control-label"><!--Serial Number --><mtag:message key="WEB.M1801SEARCHSN.SERIAL_NUMBER" /></label>
												<div class="input-group m-t-10">
													<form:input id="sn" path="sn" onchange="$('#divUnitInfo').hide();"
														cssClass="validate[required] form-control AUTO_UPPERCASE" />
													<span class="input-group-btn">
														<button type="button" onclick="searchSN(this.form)"
															class="btn waves-effect waves-light btn-danger btn-custom collapseble"><!--Search --><mtag:message key="WEB.M1801SEARCHSN.SEARCH" /></button>
													</span>

												</div>
												<c:if test="${not empty m3344CreateAESRMAForm.message}">
													<div class="text-danger">${m3344CreateAESRMAForm.message}</div>
												</c:if>
												



												<c:if test="${not empty m3344CreateAESRMAForm.availableItems}">
													<br />
													<!-- /.row -->
													<div class="row">
														<div class="col-sm-12">
															<div class="white-box">
																<div class="table-responsive">
																	<table class="table product-overview" id="divUnitInfo">
																		 
																		<c:forEach var="item" items="${m3344CreateAESRMAForm.availableItems}" begin="0" end="0">
																			<tr>
																				<td>&nbsp; &nbsp;  
																					<img src="${fn:replace(item.IMG_URL,'/WEB',ctx)}" width="72" height="72"/>
																					${item.ITEM_NAME}
																				</td>
																			</tr>
																		</c:forEach>
																		<tr>
																			<td>
																				<label> *<mtag:message key="WEB.M3340CREATERRMAPROBLEM.PROBLEM" /> </label><br/>
																				<form:select path="problemCode" cssClass="validate[required] form-control" id="problemCode">
																																	<form:options items="${m3344CreateAESRMAForm.problemList}" itemValue="value" itemLabel="label" />
																				</form:select>
																			</td>
																		</tr>
																		<tr>
																			<td><label> *<mtag:message key="WEB.M3340CREATERMAPROBLEM.ENTER_PROBLEM" /><!-- Enter Problem Notes --></label><br/>
																			<form:textarea cssClass="validate[required] form-control" path="problemNotes" /></td>
																		</tr>
																		<tr>
																			<td class="text-right"><input type="button" name="btnNext" class="btn waves-effect waves-light btn-danger btn-custom collapseble"
																				onclick="gotoAddressPage(this.form)" value="Next"></td>
																		</tr>
																	</table>
																</div>
															</div>
														</div>
													</div>
												</c:if>
											</div>
										</div>
									</div>
									<form:hidden path="method" id="method" />
									<form:hidden path="formEncode" id="formEncode" />
									<form:hidden path="chosenVRItemId" id="chosenVRItemId" />
									<form:hidden path="chosenItem" id="chosenItem" />
									
								</form:form>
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

