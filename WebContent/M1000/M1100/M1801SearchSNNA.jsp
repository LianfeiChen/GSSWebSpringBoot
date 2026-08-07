<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="/WEB-INF/mitac-tag.tld" prefix="mtag"%>
<!DOCTYPE HTML>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<html lang="en">
<head>
<title>Query SN</title>
<meta charset="utf-8">
<meta http-equiv="X-UA-Compatible" content="IE=edge">
<meta name="viewport" content="width=device-width, initial-scale=1">

<!--[if lt IE 9]>
    <script src="${ctx}/GUSAWeb/web/js/html5shiv.js"></script>
    <script src="${ctx}/GUSAWeb/web/js/respond.min.js"></script>
<![endif]-->
<!--  javascripts -->
<script type="text/javascript">
if("undefined"==typeof(jQuery))
	document.write('<script type="text/javascript" src="/WEB/scripts/jquery.js"><\/script><script type="text/javascript" src="/WEB/scripts/jquery-migrate.js"><\/script>');
</script>
<script type="text/javascript">
if(typeof(nobootstrap)=="undefined" || nobootstrap==false){
	document.write('<script type="text/javascript" src="/WEB/scripts/jquery.js"><\/script><script type="text/javascript" src="/WEB/scripts/jquery-migrate.js"><\/script>');
	document.write('<link rel="stylesheet" href="/WEB/css/bootstrap.css">');
	document.write('<link rel="stylesheet" href="/WEB/css/bootstrap-theme.css">');
	document.write('<link rel="stylesheet" href="/WEB/css/bootstrap-getac.css">');
	document.write('<script type="text/javascript" src="/WEB/scripts/bootstrap.js"><\/script>');
}
</script>

	
<!--  javascripts -->
<script  type="text/javascript" src="${ctx}/scripts/checkform.js"></script>
<script  type="text/javascript" src="${ctx}/scripts/utils.js?ver=1.3"></script>

<%@ include file="/GUSAWeb/web/header/WebHead.jsp"%>
<%
	com.mitac.struts.MSSAction.getLang(request, session);
%>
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

	var nextUrl = "";
	function processAction(actionUrl) {
		//show div to process login
		nextUrl = actionUrl;
		$('#divLoginForm, #shade').fadeIn('fast');
	}
	function hideLoginForm() {
		$('#divLoginForm, #shade').fadeOut();
	}
	function checkLogin(form) {
		var param = {
			method : "login",
			sub : "ajaxLogin",
			username : $('#userName').val(),
			password : $('#passWord').val()
		};
		//callJQueryAjax("m3340CreateRMAAction.do", param, callBackAddress, "Fail to Validate Address Detail!" );
		jQuery.ajax({
			url : "loginAction.do",
			type : "post",
			dataType : "json",
			data : param,
			timeout : 20000,
			error : function(data) {
				alert("Fail to Login!");
				bRet = false;
			},
			success : function(data, status) {
				if (!data.success) {
					alert(data.message);
				} else {
					location.href = nextUrl;
				}
			},
			async : false
		});
	}
	function gotoAUrl(btnCtrl) {
		url = $(btnCtrl).parent().attr('href');
		location.href = url;
	}
</script>

<style type="text/css">
.formBlock {
	background: #464646;
	/*float: left;*/
	margin: 20px 20px 10px 20px;
	padding: 30px 40px 30px;
}


h2.search_text {
	color: #fff;
	font-size: 22px;
	font-weight: bold;
	margin-top: 3px;
}

.formBlock .btn {
	height: 55px;
}

td.lead {
	vertical-align: middle;
}

p.m-b-30 {
	text-align: left;
}
</style>
</head>
<body ONLOAD="$('#sn').focus();">


	<%@ include file="/GUSAWeb/web/header/DivFindSN.jsp"%>
	<!-- Preloader -->
	<div class="preloader">
		<div class="cssload-speeding-wheel"></div>
	</div>


	<section id="wrapper" class="login-register">

		<div class="preloader">
			<div class="cssload-speeding-wheel"></div>
		</div>

		<div class="login-box-warranty">
			<div class="row">
				<form:form action="${ctx}/m1801SearchSNAction" method="post" modelAttribute="m1801SearchSNForm" onsubmit="return checkSearch();">
				<div class="col-sm-12">
					<div class="white-box">
						<div class="text-center">
							<img src="${ctx}/GUSAWeb/plugins/images/eliteadmin-text-dark.png">
							<h3 class="text-danger">SERVICE SYSTEM</h3>
							<hr>

						</div>
						<h2 class="text-danger">Warranty Check</h2>
						<h3 class="box-title m-b-0">To verify your warranty status, please enter your serial number below.</h3>
						<p class="text-muted m-b-30"></p>
						<div class="form-group">
							<div class="input-group m-t-10">
								<form:input path="sn" id="sn" cssClass="form-control textBox AUTO_UPPERCASE" maxlength="20" />
								<span class="input-group-btn">
									<button type="submit" class="btn waves-effect waves-light btn-danger btn-custom collapseble">Search</button>
								</span>
							</div>
							<p>
								<span class="help-block"><a href="#" data-toggle="modal" data-target="#responsive-modal">How do I
										find my product serial number?</a> </span>
							</p>
							<!-- /.row -->

						</div>
						<c:if test="${not empty  m1801SearchSNForm.sn}">
							<div class="m-t-15 collapseblebox">
								<div class="well nonborder-warranty">
									<c:if test="${empty m1801SearchSNForm.standardWarrantyList}">
										<h3>
											<mtag:message key="WEB.NOT_FOUND_SN" />
											: ${m1801SearchSNForm.sn}
										</h3>
									</c:if>
									<!--box-->

									<c:if test="${not empty m1801SearchSNForm.standardWarrantyList}">
										<h3>
											<mtag:message key="WEB.STANDARD_WARRANTY_INFO" />
										</h3>
										<p class="text-muted"></p>
										<div class="table-responsive">
											<table class="table color-bordered-table inverse-bordered-table">
												<thead>

													<tr>
														<th><mtag:message key="WEB.Serial_Number" /></th>
														<th><mtag:message key="WEB.PN" /></th>
														<th><mtag:message key="WEB.Model" /></th>
														<th><mtag:message key="WEB.WARRANTY_EXPIRATION_DATE" /></th>
														<c:if test="${not empty m1801SearchSNForm.standardWarrantyList[0].BATTERY_WARRANTY_EXPIRED_DATE}">
															<th align="center"><mtag:message key="WEB.BATTERY_WARRANTY_EXPIRATION_DATE" /></th>
														</c:if>
													</tr>
												</thead>
												<tbody>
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
												</tbody>
											</table>
										</div>
									</c:if>
									<!-- /.box-->
								</div>
								<c:if test="${not empty m1801SearchSNForm.standardWarrantyList}">
								<div class="form-group text-right">
									<c:if test="${cookie.NACountry.value =='CA'}">
										<a href="${ctx}/m3340CreateRMAAction.do?method=layoutProduct&funcId=M3340&sn=${m1801SearchSNForm.sn}">
											<button type="button" class="btn waves-effect waves-light btn-danger btn-custom collapseble" onclick="gotoAUrl(this)">Create Service Request</button>
										</a>
									</c:if>
									<c:if test="${cookie.NACountry.value =='US'}">
										<c:if test="${m1801SearchSNForm.standardWarrantyList[0].IOW=='0' }">
											<a href="${ctx}/m3210CreatePartsOrderAction.do?method=layoutOrderItems&sn=${m1801SearchSNForm.sn}">
												<button type="button" onclick="gotoAUrl(this)" class="btn waves-effect waves-light btn-danger btn-custom collapseble">Order Parts</button>
											</a> &nbsp; &nbsp;
											<c:if test="${m1801SearchSNForm.isPilotRunSN=='1'}">
												<a href="${ctx}/m3340CreateRMAAction.do?method=layoutProduct&funcId=M3340&sn=${m1801SearchSNForm.sn}">
													<button type="button" class="btn waves-effect waves-light btn-danger btn-custom collapseble" onclick="gotoAUrl(this)">Create Service Request</button>
												</a>
											</c:if>
											<c:if test="${m1801SearchSNForm.isPilotRunSN!='1'}">
												<a href="https://service.getac.us/" target="_top">
													<button type="button" class="btn waves-effect waves-light btn-danger btn-custom collapseble" onclick="gotoAUrl(this)">Create Service Request</button>
												</a>
											</c:if>
										</c:if>
										<c:if test="${m1801SearchSNForm.standardWarrantyList[0].IOW!='0' }">
											<a href="${ctx}/m3340CreateRMAAction.do?method=layoutProduct&funcId=M3340&sn=${m1801SearchSNForm.sn}">
												<button type="button" class="btn waves-effect waves-light btn-danger btn-custom collapseble" onclick="gotoAUrl(this)">Create Service Request</button>
											</a>
										</c:if>
									</c:if>
								</div>
								</c:if>
							</div>
						</c:if>
					</div>
				</div>
				
				<input type="hidden" name="method" value="searchSN" />
				</form:form>
			</div>
		</div>
	</section>
</body>
</html>
