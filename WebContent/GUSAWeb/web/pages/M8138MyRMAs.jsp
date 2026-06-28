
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
	<%@ include file="/Header/JQueryValidationHeader.jsp"%>
	<%@ include file="/Header/CalendarHeader.jsp"%>
	<script type="text/javascript">
		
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
						<h4 class="page-title"><!-- My Account --><mtag:message key="WEB.M1110ADDMODIFYBRANCH.MY_ACCOUNT" /></h4>
					</div>
					<div class="col-lg-9 col-sm-8 col-md-8 col-xs-12">
						<ol class="breadcrumb">
							<li><a href="../index.html"><!-- Home --><mtag:message key="WEB.M1110ADDMODIFYBRANCH.HOME" /></a></li>
							<li class="active"><!-- My Account --><mtag:message key="WEB.M1110ADDMODIFYBRANCH.MY_ACCOUNT" /></li>
						</ol>
					</div>
					<!-- /.col-lg-12 -->
				</div>

				<!-- .row -->
				<div class="row">
					<div class="col-md-12 col-xs-12">
						<div class="white-box">
							 <%@ include file="/GUSAWeb/web/pages/MyAccountInc.jsp"%>
							<div class="tab-content">
								<div class="tab-pane active" id="home">
									<div class="form-group">
										<h2 class="col-md-12 text-danger"><!-- My RMA History --><mtag:message key="WEB.M8138MYRMAS.MY_RMA" /></h2>
										<p class="m-l-10"><mtag:message key="WEB.M8138MYRMAS.YOU_ONE" /><!-- You may search by more than one filter --></p>
										<html:form action="/m8138MyRMAsAction" method="post">
											<div class="panel-body">
												<div class="form-body">
													<div class="row">
														<div class="col-md-6">
															<div class="form-group">
																<label class="control-label"><mtag:message key="WEB.M8138MYRMAS.SERIAL_NO" /><!-- Serial No. --></label>
																<html:text styleId="sn" styleClass="form-control" property="sn" />
															</div>
														</div>
														<!--/span-->
														<div class="col-md-6">
															<div class="form-group">
																<label class="control-label"><mtag:message key="WEB.M8138MYRMAS.RMA_NO" /><!-- RMA No. --></label>
																<html:text styleId="rmaId" styleClass="form-control" property="rmaId" />

															</div>
														</div>
														<!--/span-->
													</div>
													<!--/row-->
													<div class="row">
														<div class="col-md-9">
															<div class="form-group form-inline">
																<label class="control-label"><mtag:message key="WEB.M8138MYRMAS.RMA_DATE_RANGE" /><!-- RMA Date Range --></label> <!--  from --><mtag:message key="WEB.M8138MYRMAS.FROM" />
																<html:text styleId="fromDate" readonly="true" styleClass="form-control form-online" property="fromDate" />
																<a href="#" onClick="showCalendar('fromDate', '%d-%m-%Y', null, true);"> <img
																	src="${ctx}/images/date.gif" width="19" height="19" border="0">
																</a> <mtag:message key="WEB.To" /><!--  -->
																<html:text styleId="toDate" readonly="true" styleClass="form-control form-online" property="toDate" />
																<a href="#" onClick="showCalendar('toDate', '%d-%m-%Y', null, true);"> <img
																	src="${ctx}/images/date.gif" width="19" height="19" border="0">
																</a>
															</div>
														</div>
														<!--/span-->
														<div class="col-md-3">
															<div class="form-group m-t-30">
																<button class="btn btn-danger"><!-- Search --><mtag:message key="WEB.M1801SEARCHSN.SEARCH" /></button>
															</div>
														</div>
														<!--/span-->
													</div>
													<!--/row-->
                                                  <c:set var="RMA_STATUS_FIELD" value="RMA_STATUS" />
                                                  <c:if test="${not empty isVWLogin}">
                                                    <c:set var="RMA_STATUS_FIELD" value="VW_RMA_STATUS" />
                                                  </c:if>
													<!-- RMA Search Results -->
													<c:if test="${'searchRMA'==m8138MyRMAsForm.method}">
														<div class="col-md-12">
															<h2 class="col-md-12 text-danger"><mtag:message key="WEB.M8138MYRMAS.RMA_SEARCH_RESULT" /><!-- RMA Search Result --></h2>
															 
															<table class="table color-bordered-table muted-bordered-table">
																<thead>
																	<tr>
																		<th><!-- RMA NO. --><mtag:message key="WEB.M8138MYRMAS.RMA_NO" /></th>
																		<th><!-- RMA Type --><mtag:message key="WEB.M8138MYRMAS.RMA_TYPE" /></th>
																		<c:if test="${not empty isVWLogin}">
																		    <th><mtag:message key="WEB.M3342CREATEVWRMA.CUSTOMER_REF" /></th>
																		</c:if>
																		<th><!-- Serial No. --><mtag:message key="WEB.M8138MYRMAS.SERIAL_NO" /></th>
																		<th><!-- Status --><mtag:message key="WEB.M8138MYRMAS.STATUS" /></th>
																		<th><!-- Date Created --><mtag:message key="WEB.M6755MYQUOTES.DATE_CREATED" /></th>
																		<th><!-- Created By --><mtag:message key="WEB.M6755MYQUOTES.CREATED_BY" /></th>
																		<th><!-- Problem Reported --><mtag:message key="WEB.M8138MYRMAS.PROBLEM_REPORTED" /></th>
																		<c:if test="${org_country=='USA' or org_country =='CANADA'}">
																			<th><!-- Remark --><mtag:message key="WEB.M3343Approve.Remark" /></th>
																		</c:if>
																		<th><mtag:message key="WEB.UploadCustomerPics" /></th>
																	</tr>
																</thead>
																<c:if test="${not empty m8138MyRMAsForm.searchedRMAList}">
																	<c:forEach var="rmaItem" items="${m8138MyRMAsForm.searchedRMAList}">

																		<tr>
																			<td><a
																				href="${ctx}/m8130SearchAction.do?functionId=showRMASummary&rma_line_sys_id=${rmaItem.RMA_LINE_SYS_ID}">${rmaItem.RMA_LINE_SYS_ID}</a></td>
																			<td>${rmaItem.RMA_TYPE}</td>
																		    <c:if test="${not empty isVWLogin}">
																			<td>${rmaItem.CUSTOMER_DEF_RMA}</td>
																			</c:if>
																			<td>${rmaItem.SERIAL_NUMBER}</td>
																			<td>${rmaItem[RMA_STATUS_FIELD]}</td>
																			<td><fmt:formatDate type="date" value="${rmaItem.APPLY_DATE}" /></td>
																			<td>${rmaItem.APPLY_BY}</td>
																			<td>${rmaItem.SYMPTOM}</td>
																			<c:if test="${org_country=='USA' or org_country =='CANADA'}">
																				<td class="col-md-2">${rmaItem.ADMIN_REMARK}</td>
																			</c:if>
																			<td>
																				<c:if test="${not empty rmaItem.PICFILE_NAME}">
																					<a target="_blank" href="/MSS/M4000/M4290_show_pictures.jsp?rmaId=${rmaItem.RMA_LINE_SYS_ID}">${rmaItem.PICFILE_NAME}</a>
																				</c:if>
																			</td>
																		</tr>
																	</c:forEach>
																</c:if>
																</tbody>
															</table>
															<c:if test="${not empty m8138MyRMAsForm.searchedRMAList}">
																<div>
																	<label class="lead font_orange"> ${fn:length(m8138MyRMAsForm.searchedRMAList)}<mtag:message key="WEB.M8138MYRMAS.RESULTS_FOUND" /> <!-- Results Found --> <!-- input id="btnExport" type="button" name="btnExport" value="Export Results" class="btn   btn-getac" -->
																	</label>
																</div>
															</c:if>
														</div>
													</c:if>
												</div>
											</div>
											<input type="hidden" name="method" value="searchRMA" />
										</html:form>
										<div class="col-md-12">
											<h2 class="col-md-12 text-danger"><mtag:message key="WEB.M8138MYRMAS.MY_RMA" /><!-- My RMAs --></h2>
											<p class="m-l-10"><!-- Review information for any RMA created in the last 10 days. Use the Search RMA feature
												to review older RMAs. --><mtag:message key="WEB.M8138MYRMAS.REVIEW" /></p>
											<table class="table color-bordered-table muted-bordered-table">
												<thead>
													<tr>
														<th><!-- RMA NO. --><mtag:message key="WEB.M8138MYRMAS.RMA_NO" /></th>
														<th><!-- RMA Type --><mtag:message key="WEB.M8138MYRMAS.RMA_TYPE" /></th>
														<th><!-- Serial No. --><mtag:message key="WEB.M8138MYRMAS.SERIAL_NO" /></th>
														<th><!-- Status --><mtag:message key="WEB.M8138MYRMAS.STATUS" /></th>
														<th><!-- Date Created --><mtag:message key="WEB.M6755MYQUOTES.DATE_CREATED" /></th>
														<th><!-- Created By --><mtag:message key="WEB.M6755MYQUOTES.CREATED_BY" /></th>
														<th><!-- Problem Reported --><mtag:message key="WEB.M8138MYRMAS.PROBLEM_REPORTED" /></th>
														<c:if test="${org_country=='USA' or org_country =='CANADA'}">
															<th><!-- Remark --><mtag:message key="WEB.M3343Approve.Remark" /></th>
														</c:if>
														<th><mtag:message key="WEB.UploadCustomerPics" /></th>
													</tr>
												</thead>

												<c:if test="${not empty m8138MyRMAsForm.recentRMAList}">
													<c:forEach var="rmaItem" items="${m8138MyRMAsForm.recentRMAList}">
														<tbody>
															<tr>
																<td><a
																	href="${ctx}/m8130SearchAction.do?functionId=showRMASummary&rma_line_sys_id=${rmaItem.RMA_LINE_SYS_ID}">
																		${rmaItem.RMA_LINE_SYS_ID}</a></td>
																<td>${rmaItem.RMA_TYPE}</td>
																<td>${rmaItem.SERIAL_NUMBER}</td>
																<td>${rmaItem[RMA_STATUS_FIELD]}</td>
																<td><fmt:formatDate type="date" value="${rmaItem.APPLY_DATE}" /></td>
																<td>${rmaItem.APPLY_BY}</td>
																<td>${rmaItem.SYMPTOM}</td>
																<c:if test="${org_country=='USA' or org_country =='CANADA'}">
																	<td class="col-md-2">${rmaItem.ADMIN_REMARK}</td>
																</c:if>
																<td>
																	<c:if test="${not empty rmaItem.PICFILE_NAME}">
																		<a target="_blank" href="/MSS/M4000/M4290_show_pictures.jsp?rmaId=${rmaItem.RMA_LINE_SYS_ID}">${rmaItem.PICFILE_NAME}</a>
																	</c:if>
																</td>
															</tr>
														</tbody>
													</c:forEach>
												</c:if>

											</table>
										</div>


										<div class="clearfix"></div>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
				<!-- /.row -->

			</div>
		</div>


		<!-- /.container-fluid -->
	</div>
	<script type="text/javascript">
		$('#liMyAccount').addClass('active');
		$('#liMyRMAsTab').addClass('active tab');
	</script>
</body>
</html>