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
	<script type="text/javascript">
		jQuery(document).ready(
				function() {
					// binds form submission and fields to the validation engine
					jQuery("#M1190ActionForm").validationEngine();

					//add trigger when validation succeed: disable all buttons
					$("#M1190ActionForm").bind("jqv.form.result",
							function(event, errorFound) {
								if (!errorFound) {
									disableAllButtons();
								}
								;
							});
				});

		function checkUsername(username) {
			var param = {
				method : "checkUsername",
				username : username
			};
			callJQueryAjax("commonAjaxAction.do", param, setUserInfo,
					"Fail to verify username!");
		}
		var oldUsername = "${M1190ActionForm.username}";
		function setUserInfo(vResult) {
			if (!vResult.success)
				$('#username').focus();
			else {
				if ("" != vResult.data) {
					var loginId = vResult.data;
					if (oldUsername == $('#username').val())
						return;//id not changed
					alert("Sorry this username has been used by another account, please try other username!");
					$('#username').val("");
					$('#username').focus();
				}
			}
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
		<!-- Page Content -->
		<div id="page-wrapper">
			<div class="container-fluid">
				<div class="row bg-title">
					<div class="col-lg-3 col-md-4 col-sm-4 col-xs-12">
						<h4 class="page-title"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.MY_ACCOUNT"/><!--   My Account--> </h4>

					</div>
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
									<form:form action="${ctx}/M1190Action.do" id="M1190ActionForm" cssClass="form-horizontal form-material"
										method="post" modelAttribute="M1190ActionForm">
										<c:if test="${not empty M1190ActionForm.message}">
											<div class="text-danger">${M1190ActionForm.message}</div>
										</c:if>
										<div class="form-group">
											<h2 class="col-md-12 text-danger"><mtag:message key="WEB.M1190GUSAUSERPROFILE.BASIC_INFORMATION"/><!--Basic Information--></h2>
											<label class="col-md-12"><mtag:message key="WEB.M1190GUSAUSERPROFILE.USER_NAME"/><!--User Name--></label>
											<div class="col-md-12">
												<form:input
													cssClass="form-control form-control-line validate[required,minSize[8],maxSize[100],custom[email]]"
													path="username" id="username" size="20" maxlength="100" tabindex="41"
													onchange="checkUsername(this.value)" />
												<small class="text-danger"><mtag:message key="WEB.M1190GUSAUSERPROFILE.USERNAME_EMAIL_ADDRESS"/><!--Your username should be an email address-->. </small>
											</div>
										</div>


										<div class="form-group">
											<label class="col-md-12"><mtag:message key="WEB.M1190GUSAUSERPROFILE.YOUR_FULL_NAME"/><!--Your Full Name--></label>
											<div class="col-md-12">
												<form:input path="firstname" cssClass="form-control form-control-line validate[required]" />
											</div>
										</div>


										<div class="form-group">
											<h2 class="col-md-12 text-danger"><mtag:message key="WEB.M1190GUSAUSERPROFILE.CHANGE_PASSWORD"/><!--Change Password--></h2>
											<label class="col-md-12"><mtag:message key="WEB.M1190GUSAUSERPROFILE.VERIFY_CURRENT_PASSWORD"/><!--Verify Current Password--></label>
											<div class="col-md-12">
												<input type="password" name="oldPassword" value="" class="form-control form-control-line">
											</div>
										</div>
										<div class="form-group">
											<label class="col-md-12"><mtag:message key="WEB.M1190GUSAUSERPROFILE.NEW_PASSWORD"/><!--New Password--> <code><mtag:message key="WEB.M1110ADDMODIFYBRANCH.GENERATE_STRONGER_PASSWORD"/><!--Generate stronger password--></code></label>
											<div class="col-md-12">
												<form:password path="password" id="password" value=""
													cssClass="form-control form-control-line validate[required,minSize[8]]" size="20" maxlength="20" />
												<small class="text-danger"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.8_CHARACTER_DIGIT"/><!--8 characters minimum, One uppercase character, One digit-->.</small>
											</div>
										</div>
										<div class="form-group">
											<label class="col-md-12"><mtag:message key="WEB.M1110ADDMODIFYUSER.CONFIRM_NEW_PASSWORD"/><!--Confirm New Password--></label>
											<div class="col-md-12">
												<input type="password" id="cfmpwd"
													class="form-control form-control-line validate[required,equals[password]]" size="20" maxlength="20" />
											</div>
										</div>
										<div class="form-group">
											<div class="col-sm-12 text-right">
												<button class="btn btn-danger"><mtag:message key="WEB.M1110ADDMODIFYUSER.UPDATE"/><!--Update--></button>
											</div>
										</div>
										<input type="hidden" name="sub" value="updateGUSAUserProfile" >
									</form:form>
								</div>
							</div>
						</div>
					</div>
				</div>
				<!-- /.row -->

			</div>


			<!-- /.container-fluid -->
			<footer class="footer text-center"><mtag:message key="WEB.M3340CREATERMAADDRESS.COPYRIGHT"/> <!--Copyright--> &copy; <mtag:message key="WEB.M3340CREATERMACONFIRMATION.GETAC_INC"/><!--Getac Inc. All rights reserved.-->  </footer>
		</div>

	</div>
	<script type="text/javascript">
		$('#liMyAccount').addClass('active');
		$('#liProfileTab').addClass('active tab');
	</script>
</body>


</html>