
<%@ include file="/Header/TagHeader.jsp"%>
<html>
<c:if test="${is_KA=='Y'}">
<%@ include file="/GUSAWeb/web/kasp_header/kasp_WebHead.jsp"%>
</c:if>
<c:if test="${isVideo=='true'}">
<%@ include file="/Video/header/WebHead.jsp"%>
</c:if>

<c:if test="${is_KA!='Y' and isVideo!='true'}">
<%@ include file="/GUSAWeb/web/header/WebHead.jsp"%>
</c:if>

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
<c:if test="${is_KA=='Y'}">
      	<%@ include file="/GUSAWeb/web/kasp_header/kasp_WebTop.jsp"%>
		<%@ include file="/GUSAWeb/web/kasp_header/kasp_WebLeftNav.jsp"%>
</c:if>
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
					<div class="col-lg-3 col-md-4 col-sm-4 col-xs-12">
						<h4 class="page-title"><mtag:message key="WEB.M1801SEARCHSN.WARRANTY_CHECK"/><!--Warranty Check--></h4>
					</div>
					<div class="col-lg-9 col-sm-8 col-md-8 col-xs-12">
						<ol class="breadcrumb">
							<li><a href="../index.html"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.HOME"/><!--Home--></a></li>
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

								<html:form action="/m1801SearchSNAction.do" styleId="m1801SearchSNForm" styleClass="form-horizontal"
									method="post" onsubmit="return checkSearch();">
									<div class="wizard-pane active" role="tabpanel">

										<div class="form-group">
											<label for="inputName1" class="control-label"><mtag:message key="WEB.M1801SEARCHSN.SERIAL_NUMBER"/><!--Serial Number--></label>
											<div class="input-group m-t-10">
												<html:text styleId="sn" property="sn" onchange="$('#divUnitInfo').hide();"
													styleClass="validate[required] form-control AUTO_UPPERCASE"  maxlength="30" />
												<span class="input-group-btn">
													<button type="submit"  
														class="btn waves-effect waves-light btn-danger btn-custom collapseble"><mtag:message key="WEB.M1801SEARCHSN.SEARCH"/><!--Search--></button>
												</span>

											</div>
											<c:if test="${not empty m1801SearchSNForm.message}">
												<div class="errorMsgTxt">${m1801SearchSNForm.message}</div>
											</c:if>
											
											<c:if test="${isVideo!='true'}">
											<p>
												<span class="help-block"><a href="#" data-toggle="modal" data-target="#responsive-modal"><mtag:message key="WEB.M1801SEARCHSN.HOW_NUMBER"/><!--How do I
														find my product serial number?--></a> <!--a href="#">| Auto detect the product serial number.</a--></span>
											</p>
											<%@ include file="/GUSAWeb/web/header/DivFindSN.jsp"%>
											</c:if>
											<!-- /.row -->
											<!-- show disclaimer-->
											<c:if test="${empty  m1801SearchSNForm.sn}">
												<h3 class="box-title m-b-0"><mtag:message key="WEB.M1801SEARCHSN.DISCLAIMER"/><!--Disclaimer--></h3>
												<p class="text-muted m-b-30 font-13"><mtag:message key="WEB.M1801SEARCHSN.ONLY_PURCHASE"/><!--This tool is for informational purposes only. Please be advised
													all information provided hereunder will be subject to the terms and conditions of your warranty at the time
													of purchase. --></p>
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
																	<c:if test="${not empty m1801SearchSNForm.standardWarrantyList[0].BATTERY_WARRANTY_EXPIRED_DATE}">
																		<th><mtag:message key="WEB.BATTERY_WARRANTY_EXPIRATION_DATE" /></th>
																	</c:if>
																</tr>
															</thead>
															<c:forEach items="${m1801SearchSNForm.standardWarrantyList}" var="item" begin="0" varStatus="itemIndex"
																end="0">
																<tr>
																	<td>${item.SN}</td>
																	<td>${item.PN}</td>
																	<td>${item.MODEL}</td>
																	<td><fmt:formatDate type="date" value="${item.WARRANTY_EXPIRED_DATE}" /></td>
																	<c:if test="${not empty m1801SearchSNForm.standardWarrantyList[0].BATTERY_WARRANTY_EXPIRED_DATE}">
																		<td><fmt:formatDate type="date" value="${item.BATTERY_WARRANTY_EXPIRED_DATE}" /></td>
																	</c:if>
																</tr>
															</c:forEach>
														</table>
													

														<!--c:if test="${not empty m1801SearchSNForm.psWarrantyList}">
															<h3>
																<mtag:message key="WEB.PREMIUM_SERVICE_INFO" />
															</h3>
															<table class="table color-bordered-table inverse-bordered-table">
																<thead>
																<tr>
																	<th ><mtag:message key="WEB.Warranty" /></th>
																	<th ><mtag:message key="WEB.WARRANTY_DESCRIPTION" /></th>
																</tr>
																</thead>
																<c:forEach items="${m1801SearchSNForm.psWarrantyList}" var="item">
																	<tr>
																		<td >${item.WARRANTY_ITEM}</td>
																		<td >${fn:replace(item.WARRANTY_DESCRIPTION,'Protection Plus', 'Bumper to Bumper')}</td>
																	</tr>
																</c:forEach>
															</table>
														< /c:if -->
													</c:if>
													<h3 class="box-title m-b-0"><mtag:message key="WEB.M1801SEARCHSN.NOTICE"/><!--Notice:-->:</h3>
													<p class="text-muted m-b-30 font-13"><mtag:message key="WEB.M1801SEARCHSN.DOCUMENTATION_FURTHER"/><!--If you are advised your Product(s) have out of warranty through
														this reference system but you find it is incorrect based on the terms and conditions stated on your
														purchase documentation, please contact Getac to verify your proof-of-purchase date before processing any
														service transactions further.--></p>
													<c:if test="${not empty m1801SearchSNForm.standardWarrantyList}">
														<div class="form-group text-right">
															<c:if test="${org_country=='CANADA' or country_group=='EEA'}">  
															<a href="${ctx}/${not isVWLogin?'m3340CreateRMAAction.do':'m3342CreateVWRMAAction.do'}?method=layoutProduct&funcId=M3340&sn=${m1801SearchSNForm.sn}">
																<button type="button" class="btn btn-danger"><mtag:message key="WEB.M1801SEARCHSN.CREATE_MRA"/><!--Create RMA--></button></a>
															</c:if>	
															<c:if test="${(m1801SearchSNForm.standardWarrantyList[0].IOW=='0' and org_country=='USA' and isGSS2=='true') or country_group=='EEA' }" >
															<a href="${ctx}/m3210CreatePartsOrderAction.do?method=layoutOrderItems&sn=${m1801SearchSNForm.sn}"> 
																<button type="button"  class="btn btn-danger">
																<mtag:message key="${not isVWLogin?'WEB.M1801SEARCHSN.ORDER_PARTS':'WEB.M3342CREATEVWRMA.SELF_MAINTENANCE'}" />
																</button></a>
															</c:if>
															
														</div>
													</c:if>
													<!-- /.box-->
												</div>
												 
											</div>
										</c:if>

									</div>
									<input type="hidden" name="method" value="searchSN" />
								</html:form>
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
		$('#liCheckWarranty').addClass('active');
	</script>
</body>
</html>