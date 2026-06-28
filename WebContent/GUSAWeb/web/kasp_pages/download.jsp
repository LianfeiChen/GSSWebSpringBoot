<%@ include file="/Header/TagHeader.jsp"%>
<html lang="en">

<c:if test="${is_KA=='Y'}">
<%@ include file="/GUSAWeb/web/kasp_header/kasp_WebHead.jsp"%>
</c:if>
<c:if test="${is_KA!='Y'}">
<%@ include file="/GUSAWeb/web/header/WebHead.jsp"%>
</c:if>

 

<body class="fix-sidebar fix-header">
	<script type="text/javascript">
		function getModelSel(a) {
			var product = $(a).val();
			if (product == null || product == "") {
				$("#modelSel").empty();
				var opt = "<option value=''>Select Model</option>";
				$("#modelSel").append(opt);
				$("#modelSel").attr("disabled", "disabled");
			} else {
				$("#modelSel").attr("disabled", "disabled");
				jQuery
						.ajax({
							url : "${ctx}/biosDriverAction.do",
							type : "post",
							dataType : "json",
							data : {
								method : 'getModelList',
								productTypeName : product
							},
							error : function(data) {
								alert("Fail to get Model list!");
							},
							success : function(data, status) {
								var options = "<option value=''>Select Model</option>";
								if (data[0] != null) {
									for (var i = 0; i < data.length; i++) {
										options += "<option value='"+data[i].PRODUCTCATEGORYNAME+"'>"
												+ data[i].PRODUCTCATEGORYNAME
												+ "</option>";
									}
								}
								$("#modelSel").empty();
								$("#modelSel").append(options);
								$("#modelSel").attr("disabled", false);
							},
							async : true
						});
			}
		}

		function getFiles(a) {
			var productTypeName = $("#productSel").val();
			var productCategoryName = $("#modelSel").val();
			var sn = $("#snText").val();
			var data;
			if (a == 1) {
				if (productTypeName == "" || productCategoryName == "") {
					alert("Please select the option");
					return false;
				}
				data = {
					method : "getFilesByCatalog",
					productTypeName : productTypeName,
					productCategoryName : productCategoryName
				};
			}
			if (a == 2) {
				if (sn == "") {
					alert("Please input System SN");
					return false;
				}
				data = {
					method : "getFilesBySn",
					serial_number : sn
				};
			}
			//clear category first
			$("#downloadProductCategoryName").text('');
			
			jQuery
					.ajax({
						url : "${ctx}/biosDriverAction.do",
						type : "post",
						dataType : "json",
						data : data,
						beforeSend:function(){ 
							$('.preloader').show();
					    },
					    complete: function(){
					        $('.preloader').hide();
					     },
						error : function(data) {
							alert("Fail to get Files!");
						},
						success : function(data, status) {
							$("#downloadDivTbody").empty();
							var dom = "";
							if (a == 1) {
								$("#downloadProductCategoryName").text( productCategoryName);
							} else {
								if(data.length>0 && data[0]){
									$("#downloadProductCategoryName").text( sn + " - " + data[0].PRODUCTCATEGORYNAME);
								}	
								else {
									alert("Unable to find BIOS or Driver for "+sn);
									return;
								}
							}
							for (var i = 0; i < data.length; i++) {
								var description = data[i].DESCRIPTION;
								var lastUpdateTime = data[i].LASTUPDATETIME;
								var fileSize = data[i].FILESIZE;
								var fileName = data[i].FILENAME;
								var fileId = data[i].FILEID;
								var productCategoryId = data[i].PRODUCTCATEGORYID;
								var url = data[i].URL;
								if(url){
									dom += "<tr><td><h4>"
										+ description
										+ " -<small>"
										+ " - "
										+ " </small><br>"
										+ "<small class='text-primary'>"
										+ "</small></h4><div class='text-right'>"
										+ "<a href='"+url+"'>"
										+ "<button type='submit' class='btn btn-danger'><mtag:message key='WEB.M3230REGISTERPRODUCT.DOWNLOAD'/></button></a></div></td></tr>";
								}
								else{
									dom += "<tr><td><h4>"
										+ description
										+ " -<small>"
										+ lastUpdateTime
										+ " - "
										+ fileSize
										+ " </small><br>"
										+ "<small class='text-primary'>"
										+ fileName
										+ "</small></h4><div class='text-right'>"
										+ "<a href='//support.getac.com/Service/FileReader/Index?fileid="
										+ fileId
										+ "&cateid="
										+ productCategoryId
										+ "'>"
										+ "<button type='submit' class='btn btn-danger'><mtag:message key='WEB.M3230REGISTERPRODUCT.DOWNLOAD'/></button></a></div></td></tr>";
								}		
							}
							$("#downloadDivTbody").append(dom);
							$("#downloadDiv").css("display", "block");
						},
						async : true
					});

		}
	</script>
	<!-- Preloader -->
	<div class="preloader">
		<div class="cssload-speeding-wheel"></div>
	</div>
	<div style="display: none; ">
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
					<!-- .page title -->
					<div class="col-lg-3 col-md-4 col-sm-4 col-xs-12">
						<h4 class="page-title">
							<c:if test="${is_KA!='Y'}">
									<mtag:message key="WEB.M1110ADDMODIFYBRANCH.MY_ACCOUNT" />
								</c:if>
								<c:if test="${is_KA=='Y'}">
									<mtag:message key="WEB.M3230REGISTERPRODUCT.DOWNLOAD" />
								</c:if>
						<%-- ${is_KA!='Y'?'My Account':'Download'} --%></h4>
					</div>
					<!-- /.page title -->
					<!-- .breadcrumb -->
					<div class="col-lg-9 col-sm-8 col-md-8 col-xs-12">
						<ol class="breadcrumb">
							<li><a href="#"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.HOME"/><!-- HOME --></a></li>
							<li class="active">
								
							<c:if test="${is_KA!='Y'}">
									<mtag:message key="WEB.M1110ADDMODIFYBRANCH.MY_ACCOUNT" />
								</c:if>
								<c:if test="${is_KA=='Y'}">
									<mtag:message key="WEB.M3230REGISTERPRODUCT.DOWNLOAD" />
									</c:if>
							<%-- ${is_KA!='Y'?'My Account':'Download'} --%></li>
						</ol>
					</div>
					<!-- /.breadcrumb -->
				</div>

				<!--div class="row">
					<div class="col-sm-12">
						<div class="white-box">
							<h3 class="box-title m-b-0">You can select the catalog to search files.</h3>

							<div class="form-group">
								<!-- search by product&model --
								<div class="input-group m-t-10">
									<div class="col-md-3">
										<select class="validate[required] form-control" id="productSel" onchange="getModelSel(this)">
											<option value="">Select Product</option>
											<option value="Notebook">Notebook</option>
											<option value="Tablet">Tablet</option>
											<option value="Handheld">Handheld</option>
											<option value="Software">Software</option>
											<option value="Veretos">Getac Video</option>
										</select>
									</div>
									<div class="col-md-3">
										<select class="validate[required] form-control" id="modelSel" disabled="disabled">
											<option value="">Select Model</option>
										</select>
									</div>
									<span class="input-group-btn">
										<button type="button" class="btn waves-effect waves-light btn-danger btn-custom collapseble"
											onclick="getFiles(1)">SEARCH</button>
									</span>
								</div>
								<!-- search by product&model --
								 
								<!-- /.row --

							</div>

						</div>
					</div>
				</div-->


				<div class="row">
					<div class="col-sm-12">
						<div class="white-box">
							<c:if test="${is_KA!='Y'}">
							<%@ include file="/GUSAWeb/web/pages/MyAccountInc.jsp"%>
							</c:if>
							<h3 class="box-title m-b-0"><mtag:message key="WEB.M3230REGISTERPRODUCT.DOWNLOAD"/><!-- Download --></h3>
							<p class="text-muted m-b-30"></p>
							<div class="form-group">
								<div class="input-group m-t-10">
									<input type="text" id="snText" name="" class="form-control" placeholder="Serial Number"> <span
										class="input-group-btn">
										<button type="button" class="btn waves-effect waves-light btn-danger btn-custom collapseble"
											onclick="getFiles(2)"><mtag:message key="WEB.M3340CREATERMAPRODUCT.SERIAL"/><!-- SEARCH --></button>
									</span>
								</div>
								<p>
									<span class="help-block"><a href="#" data-toggle="modal" data-target="#responsive-modal"><mtag:message key="WEB.M1801SEARCHSN.HOW_NUMBER"/><!-- How do I
											find my product serial number? --></a></span>
								</p>
								<div id="responsive-modal" class="modal fade" tabindex="-1" role="dialog" aria-labelledby="myModalLabel"
									aria-hidden="true" style="display: none;">
									<div class="modal-dialog">
										<div class="modal-content">
											<div class="modal-header">
												<button type="button" class="close" data-dismiss="modal" aria-hidden="true">&times;</button>
												<h4 class="modal-title"><mtag:message key="WEB.DIVFINDSN.WHERE_NUMBER"/><!-- Where to Find your Serial Number. --></h4>
											</div>
											<div class="modal-body">

												<div class="where_serial_block">
													<p>
														<b><mtag:message key="WEB.DIVFINDSN.1_ON_BOX"/><!-- 1. On your Original Getac Box --> </b>
													</p>
													<div class="img_block">
														<img src="${ctx}/GUSAWeb/plugins/images/original_box.png" width="225" height="130" alt="Original Box">
													</div>
													<p><mtag:message key="WEB.DIVFINDSN.THE_LOCATED_BOX"/><!-- The serial number is located on the side of your original Getac product box. --></p>
												</div>

												<div class="where_serial_block">
													<p>
														<b><mtag:message key="WEB.DIVFINDSN.2_ON_PRODUCT"/><!-- 2. On your Getac Product --> </b>
													</p>
													<div class="img_block">
														<img src="${ctx}/GUSAWeb/plugins/images/original_product.png" width="225" height="130"
															alt="Original Product">
													</div>
													<p><mtag:message key="WEB.DIVFINDSN.THE_USUALLT_TABLES"/><!-- The serial number is usually located on the bottom or back of Getac notebook and tablets. --></p>
												</div>

												<div class="clearfix"></div>

												<div class="note">
													<code><mtag:message key="WEB.DIVFINDSN.NOTE_OWNERS"/><!-- Note for handheld owners: --></code>
													<br><mtag:message key="WEB.DIVFINDSN.THE_SERIAL_COMPARTMENT"/><!-- The serial number for handheld computers is usually located in the battery compartment. -->
												</div>
											</div>
											<div class="modal-footer">
												<button type="button" class="btn btn-default waves-effect" data-dismiss="modal"><mtag:message key="WEB.DIVFINDSN.CLOSE" /><!-- Close --></button>
											</div>
										</div>
									</div>
								</div>
								<!-- /.row -->

							</div>
							<!-- download bios/driver -->
							<div class="m-t-15 dn" id="downloadDiv">
								<div class="well nonborder">
									<!--box-->
									<p class="text-muted"></p>
									<div class="table-responsive">
										<table class="table color-bordered-table inverse-bordered-table">
											<thead>
												<tr>
													<th id="downloadProductCategoryName"></th>
												</tr>
											</thead>
											<tbody id="downloadDivTbody">

											</tbody>
										</table>
									</div>
									<!-- /.box-->
								</div>
							</div>
							<!-- download bios/driver -->
						</div>
					</div>
				</div>


			</div>
		</div>
	</div>
	<!-- </div> -->

	<!-- </div> -->
	<!-- /.container-fluid -->
	<footer class="footer text-center"><mtag:message key="WEB.M3340CREATERMAADDRESS.COPYRIGHT"/><!-- Copyright--> &copy;<mtag:message key="WEB.M3340CREATERMACONFIRMATION.GETAC_INC"/> <!-- Getac Inc. All rights reserved.--></footer>
	<!-- </div> -->
	<!-- /#page-wrapper -->
	<!--  </div> -->
	<!-- /#wrapper -->
	<c:if test="${is_KA!='Y'}">
	<script type="text/javascript">
		$('#liMyAccount').addClass('active');
		$('#liDownloadTab').addClass('active tab');
	</script>
	</c:if>
</body>
</html>
