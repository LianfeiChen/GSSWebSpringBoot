<%@ include file="/Header/TagHeader.jsp"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<html>
<head>
<title>Query SN</title>
<%@ include file="/Header/BootstrapHeader.jsp"%>
<%@ include file="/Header/StyleJSHeader.jsp"%>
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
	
	var nextUrl="";
	function processAction(actionUrl){
		//show div to process login
		nextUrl = actionUrl;
		$('#divLoginForm, #shade').fadeIn('fast');
	}
	function hideLoginForm(){
		$('#divLoginForm, #shade').fadeOut();
	}
	function checkLogin(form){
		var param = {
				method: "login",
				sub : "ajaxLogin",
				username: $('#userName').val(),
				password: $('#passWord').val()
			};		
		//callJQueryAjax("m3340CreateRMAAction", param, callBackAddress, "Fail to Validate Address Detail!" );
		jQuery.ajax({
		    url: "loginAction",
		    type: "post",
	        dataType: "json",
	        data: param,
	        timeout:  20000,
	        error: function(data) {
	        	alert("Fail to Login!");
	        	bRet = false;
	        }, 
	        success: function(data, status) {
	        	if(!data.success){
	        		alert(data.message);
	        	}
	        	else{
	        		location.href=nextUrl;
	        	}
	        },
		    async:false
		  });
	}
	function gotoAUrl(btnCtrl){
		url=$(btnCtrl).parent().attr('href');
		location.href=url;
	}	
</script>

<style type="text/css">
.formBlock
{
    background: #464646;
    /*float: left;*/
    margin: 20px 20px 10px 20px;
    padding: 30px 40px 30px;
}

.textBox
{
    border: 0px !important;
    display: inline-block!important;
    color: #000!important;
    float: left!important;
    font-size: 22px!important;
    font-weight: bold!important;
    margin-right: 10px!important;
    padding: 10px 20px!important;
    width: 500px!important;
    outline: none;
}
h2.search_text
{
    color: #fff;
    font-size: 22px;
    font-weight: bold;
    margin-top: 3px;
}
.formBlock .btn
{    
	height: 55px;
}

td.lead
{
	vertical-align: middle;
}

p.m-b-30{
	text-align:left;
}
</style>
</head>
<body ONLOAD="$('#sn').focus();">

	<!-- include menu head -->
	<c:if test="${not empty com_sys_id}">
	<!-- include file="/Header/GUSAWebPortalMenu.jsp"-->
	</c:if>
	
	<div class="container">
		<div class="content_group">
			<div class="content_center">	
				<div class="row"> 
					<form:form action="${ctx}/m1801SearchSNAction" method="post" onsubmit="return checkSearch();" modelAttribute="m1801SearchSNForm">
						<br>
						 <div class="formBlock">
						<table >
							<tr>
								<td  class="lead text-nowrap"><h2 class="search_text"><mtag:message key="WEB.Serial_Number" />:&nbsp;</h2> </td>
								<td><form:input path="sn" id="sn" cssClass="textBox AUTO_UPPERCASE" size="20" maxlength="30" /> </td>
								<td  align='left'><input type="submit" name="btnSearchbySysSN" value="<mtag:message key="WEB.Search" />" class="btn btn-getac" ></td>
							</tr>
						</table>
						<input type="hidden" name="method" value="searchSN" />
						</div>
						
						<!-- show disclaimer-->
						<br>
						<div>
							<!--h4 class="box-title m-b-0">Disclaimer</h4-->
							<p class="text-muted m-b-30 font-13"> <mtag:message key="WEB.WarrantyCheckDisclaimer" /></p>
						</div>	
					</form:form>
				</div>
				<c:if test="${not empty  m1801SearchSNForm.sn}">
					<div class="row">
						<c:if test="${empty m1801SearchSNForm.standardWarrantyList}">
							<h3><mtag:message key="WEB.NOT_FOUND_SN"/>: ${m1801SearchSNForm.sn}</h3>
						</c:if>
						<c:if test="${not empty m1801SearchSNForm.standardWarrantyList}">
							<h3> <mtag:message key="WEB.STANDARD_WARRANTY_INFO"/></h3>
							<table class="table table-bordered">
									<tr class="active">
										<td align="center"><mtag:message key="WEB.Serial_Number" /></td>
										<td align="center"><mtag:message key="WEB.PN" /></td> 
										<td align="center"><mtag:message key="WEB.Model" /></td>
										<td align="center"><mtag:message key="WEB.WARRANTY_EXPIRATION_DATE"/> </td>
										<c:if test="${not empty m1801SearchSNForm.standardWarrantyList[0].BATTERY_WARRANTY_EXPIRED_DATE}">
										<td align="center"><mtag:message key="WEB.BATTERY_WARRANTY_EXPIRATION_DATE"/> </td>
										</c:if>
									</tr>
									<c:forEach items="${m1801SearchSNForm.standardWarrantyList}" var="item" begin="0" varStatus="itemIndex" end="0">
										<tr >
											<td align="center">${item.SN}</td>
											<td align="center">${item.PN}</td>
											<td align="center">${item.MODEL}</td>
											<td align="center"><fmt:formatDate type="date" value="${item.WARRANTY_EXPIRED_DATE}" /></td>
											<c:if test="${not empty m1801SearchSNForm.standardWarrantyList[0].BATTERY_WARRANTY_EXPIRED_DATE}">
												<td align="center"><fmt:formatDate type="date" value="${item.BATTERY_WARRANTY_EXPIRED_DATE}" /></td>
											</c:if>
										</tr>
									</c:forEach>
							</table>
				

						</c:if>

						
						<c:if test="${not empty cookie.NACountry.value and (cookie.NACountry.value =='US' or cookie.NACountry.value =='CA') and not empty m1801SearchSNForm.standardWarrantyList }">
							<div class="form-group text-right">
								<c:if test="${cookie.NACountry.value =='CA'}">  
								<a href="${ctx}/m3340CreateRMAAction?method=layoutProduct&funcId=M3340&sn=${m1801SearchSNForm.sn}">
									<button type="button" class="btn btn-getac"   onclick="gotoAUrl(this)">Create RMA</button></a>
								</c:if>	
								<c:if test="${cookie.NACountry.value =='US'}">
									<c:if test="${m1801SearchSNForm.standardWarrantyList[0].IOW=='0' }" >
										<a href="${ctx}/m3210CreatePartsOrderAction?method=layoutOrderItems&sn=${m1801SearchSNForm.sn}">
										<button type="button"   onclick="gotoAUrl(this)" class="btn btn-getac">Order Parts</button></a> &nbsp; &nbsp;
										<a href="https://service.getac.us/">
										<button type="button" class="btn btn-getac" onclick="gotoAUrl(this)">Create RMA</button></a>
									</c:if>
									<c:if test="${m1801SearchSNForm.standardWarrantyList[0].IOW!='0' }" >
										<a href="${ctx}/m3340CreateRMAAction?method=layoutProduct&funcId=M3340&sn=${m1801SearchSNForm.sn}">
										<button type="button" class="btn btn-getac"   onclick="gotoAUrl(this)">Create RMA</button></a>
									</c:if>
								</c:if>
								
							</div>
						</c:if>						
					</div>
				</c:if>
			</div>
		</div>

	</div>
</body>
</html>
