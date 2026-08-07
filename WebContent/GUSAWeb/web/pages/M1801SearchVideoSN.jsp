
<%@ include file="/Header/TagHeader.jsp"%>
<html>
 
<%@ include file="/Video/header/WebHead.jsp"%>
 

<body class="fix-sidebar">
<script type='text/javascript'>
	function checkSearch() {
		var sn = $.trim($('#sn').val());
		if (!sn) {
			alert("Please input System SN");
			return false;
		}
		disableAllButtons();
		return true;
	}
</script>
	<!-- Preloader -->
	<div class="preloader">
		<div class="cssload-speeding-wheel"></div>
	</div>
	<div id="wrapper">
	
			<%@ include file="/Video/header/WebTop.jsp"%>
		<%@ include file="/Video/header/WebLeftNav.jsp"%>

		<!-- page content -->
		<div id="page-wrapper">
			<div class="container-fluid">
				<div class="row bg-title">
					<div class="col-lg-3 col-md-4 col-sm-4 col-xs-12">
						<h4 class="page-title"><mtag:message key=""/><!--Warranty Check--></h4>
					</div>
					<div class="col-lg-9 col-sm-8 col-md-8 col-xs-12">
						<ol class="breadcrumb">
							<li><a href="../index.html"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.HOME"/><!-- Home--></a></li>
							<li class="active"><mtag:message key="WEB.M1801SEARCHSN.WARRANTY_CHECK"/><!--Warranty Check--></li>
						</ol>
					</div>
					<!-- /.col-lg-12 -->
				</div>
				<!-- .row -->
				<div class="row">
					<div class="col-sm-12">
						<div class="white-box">
							<div id="exampleValidator" class="wizard">

											<form:form action="${ctx}/m1801SearchSNAction.do" id="m1801SearchSNForm" cssClass="form-horizontal"
												method="post" modelAttribute="m1801SearchSNForm" onsubmit="return checkSearch();">
									<div class="wizard-pane active" role="tabpanel">

										<div class="form-group">
											<label for="inputName1" class="control-label"><mtag:message key="WEB.M1801SEARCHSN.SERIAL_NUMBER"/><!--Serial Number--></label>
											<div class="input-group m-t-10">
												<form:input id="sn" path="sn" onchange="$('#divUnitInfo').hide();"
													cssClass="validate[required] form-control AUTO_UPPERCASE" />
												<span class="input-group-btn">
													<button type="submit"  
														class="btn waves-effect waves-light btn-danger btn-custom collapseble"><mtag:message key="WEB.M1801SEARCHSN.SEARCH"/><!--Search--></button>
												</span>

											</div>
											<c:if test="${not empty m1801SearchSNForm.message}">
												<div class="errorMsgTxt">${m1801SearchSNForm.message}</div>
											</c:if>
											
											 
											<!-- /.row -->
											<!-- show disclaimer-->
											<c:if test="${empty  m1801SearchSNForm.sn}">
												<h3 class="box-title m-b-0">Disclaimer</h3>
												<p class="text-muted m-b-30 font-13"><mtag:message key="WEB.M1801SEARCHSN.ONLY_PURCHASE"/><!--This tool is for informational purposes only. Please be advised
													all information provided hereunder will be subject to the terms and conditions of your warranty at the time
													of purchase.--> </p>
											</c:if>
										</div>
									

										<c:if test="${not empty  m1801SearchSNForm.sn}">
											<div class="m-t-15 collapseblebox  ">
												<div class="well nonborder">
													<c:if test="${empty m1801SearchSNForm.standardWarrantyList}">
														<h3>
															<label class="text-danger"><mtag:message key="WEB.NOT_FOUND_SN" /> : ${m1801SearchSNForm.sn}</label>
														</h3>
													</c:if>
													<!--box-->
													<c:if test="${not empty m1801SearchSNForm.standardWarrantyList}">
														<h3>
															<mtag:message key="WEB.STANDARD_WARRANTY_INFO" />
														</h3>
														<table class="table   color-bordered-table inverse-bordered-table">
															<thead>
																<tr>
																	<th><mtag:message key="WEB.Serial_Number" /></th>
																	<th><mtag:message key="WEB.PN" /></th>
																	<th><mtag:message key="WEB.Model" /></th>
																	<th><mtag:message key="WEB.WARRANTY_EXPIRATION_DATE" /></th>
																</tr>
															</thead>
															<c:forEach items="${m1801SearchSNForm.standardWarrantyList}" var="item" begin="0" varStatus="itemIndex"
																end="0">
																<tr>
																	<td>${item.SN}</td>
																	<td>${item.PN}</td>
																	<td>${item.MODEL}</td>
																	<td><fmt:formatDate type="date" value="${item.WARRANTY_EXPIRED_DATE}" /></td>
																</tr>
															</c:forEach>
														</table>
													</c:if>

													 
													<h3 class="box-title m-b-0"><mtag:message key="WEB.M1801SEARCHSN.NOTICE"/><!--Notice-->:</h3>
													<p class="text-muted m-b-30 font-13"><mtag:message key="WEB.M1801SEARCHSN.DOCUMENTATION_FURTHER"/><!--If you are advised your Product(s) have out of warranty through
														this reference system but you find it is incorrect based on the terms and conditions stated on your
														purchase documentation, please contact Getac to verify your proof-of-purchase date before processing any
														service transactions further.--></p>
													 
													<!-- /.box-->
												</div>
												 
											</div>
										</c:if>

									</div>
									<input type="hidden" name="method" value="searchSN" />
								</form:form>
							</div>

						</div>
					</div>
				</div>
				<!-- /.row -->

			</div>
			<!-- /.container-fluid -->
			<footer class="footer text-center"><mtag:message key="WEB.M3340CREATERMAADDRESS.COPYRIGHT"/> <!--Copyright--> &copy; <mtag:message key="WEB.M3340CREATERMACONFIRMATION.GETAC_INC"/><!--Getac Inc. All rights reserved.--> </footer>
		</div>
	</div>
	<script type="text/javascript">
		$('#liCheckWarranty').addClass('active');
	</script>
</body>
</html>