
<%@ include file="/Header/TagHeader.jsp"%>
<html>
<%@ include file="/GUSAWeb/web/header/WebHead.jsp"%>


<body class="fix-sidebar">
	<%@ include file="/Header/JQueryValidationHeader.jsp"%>
	<script type="text/javascript">
		//modify a user
		function modifyUser( userEmpSysId) {
			$('#userEmpSysId').val(userEmpSysId);
			$('#method').val("initUser");
			$('#M1110ActionForm').submit();
		}

		//cancel a user
		function cancelUser( userEmpSysId) {
			swal({
				  title: '<mtag:message key="WEB.CANCEL_USER" escapeJS="true" />',
				  text: '<mtag:message key="WEB.CANCEL_THIS_USER" escapeJS="true" />',
				  type: "warning",
				  showCancelButton: true,
				  confirmButtonClass: "btn-danger",
				  confirmButtonText: '<mtag:message key="WEB.CANCEL_IT" escapeJS="true" />',
				  cancelButtonText: '<mtag:message key="WEB.DO_NOT_CANCEL_IT" escapeJS="true" />',
				  closeOnConfirm: false
			},
			function(){
				$('#userEmpSysId').val(userEmpSysId);
				$('#method').val("cancelUser");
				$('#M1110ActionForm').submit();
			});
		}
	</script>
	<!-- Preloader -->
	<div class="preloader">
		<div class="cssload-speeding-wheel"></div>
	</div>
	<div id="wrapper">

		<%@ include file="/GUSAWeb/web/header/WebTop.jsp"%>
		<%@ include file="/GUSAWeb/web/header/WebLeftNav.jsp"%>

		<!-- Page Content -->
		<div id="page-wrapper">
			<div class="container-fluid">
				<div class="row bg-title">
					<div class="col-lg-3 col-md-4 col-sm-4 col-xs-12">
						<h4 class="page-title"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.MY_ACCOUNT"/><!-- My Account--> </h4>  </div>
					<div class="col-lg-9 col-sm-8 col-md-8 col-xs-12">
						<ol class="breadcrumb">
							<li><a href="../index.html"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.HOME"/><!-- Home--></a></li>
							<li class="active"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.MY_ACCOUNT"/><!--   My Account--> </li>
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

									<div class="clearfix"></div>
									<hr>
									<form:form action="${ctx}/M1110action.do" id="M1110ActionForm" cssClass="form-horizontal form-material"
										method="post" modelAttribute="M1110ActionForm">
										<table class="table">
											<caption>
											<mtag:message key="WEB.M1190GUSAUSERPROFILE.USER_NAME" /><!-- Users of -->  ${org_eng_name} &nbsp; 
												<button type="submit"><i class="fa fa-plus-circle text-danger fa-2x"></i></button> 
											</caption>
											 <thead>
                  							<tr>
												<td><mtag:message key="WEB.M1110LISTBRANCH.INDEX"/>  <!--index --></td>
												<td><mtag:message key="WEB.USER_FULL_NAME"/><!-- User Full Name --></td>
												<td><mtag:message key="WEB.M1110ADDMODIFYUSER.USER_LOGIN_ID"/>  <!--User Login ID--></td>
												<td><mtag:message key="WEB.M1110LISTBRANCH.CREATE_DATE"/><!--Create Date--></td>
												<td><mtag:message key="WEB.M1110LISTBRANCH.ACTION"/><!--Action--></td>
											</tr>
											</thead>
											<c:if test="${not empty M1110ActionForm.userList}">
												<c:forEach items="${M1110ActionForm.userList}" var="item" varStatus="itemIndex">
													<tr>
														<td>${itemIndex.count}</td>
														<td>${item.EMP_ENG_NAME}</td>
														<td>${item.EMP_PID}</td>
														<td><fmt:formatDate type="date" value="${item.CREATE_DATE}" /></td>
														<td> 
															<a href="javascript:modifyUser('${item.EMP_SYS_ID}')" data-toggle="tooltip" data-original-title="<mtag:message key="WEB.BUTTON_MODIFY"/>"> 
															<i class="fa fa-gear text-info fa-2x"></i> </a>
															<c:if test="${emp_sys_id!=item.EMP_SYS_ID}">
																<a href="javascript:cancelUser('${item.EMP_SYS_ID}')" data-toggle="tooltip" data-original-title='<mtag:message key="WEB.BUTTON_CANCEL"/>'> 
																<i class="fa fa-close text-danger fa-2x"></i> </a> 
															</c:if>
														</td>
													</tr>
												</c:forEach>
											</c:if>

										</table>
										<input type="hidden" name="method" id="method" value="initUser" />
										<input type="hidden" name="userEmpSysId" id="userEmpSysId" value="" />
									</form:form>
								</div>
							</div>
						</div>
					</div>
				</div>
				<!-- /.row -->

			</div>


			<!-- /.container-fluid -->
			<footer class="footer text-center"><mtag:message key="WEB.M3340CREATERMAADDRESS.COPYRIGHT"/><!-- Copyright--> &copy;<mtag:message key="WEB.M3340CREATERMACONFIRMATION.GETAC_INC"/> <!-- Getac Inc. All rights reserved.--> </footer>
		</div>
	</div>
	<script type="text/javascript">
		$('#liMyAccount').addClass('active');
		$('#liUsersTab').addClass('active tab');
	</script>
</body>
</html>