<%@ include file="/Header/TagHeader.jsp"%>
<html>
 
<%@ include file="/GUSAWeb/web/header/WebHead.jsp"%>

<body class="fix-sidebar">
<%@ include file="/Header/JQueryValidationHeader.jsp"%>
<script type="text/javascript">
//init validator
    jQuery(document).ready(function() {
        jQuery("#m3347CreateROWRMAForm").validationEngine();
        $('#sn').focus();
	});

	function searchSN(form) {
		$('#method').val('layoutProduct');
		$('#divUnitInfo').hide();
		$('#m3347CreateROWRMAForm').submit();
	}
	function gotoProblemPage() {
		$('#method').val('layoutProblem');
		$('#m3347CreateROWRMAForm').submit();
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
                            <mtag:message key="WEB.M1801SEARCHSN.CREATE_MRA" /></h4>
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

								<form:form action="${ctx}/m3347CreateROWRMAAction" id="m3347CreateROWRMAForm" cssClass="form-horizontal form-inline" method="post"   modelAttribute="m3347CreateROWRMAForm">
									<div class="wizard-content">
										<div class="wizard-pane active" role="tabpanel">
											<div class="form-group">
												<label for="sn" class="control-label"><!-- Serial Number --> <mtag:message key="WEB.M1801SEARCHSN.SERIAL_NUMBER" /></label>
												<div class="input-group m-t-10">
													<form:input id="sn" path="sn" onchange="$('#divUnitInfo').hide();$('#docking_sn').hide();" 
														cssClass="validate[required] form-control AUTO_UPPERCASE"/> 
													<span
														class="input-group-btn">
														<button type="button" onclick="searchSN(this.form)" class="btn waves-effect waves-light btn-danger btn-custom collapseble"><!--  Search --> <mtag:message key="WEB.M1801SEARCHSN.SEARCH" /></button>
													</span>

												</div>
												<c:if test="${not empty m3347CreateROWRMAForm.message}">
													<div class="errorMsgTxt">${m3347CreateROWRMAForm.message}</div>
												</c:if>
												<c:if test="${not empty m3347CreateROWRMAForm.aesWarningMessage}">
													<div>${m3340CreateRMAForm.aesWarningMessage}</div>
												</c:if>
												<p>
												<span class="help-block"><a href="#" data-toggle="modal" data-target="#responsive-modal"><!--  How do
															I find my product serial number? --> <mtag:message key="WEB.M1801SEARCHSN.HOW_NUMBER" /></a> <!--a href="#">| Auto detect the product serial number.</a--></span>
												</p>
												<%@ include file="/GUSAWeb/web/header/DivFindSN.jsp"%>
 											</div>
											<c:if test="${not empty m3347CreateROWRMAForm.pn and empty m3347CreateROWRMAForm.message}">
											<div class="m-t-15 collapseblebox" id="divUnitInfo">
												<div class="well nonborder">
												<div class="table-responsive">
									<table class="table " >
									<tbody>
											<tr>
												<td><label><!--   Model Number --> <mtag:message key="WEB.M3340CREATERMAPRODUCT.MODEL_NUMBER" /></label></td>
												<td>${m3347CreateROWRMAForm.model}</td>
											</tr>
											<tr>
												<td><label> <!--  Manufactures Part Number --> <mtag:message key="WEB.M3340CREATERMAPRODUCT.MANUFACTURES_PART_NUMBER" /></label></td>
												<td>${m3347CreateROWRMAForm.pn}</td>
											</tr>
											<tr>
												<td><label><!-- Warranty Expired On --><mtag:message key="WEB.M3340CREATERRMAPROBLEM.WARRANTY_EXPIRED" /> </label></td>
												<td><fmt:formatDate type="date" value="${m3347CreateROWRMAForm.warrantyExpiryDate}"/></td>
											</tr>

											<tr>
												<td><label> <!--  Warranty Status--> <mtag:message key="WEB.M3340CREATEPACRMASUCCESS.WARRANTY_STATUS" /></label></td>
												<td>${m3347CreateROWRMAForm.warranty}</td>
											</tr>
										
											<c:if test="${m3347CreateROWRMAForm.warrantyId=='1'}">
												<tr><td colspan="2">
													<!-- OOW repair disclaimer-->
													<!--h3 class="box-title m-b-0">Repair Disclaimer</h3-->
													<c:if test="${country_group!='EEA'}">
													<p class="text-muted m-b-30 font-13"> <mtag:message key="WEB.M3340CREATERRMAPROBLEM.YOUR_DISCRETION" /></p>
													</c:if>
													<c:if test="${country_group=='EEA'}">
													<p class="text-muted m-b-30 font-13"><mtag:message key="WEB.M3340CREATERRMAPROBLEM.PREPAYMENT_HEREINAFTER_DISCRETION" /></p>
													</c:if>	 
													<!-- h3 class="box-title m-b-0"><mtag:message key="WEB.M3340CREATERMAPRODUCT.EOLDISCLAIMER" /></h3>
													<p class="text-muted m-b-30 font-13"> <mtag:message key="WEB.M3340CREATERRMAPROBLEM.AS_MATERIALS_UNITS" /></p-->
													<p class="text-muted m-b-30 font-13"><!--  I hereby verify the information provided is correct. --> <mtag:message key="WEB.M3340CREATERMAPRODUCT.IHEREBY" /></p>
													</td>
												</tr>
																	
											</c:if>
											<c:if test="${m3347CreateROWRMAForm.warrantyId=='0'}">
												<tr>
													<td colspan="2">
														<!-- IW repair disclaimer-->
														<p class="text-muted m-b-30 font-13"><!-- I hereby verify the information provided is correct. --> <mtag:message key="WEB.M3340CREATERMAPRODUCT.IHEREBY" /></p>
													</td>
												</tr>
											</c:if>


											<tr>
												<td></td>
												<td>
												<div style="margin: 10px 0 10px 0;" class="wizard-buttons">
												
												<a role="button"   class="wizard-next"  onclick="gotoProblemPage()" ><!-- Next --><!--  Create --> <mtag:message key="WEB.M3210CREATEPARTSORDERADDRESS.NEXT" /></a>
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
			<footer class="footer text-center"> <!--  Copyright &copy; Getac Inc. All rights reserved. --> <mtag:message key="WEB.CONTACT-APAC.COPRIGHT_RESERVED" /></footer>
		</div>
	</div>
	<script type="text/javascript">
		$('#liCreateRMA').addClass('active');
		$('#liEnterSNTab').addClass('active current');
	</script>
</body>
</html>
