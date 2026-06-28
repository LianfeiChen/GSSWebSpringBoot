
<%@ include file="/Header/TagHeader.jsp"%>
<html>
<%@ include file="/GUSAWeb/web/header/WebHead.jsp"%>


<body class="fix-sidebar">
	<%@ include file="/Header/JQueryValidationHeader.jsp"%>
	<script type="text/javascript">
		//init validator
		jQuery(document).ready(function() {
			jQuery("#m4340RecordSMPartsUsageForm").validationEngine();
		});
		function submitAction(actionMethod, smPartId) {
			$('#method').val(actionMethod);
			if(smPartId)
				$('#smPartId').val(smPartId);
			
			if (actionMethod == 'layoutStockItems')
				$('form').submit();//check sn
			else if(actionMethod=='exportStock'){
				var form = $('form')[0]; 
				var dc = new DownloadController(form.action,form);
				dc.downloadByIFrame();
			}
			else{
				disableAllButtons();
				$('form')[0].submit();//don't need to check sn
			}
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
						<h4 class="page-title"><!--Parts Usage --><mtag:message key="WEB.M4340RECORDSMPARTSUSAGE.PARTS_USAGE" /></h4>
					</div>
					<div class="col-lg-9 col-sm-8 col-md-8 col-xs-12">
						<ol class="breadcrumb">
							<li><a href="../index.html"><!--Home --><mtag:message key="WEB.M1110ADDMODIFYBRANCH.HOME" /></a></li>
							<li class="active"><!--Parts Usage --><mtag:message key="WEB.M4340RECORDSMPARTSUSAGE.PARTS_USAGE" /></li>
						</ol>
					</div>
					<!-- /.col-lg-12 -->
				</div>
				<!-- .row -->
				<html:form action="/m4340RecordSMPartsUsageAction.do" styleId="m4340RecordSMPartsUsageForm"
					styleClass="form-horizontal " method="post">

					<div class="row">
						<div class="col-sm-12">
							<div class="white-box">
								<h3 class="box-title m-b-0"><!-- PLEASE ENTER YOUR SERIAL NUMBER BELOW TO CHECK YOUR CURRENT PARTS STOCK. --><mtag:message key="WEB.M4340RECORDSMPARTSUSAGE.PLEASE_ENTER" /></h3>
							 
								<div class="wizard-pane active" role="tabpanel">
									<label for="sn" class="control-label"><!--Serial Number --><mtag:message key="WEB.M1801SEARCHSN.SERIAL_NUMBER" /></label>
									<div class="input-group m-t-10">
										
										<html:text styleId="sn" property="sn" onchange="$('#divUnitInfo').hide();"
											styleClass="validate[required] form-control AUTO_UPPERCASE" />
										<span class="input-group-btn">
											<button type="button" onclick="submitAction('layoutStockItems')"
												class="btn waves-effect waves-light btn-danger btn-custom collapseble"><!--Search --><mtag:message key="WEB.M1801SEARCHSN.SEARCH" /></button>
										</span>

									</div>
									<div class="input-group m-t-10">
										<h3 class="box-title m-b-0"> <!-- Note: --><mtag:message key="WEB.M3340CREATERRMASHIPMENT.NOTE" /></h3>
										<p class="text-muted m-b-30 font-13"> <!--Parts are eligible for re-ordering only when replacement parts used and recorded. --><mtag:message key="WEB.M4340RECORDSMPARTSUSAGE.PARTS" /></p>
									</div>
									<c:if test="${not empty m4340RecordSMPartsUsageForm.message}">
										<div class="text-danger">${m4340RecordSMPartsUsageForm.message}</div>
									</c:if>
								</div>
							</div>

						</div>
					</div>


					<c:if test="${not empty m4340RecordSMPartsUsageForm.partsStockList}">

						<!-- .row show summary -->
						<div class="row">
							<div class="col-sm-12">
								<div class="white-box">
									<h3 class="box-title m-b-0 col-lg-12 p-l-10">
										<mtag:message key="WEB.M3210CREATEPARTSORDERITEMS.PARTS_PRODUCT" /><!-- Parts of your product -->
										<code>${m4340RecordSMPartsUsageForm.modelName} (${m4340RecordSMPartsUsageForm.sn})</code>
									</h3>

									<div class="clearfix m-b-30"></div>
									<div class="table-responsive">
										<table class="table product-overview " id="myTable">
											<thead>
												<tr>
													<th><!--Photo --><mtag:message key="WEB.M4340RECORDSMPARTSUSAGE.PHOTO" /></th>
													<th><!--Part Category --><mtag:message key="WEB.M4340RECORDSMPARTSUSAGE.PART_CATEGORY" /></th>
													<th><!--Part Spec --><mtag:message key="WEB.M4340RECORDSMPARTSUSAGE.PART_SPEC" /></th>
													<th><!-- Stock Balance --><mtag:message key="WEB.M4340RECORDSMPARTSUSAGE.STOCK_BALANCE" /> </th>
													<th><!--Action --><mtag:message key="WEB.M1110LISTBRANCH.ACTION" /></th>
												</tr>
											</thead>
											<tbody>
											<c:forEach var="item" items="${m4340RecordSMPartsUsageForm.partsStockList}" >
												<tr>
													<td><img src="${item.IMG_URL}" width="80"/>  </td>
													<td>${item.CATEGORY}</td>
													<td>${item.PART_SPEC}</td>
													<td>${item.STOCK_QTY}</td>
													 
													<td><button type="button"  onclick="submitAction('usePart','${item.SELF_MAINTAIN_PART_ID}')" 
															${item.STOCK_QTY>0?"":"disabled='disabled'"} class="btn btn-danger btn-rounded waves-effect waves-light text-white">
															<span> <mtag:message key="WEB.M4340RECORDSMPARTSUSAGE.USE" /><!-- Use --> </span>
														</button></td>
												</tr>
											</c:forEach> 

											</tbody>
										</table>
									</div>
								</div>
							</div>
						</div>

					</c:if>
					<div class="row">
						<div class="col-lg-12 pull-left">
			 
							<div class="pull-right m-t-20">
								 <a href="#">
									<button type="button" onclick="submitAction('exportStock')" class="btn btn-danger waves-effect waves-light">
										<span><!-- Generate Usage Report --><mtag:message key="WEB.M4340RECORDSMPARTSUSAGE.GENERATE" /></span> <i class="fa fa-file-text-o m-l-5"></i>
									</button>
								</a>
							</div>
						</div>
					</div>
					<html:hidden property="smPartId" styleId="smPartId" />
					<html:hidden property="method" styleId="method" />
				</html:form>
			</div>
			<!-- /.row -->


		</div>
		<!-- /.container-fluid -->
		<footer class="footer text-center"> <!-- Copyright &copy; Getac Inc. All rights reserved. --><mtag:message key="WEB.CONTACT-APAC.COPRIGHT_RESERVED" /></footer>
	</div>
	<script type="text/javascript">
		$('#liPartsUsage').addClass('active');
	</script>
</body>
</html>