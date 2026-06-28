<%@ include file="/Header/TagHeader.jsp"%>
<!-- 
	/**
	 * @author Lianfei Chen
	 * @version 1.0
	 * @Create Date 2015/10

	 * @This function is produced for modifying customer/company.


	 * @function copyAddress():billto info equals to shipto info

	
	 */
 -->
<html:html>
<head>
<title>M1200 Modify Company</title>
<%@ include file="/Header/StyleJSHeader.jsp"%>
<%@ include file="/Header/JQueryValidationHeader.jsp"%>
 
<style>
input, select
{
    box-sizing: border-box;
    -moz-box-sizing: border-box;
    -webkit-box-sizing: border-box;
}
table
{
	width:800px;
	margin-left:auto;
	margin-right:auto;
	
}
</style>
<script type="text/javascript">
jQuery(document).ready(function(){
	// binds form submission and fields to the validation engine
	jQuery("#m1200ActionForm").validationEngine();
	
	
	//add trigger when validation succeed: disable all buttons
	$("#m1200ActionForm").bind("jqv.form.result", function(event , errorFound){
		if(!errorFound) {disableAllButtons();};
	});				
});
function checkUsername(username) {
	var param = {
			method : "checkUsername",
			username: username
		};		
	callJQueryAjax("commonAjaxAction.do", param, setUserInfo, "Fail to verify username!" );
}
var oldUsername="${m1200ActionForm.username}";
function setUserInfo(vResult) {
	if(!vResult.success)
		$('#username').focus();
	else
	{
		if ("" != vResult.data) {
			var loginId = vResult.data;
			if(oldUsername==$('#username').val())
				return;//id not changed
			alert("Sorry this username has been used by another account, please try other username!");
			$('#username').val("");
			$('#username').focus();
		}
	}
}


</script>
<META HTTP-EQUIV="Pragma" CONTENT="no-cache">
<META HTTP-EQUIV="Cache-Control" CONTENT="no-cache">
<META HTTP-EQUIV="Expires" CONTENT="0">
 
 
<body style="font-family: Arial">
<!-- add header  -->
 <%@ include file="/Header/cssBodyHeader.inc"%>

	<!--body container-->

				<html:form styleId="m1200ActionForm" action="/m1200Action" method="POST" >
					<table     class="normal">
							<tr>
							<td colspan="2"   class="subheading"><mtag:message key="WEB.Profile" />:</td>
							</tr>
					 
							<tr align="left">
								<td class="label2" width="20%"><mtag:message key="WEB.CustomerName" />:</td>
								<td class="field2" width="80%">${m1200ActionForm.customer_name} 
									<input type="hidden" name="customer_referno" id="customer_referno" > 
									<input type="hidden" name="customer_type" id="customer_type" value="4" />    <input
									type="hidden" name="other_desc" id="other_desc" value="">  </td>
						</tr>
					</table>
					<table  class="normal">
						<tr>
							<td colspan="4" class="subheading"><mtag:message key="WEB.WebAccount" /><font color="red">*</font></td>
						 </tr>
						 
						<tr align="left">
							<td class="label2" width="20%"><mtag:message key="WEB.USERID" />:</td>
							<td class="field2" width="30%" nowrap><html:text styleClass="fieldinput2 validate[required,minSize[4],maxSize[30]]"  
							property="username" styleId="username" size="20" maxlength="20"  tabindex="41"    onchange="checkUsername(this.value)" /></td>
							<td class="label2" width="20%" nowrap>&nbsp;</td>
							<td class="field2" width="30%">&nbsp;</td>
						</tr>
						<tr align="left">
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.Password" />:</td>
							<td class="field2" width="30%" nowrap>
								<html:password tabindex="42" property="password"  styleId="password" styleClass="fieldinput2 validate[required,minSize[4]]" size="20" maxlength="20" /></td>
							<td class="label2" width="20%" nowrap>&nbsp;</td>
							<td class="field2" width="30%">&nbsp;</td>
						</tr>
						<tr align="left">
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.RepeatPassword" />:</td>
							<td class="field2" width="30%" nowrap>
							<html:password tabindex="43" styleId="cfmpwd"  property="cfmpwd" styleClass="fieldinput2 validate[required,equals[password]]" size="20" maxlength="20" />
							</td>
							<td class="label2" width="20%" nowrap>&nbsp;</td>
							<td class="field2" width="30%">&nbsp;</td>
						</tr>
			 
					</table>
					<br>
					<div align="left">
						<input type="submit" tabindex="44"  class="buttonleg" value="<mtag:message key="WEB.Update"/>" name="btnSubmit">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; 
						<input type="hidden" name="sub" value="doUpdate" >
						<html:hidden property="org_id" styleId="org_id"/>
						<html:hidden property="emp_sys_id" styleId="emp_sys_id"/>				
					</div>
				</html:form>

	 
<!-- add footer -->
 <%@ include file="/Header/cssBodyFooter.inc"%>        
	
</body>
</html:html>
