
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
		function submitAction(form, actionMethod) {
			//check sn for addSN
			if("addSN" == actionMethod){
				if($('#sn').val()==''){
					alert("Please input SN!");
					return;
				}
			}
			$('#method').val(actionMethod);
			if ('uploadExcel' != actionMethod)
				$('#fileExcel').remove();
			$(form).submit();
		}

		function uploadExcel(form) {
			//check file validity
			if ($('#fileExcel').val() == '') {
				alert("Please input excel file!");
				return;
			}
			form.enctype = 'multipart/form-data';

			submitAction(form, 'uploadExcel');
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
		<div id="page-wrapper">
			<div class="container-fluid">
				<div class="row bg-title">
					<div class="col-lg-3 col-md-4 col-sm-4 col-xs-12">
						<h4 class="page-title"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.MY_ACCOUNT"/><!--   My Account-->
</h4>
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
									<c:if test="${not empty m3230RegisterProductForm.message}">
										<div class="text-danger">${m3230RegisterProductForm.message}</div>
									</c:if>

									<form:form action="${ctx}/m3230RegisterProductAction.do" cssClass="form-inline" id="m3230RegisterProductForm"
										method="post" modelAttribute="m3230RegisterProductForm">
										<div class="col-md-12">
											<p class="p-b-20"><mtag:message key="WEB.M3230REGISTERPRODUCT.REGISTERED_MORD"/>
											 <!--By registering, you verify ownership of your Getac product. Create a Getac GSS user
												account to manage your registered products, get helpful product support information, track online parts &amp;
												accessory orders from GSS and e-Store, and much more.  --></p>
										</div>
										<div class="col-md-4">
											<div class="form-group">
												<h2 class="col-md-12 text-danger"><mtag:message key="WEB.M3230REGISTERPRODUCT.REGISTER_YOUR_PRODUCTS"/><!--Register your products-->
												</h2>
												<p class="p-l-10 p-b-10"><mtag:message key="WEB.M3230REGISTERPRODUCT_REMARK"/><!-- Please enter product serial number already know your Product serial number? Great! -->
												</p>
												<label class="col-md-12"><mtag:message key="WEB.M1801SEARCHSN.SERIAL_NUMBER"/><!--Serial Number-->
												</label>
												<div class="col-md-12">

													<input name="sn" type="text" class="form-control" id="sn" />
													<p>
														<span class="help-block"><a href="#" data-toggle="modal" data-target="#responsive-modal">
														<mtag:message key="WEB.M1801SEARCHSN.HOW_NUMBER"/><!--How do I find my product serial number?-->
														</a></span>
													</p>
												</div>
												<div class="col-md-12">
													<a href="#">
														<button class="btn btn-danger" type="button" onclick="submitAction(this.form,'addSN');"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.SUBMIT"/><!--Submit--></button>
													</a>
												</div>
											</div>
										</div>

										<div class="col-md-2 text-center p-t-40 m-t-20 border-center" style="min-height: 300px">
											<div class="m-t-40">
												<label class="bg-grey btn-circle btn-xl text-white m-t-10 p-t-20"><mtag:message key="WEB.M3230REGISTERPRODUCT.OR"/><!--OR--></label>
											</div>
										</div>
										<div class="col-md-6">
											<div class="form-group">
												<h2 class="col-md-12 text-danger"><mtag:message key="WEB.M3230REGISTERPRODUCT.ADDING_EXCEL"/><!--Adding Serial Numbers Through Excel--></h2>
												<label class="col-md-12"><mtag:message key="WEB.M3230REGISTERPRODUCT.STEP_1"/><!--Step 1.--></label>
												<p class="p-l-10"><mtag:message key="WEB.M3230REGISTERPRODUCT.DOWNLOADABLE_USED_NUMBERS"/><!--Downloadable Example of an Excel File Used to Enable and Add Serial Numbers.--></p>
												<div class="col-md-12 m-b-10 text-right">
													<a href="/MSS/downloadFileAction.do?REFERENCE_ID=M3230_UPLOAD_SN_SAMPLE">
													<button class="btn btn-default" type="button" onclick="downloadSample()"><mtag:message key="WEB.M3230REGISTERPRODUCT.DOWNLOAD_EXCEL_SAMPLE"/><!--Download Excel Sample--></button>
													</a>
												</div>
												<label class="col-md-12"><mtag:message key="WEB.M3230REGISTERPRODUCT.STEP_2"/><!--Step 2.--></label>
												<p class="p-l-10"><mtag:message key="WEB.M3230REGISTERPRODUCT.EXCEL_SHEET"/><!--Upload Getac's serial number from a Excel sheet.--></p>
												<div class="form-group col-md-12">
													<div class="col-sm-6">
														<div class="fileinput fileinput-new" data-provides="fileinput">
															<span class="btn btn-default btn-file"><span><mtag:message key="WEB.M3230REGISTERPRODUCT.CHOOSE_FILE"/><!--Choose file--></span>
															<input type="file" id="fileExcel" name="fileExcel" onchange="$('#fileSpan').text(this.value)"/></span> 
															<span class="fileinput-filename"></span><span class="fileinput-new" id="fileSpan"><mtag:message key="WEB.M3230REGISTERPRODUCT.NO_FILE_SHOESN"/><!--No file chosen--></span>
														</div>

													</div>

													<div class="col-md-6 col-sm-12">
														<button class="btn btn-danger"  type="button" onclick="uploadExcel (this.form)"><mtag:message key="WEB.M3230REGISTERPRODUCT.UPLOAD_EXCEL_FILE"/><!--Upload Excel File--></button>
													</div>
												</div>


											</div>
										</div>
										<div class="clearfix"></div>
										<hr>
										<div class="col-md-12">
											<div class="form-group">
												<h2 class="col-md-12 text-danger"><mtag:message key="WEB.M3230REGISTERPRODUCT.CHECK_PRODUCTS"/><!--Check and Download the list of Registered Products--></h2>
												<p class="p-l-10 p-b-20"><mtag:message key="WEB.M3230REGISTERPRODUCT.LIST_VIEW"/><!-- Let's get your registered Product List. Please click on the buttons below to
													view or download the list. --></p>
											</div>
											<div class="col-sm-12 text-right">
												<a href="#">
													<button class="btn btn-danger" onclick="submitAction (this.form,'listSN')"> 
														<mtag:message key="WEB.M3230REGISTERPRODUCT.VIEW"/><!--View--></button>
												</a>&nbsp; &nbsp;
												
												<a href="#">
													<button class="btn btn-danger" onclick="submitAction (this.form,'downloadResult')"> 
														<mtag:message key="WEB.M3230REGISTERPRODUCT.DOWNLOAD"/><!--Download--></button>
												</a>
											</div>
										</div>
										<form:hidden path="method" id="method" />
									</form:form>
									<div class="clearfix"></div>
									<%@ include file="/GUSAWeb/web/header/DivFindSN.jsp"%>
								</div>
							</div>
						</div>
					</div>
					<!-- /.row -->
				</div>
				<!-- /.container-fluid -->
				<footer class="footer text-center"><mtag:message key="WEB.M3340CREATERMAADDRESS.COPYRIGHT"/> <!--Copyright--> &copy; <mtag:message key="WEB.M3340CREATERMACONFIRMATION.GETAC_INC"/><!--Getac Inc. All rights reserved.--> </footer>
			</div>
			<!-- /#page-wrapper -->
		</div>


	</div>
	<script type="text/javascript">
		$('#liMyAccount').addClass('active');
		$('#liUploadSNTab').addClass('active tab');
	</script>
</body>
</html>