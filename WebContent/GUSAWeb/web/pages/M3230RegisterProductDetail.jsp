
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
	<script type='text/javascript' src='${ctx}/GUSAWeb/plugins/bower_components/jquery-datatables-editable/jquery.dataTables.js'></script>
	<link href="${ctx}/GUSAWeb/plugins/bower_components/datatables/media/css/dataTables.jqueryui.css" rel="stylesheet"  type="text/css"/>
	<style type="text/css">
		#tblSNList_paginate a.paginate_button.current {
			background-color: #D74B00 !important;
			border-color: #D74B00 !important;
			background: #D74B00 !important;
			color: #fff !important;
		}
		#tblSNList_paginate a.paginate_button:hover {
			background-color: #e4e7ea !important;
			border-color: #e4e7ea !important;
			background: #e4e7ea !important;
			color: #fff !important;
		}		
	</style>
	
	<script type="text/javascript">
	$(document).ready(function()
			{
				$('#tblSNList').dataTable(
				{
					//"sScrollY" : "400px",
					"sScrollX" : "100%",
					"bPaginate" : true,
					"bFilter" : true,
					"bSort" : false,
					"bScrollCollapse" : true,
					"bInfo" : false,
					"language": {
					    "lengthMenu":     "<mtag:message key='WEB.SHOW'/> _MENU_ <mtag:message key='WEB.ENTRIES'/>",
					    "search":         "<mtag:message key='WEB.Search'/>:",
					    "paginate": {
					        "next":       "<mtag:message key='WEB.M3210CREATEPARTSORDERADDRESS.NEXT'/>",
					        "previous":   "<mtag:message key='WEB.PREVIOUS'/>"
					    }
					}					
									
				});
				
			});
	
		function deleteSN(  sn) {
			$('#sn').val(sn);
			$('#method').val('deleteSN');
			$('form').submit(); 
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

		<!-- Page Content -->
		<div id="page-wrapper">
			<div class="container-fluid">
				<div class="row bg-title">
					<div class="col-lg-3 col-md-4 col-sm-4 col-xs-12">
						<h4 class="page-title"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.MY_ACCOUNT"/><!--   My Account--></h4>
					</div>
					<div class="col-lg-9 col-sm-8 col-md-8 col-xs-12">
						<ol class="breadcrumb">
							<li><a href="../index.html"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.HOME"/><!-- Home--></a></li>
							<li class="active"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.MY_ACCOUNT"/><!--   My Account--></li>
						</ol>
					</div>
					<!-- /.col-lg-12 -->
				</div>

				<!-- .row -->
				<div class="row">
					<div class="col-md-12 col-xs-12">
						<div class="white-box">
							<!-- my account menu-->
							<%@ include file="/GUSAWeb/web/pages/MyAccountInc.jsp"%>
							<div class="tab-content">
								<div class="tab-pane active" id="home">
									<form:form action="${ctx}/m3230RegisterProductAction.do" cssClass="form-form-horizontal"
										id="m3230RegisterProductForm" method="post" modelAttribute="m3230RegisterProductForm">
										<div class="col-md-12">
											<c:if test="${not empty m3230RegisterProductForm.message}">
												<div class="text-danger">${m3230RegisterProductForm.message}</div>
											</c:if>

											<div class="table-responsive">
												<table class="table" id="tblSNList">
													<thead>
														<tr>
															<th>#</th>
															<th><mtag:message key="WEB.M1801SEARCHSN.SERIAL_NUMBER"/><!--Serial Number--></th>
															<th><mtag:message key="WEB.M3230REGISTERPRODUCTDETAIL.PRODUCT_MODEL"/><!--Product Model--></th>
															<th><mtag:message key="WEB.M3230REGISTERPRODUCTDETAIL.REGISTRATION_DATE"/><!--Registration Date--></th>
															<th><mtag:message key="WEB.M3230REGISTERPRODUCTDETAIL.IN_WARRANTY"/><!--In Warranty--></th>
															<th class="text-nowrap"><mtag:message key="WEB.M1110LISTBRANCH.ACTION"/><!--Action--></th>
														</tr>
													</thead>
													<tbody>
														<c:if test="${not empty m3230RegisterProductForm.registeredSNList}">
															<c:forEach items="${m3230RegisterProductForm.registeredSNList}" var="item" varStatus="itemStatus">
																<tr>
																	<td>${itemStatus.count}</td>
																	<td>${item.SN}</td>
																	<td>${item.MODEL}</td>
																	<td><fmt:formatDate type="date" value="${item.CREATE_DATE}" /></td>
																	<td>
																		<c:if test="${item.IOW=='Yes'}">
																			<mtag:message key="WEB.YES"/>
																		</c:if>
																		<c:if test="${item.IOW=='No'}">
																			<mtag:message key="WEB.NO"/>
																		</c:if>
																	</td>
																	<td><a href="javascript:deleteSN ('${item.SN}');" data-toggle="tooltip"
																		data-original-title="Remove"> <i class="fa fa-close text-danger fa-2x"> </i></a></td>
																</tr>
															</c:forEach>
														</c:if>
													</tbody>
												</table>
											</div>

										</div>
										<input name="sn" type="hidden" id="sn" />
										<form:hidden path="method" id="method" />
									</form:form>
								</div>
								<div class="clearfix"></div>
							</div>


						</div>
						
					</div>
				</div>
			</div>
			<!-- /.row -->
		</div>
	</div>
	<script type="text/javascript">
		$('#liMyAccount').addClass('active');
		$('#liUploadSNTab').addClass('active tab');
	</script>
</body>
</html>