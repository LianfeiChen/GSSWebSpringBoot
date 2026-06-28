
<%@ include file="/Header/TagHeader.jsp"%>
<html>
<%@ include file="/GUSAWeb/web/header/WebHead.jsp"%>


<body class="fix-sidebar">
<%@ include file="/Header/JQueryValidationHeader.jsp"%>
<script type="text/javascript">
	jQuery(document).ready(
			function() {
				// binds form submission and fields to the validation engine
				jQuery("#M1110ActionForm").validationEngine();
				//add trigger when validation succeed: disable all buttons
				$("#M1110ActionForm").bind("jqv.form.result",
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
	var oldUsername = "${M1110ActionForm.username}";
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
	<%@ include	file="/GUSAWeb/web/header/WebTop.jsp"%> 
	<%@ include	file="/GUSAWeb/web/header/WebLeftNav.jsp"%> 

<!-- Page Content -->
<div id="page-wrapper">
<div class="container-fluid">
<div class="row bg-title">
<div class="col-lg-3 col-md-4 col-sm-4 col-xs-12">
<h4 class="page-title"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.MY_ACCOUNT" /> <!--My Account--> </h4>   
</div>
<div class="col-lg-9 col-sm-8 col-md-8 col-xs-12">   
<ol class="breadcrumb">
	<li><a href="../index.html"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.HOME"/><!--Home--> </a></li>
	<li class="active"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.MY_ACCOUNT" /><!--My Account--></li>
</ol>
</div>
<!-- /.col-lg-12 --></div>

<!-- .row -->
<div class="row">
<div class="col-md-12 col-xs-12">
<div class="white-box">
	<!-- my account menu--> 
	<%@ include	file="/GUSAWeb/web/pages/MyAccountInc.jsp"%>
<div class="tab-content">
<div class="tab-pane active" id="home">

<div class="clearfix"></div>
<html:form action="/M1110action.do" styleId="M1110ActionForm" 	styleClass="form-horizontal form-material" method="post">
	<c:if test="${not empty M1110ActionForm.message}">
		<div class="text-danger">${M1110ActionForm.message}</div>
	</c:if>
	<div class="form-group">
	<h2 class="col-md-12 text-danger">
		<c:if test="${not empty M1110ActionForm.userEmpSysId}"><mtag:message key="WEB.M1110ADDMODIFYUSER.MODIFY_USER"/><!--Modify User--></c:if>
		<c:if test="${empty M1110ActionForm.userEmpSysId}"><mtag:message key="WEB.M1110ADDMODIFYUSER.CREATE_USER"/>    <!--  Create User--></c:if>
	</h2>
	<label class="col-md-12"><mtag:message key="WEB.M1110ADDMODIFYUSER.USER_LOGIN_ID"/><!--User Login Id--></label>
	<div class="col-md-10"><html:text
		styleClass="form-control form-control-line validate[required,minSize[8],maxSize[100],custom[email]]"
		property="username" styleId="username" size="20" maxlength="100"
		onchange="checkUsername(this.value)" /> <small class="text-danger">
		<mtag:message key="WEB.M1110ADDMODIFYUSER.USER_LOGIN_EMAIL_ADDRESS"/>
		<!--User Login Id should be an email address. --></small></div>
	</div>


	<div class="form-group"><label class="col-md-12">
	<mtag:message key="WEB.USER_FULL_NAME"/><!-- User Full Name --></label>
	<div class="col-md-10"><html:text property="firstname"
		styleClass="form-control form-control-line validate[required]" /></div>
	</div>


	<c:if test="${not empty M1110ActionForm.userEmpSysId}">
		<!--div class="form-group">
		<h2 class="col-md-12 text-danger">Change Password</h2>
		<label class="col-md-12">Verify Current Password</label>
		<div class="col-md-10">
			<input type="password" name="oldPassword" value="" class="form-control form-control-line">
		</div>
	</div-->
	</c:if>
	<div class="form-group"><label class="col-md-12">
	<mtag:message key="WEB.M1110ADDMODIFYBRANCH.PASSWORD"/>
	<!--Password-->
	<code><mtag:message key="WEB.M1110ADDMODIFYBRANCH.GENERATE_STRONGER_PASSWORD"/><!--Generate stronger password--></code></label>
	<div class="col-md-10"><html:password property="password"
		styleId="password"
		styleClass="form-control form-control-line validate[required,minSize[8]]"
		size="20" maxlength="20" /> <small class="text-danger">
		<mtag:message key="WEB.M1110ADDMODIFYBRANCH.8_CHARACTER_DIGIT"/>
		<!-- 8 characters minimum, One uppercase character, One digit. --></small></div>
	</div>
	<div class="form-group"><label class="col-md-12">
	<mtag:message key="WEB.M1110ADDMODIFYUSER.CONFIRM_NEW_PASSWORD"/>
	<!-- Confirm New Password --></label>
	<div class="col-md-10"><html:password property="cfmpwd"
		styleId="cfmpwd"
		styleClass="form-control form-control-line validate[required,equals[password]]"
		size="20" maxlength="20" /></div>
	</div>
	<div class="form-group">
	<div class="col-sm-12 text-right">
	<button class="btn btn-danger"><c:if
		test="${not empty M1110ActionForm.userEmpSysId}">
		<mtag:message key="WEB.M1110ADDMODIFYUSER.UPDATE"/>
		<!--Update--></c:if> <c:if
		test="${empty M1110ActionForm.userEmpSysId}">
		<mtag:message key="WEB.M1110ADDMODIFYUSER.CREATE"/>
		<!--Create-->
		</c:if></button>
	</div>
	</div>
	<html:hidden property="userEmpSysId" styleId="userEmpSysId" />
	<input type="hidden" name="method" 		value="${empty M1110ActionForm.userEmpSysId?'addUser':'updateUser'}">
</html:form>
</div>
</div>
</div>
</div>
</div>
<!-- /.row -->
</div>


<!-- /.container-fluid --> <footer class="footer text-center">

<mtag:message key="WEB.M3340CREATERMAADDRESS.COPYRIGHT"/>
<!--  Copyright --> 
&copy;<mtag:message key="WEB.M3340CREATERMACONFIRMATION.GETAC_INC"/> <!-- Getac Inc. All rights reserved. --> </footer></div>
</div>
<script type="text/javascript">
	$('#liMyAccount').addClass('active');
	$('#liUsersTab').addClass('active tab');
</script>
</body>
</html>