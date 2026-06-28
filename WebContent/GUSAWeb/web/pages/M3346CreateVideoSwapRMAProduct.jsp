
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

								<html:form action="/m3346CreateVideoSwapRMAAction.do" styleId="m3344CreateAESRMAForm"
									styleClass="form-horizontal" method="post">
									<div class="wizard-content">
										<div class="wizard-pane active" role="tabpanel">
											<div class="form-group">
												<label for="sn" class="control-label"><!--Serial Number --><mtag:message key="WEB.M1801SEARCHSN.SERIAL_NUMBER" /></label>
												<div class="input-group m-t-10">
													<html:text styleId="sn" property="sn" onchange="$('#divUnitInfo').hide();"
														styleClass="validate[required] form-control AUTO_UPPERCASE" />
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
																				<html:select property="problemCode" styleClass="validate[required] form-control" styleId="problemCode">
																					<html:optionsCollection property="problemList" />
																				</html:select>
																			</td>
																		</tr>
																		<tr>
																			<td><label> *<mtag:message key="WEB.M3340CREATERMAPROBLEM.ENTER_PROBLEM" /><!-- Enter Problem Notes --></label><br/>
																			<html:textarea styleClass="validate[required] form-control" property="problemNotes" /></td>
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
									<html:hidden property="method" styleId="method" />
									<html:hidden property="formEncode" styleId="formEncode" />
									<html:hidden property="chosenVRItemId" styleId="chosenVRItemId" />
									<html:hidden property="chosenItem" styleId="chosenItem" />
									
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
