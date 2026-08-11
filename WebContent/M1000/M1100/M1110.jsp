<%@ include file="/Header/TagHeader.jsp"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!--
	/**
	 * @author Abbie.Ai
	 * @version 1.0
	 * @Create Date 2004/10

	 * @This function is produced for add customer/company.

	 * @function copyAddress():billto info equals to shipto info
	
	 * @jave Files Index:src/MSS/M1000/M1100/ & src/MSS/Query/M1110 3 files total
	 */
 -->
<html>
<head>
<title>M1100 Add Company</title>

<%@ include file="/Header/JQueryValidationHeader.jsp"%>
<%@ include file="/Header/StyleJSHeader.jsp"%>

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
	.accountInfo input.fieldinput2{
		width: 100%;
	}

	div#popupGDPR.popup {
		width: 80%;
		margin-left: -40%;
	}
	.notice-area {
		font-size: 16px;
	}
	.notice-area .label2 {
		font-size: 16px;
	}
	.fourcells td.label2 {
		width: 20%;
	}
	.fourcells td.field2 {
		width: 30%;
	}
	.accountInfo td.field2 {
		width: 80%;
	}
</style>
<SCRIPT type="text/javascript">
	jQuery(document).ready(function(){
		// binds form submission and fields to the validation engine
		jQuery("#m1100ActionForm").validationEngine();
		//make user id readonly if it is not empty and customerId exists
		if($('#username').val()!='' && $('#customerId').val()!='' )
			$('#username').prop('readonly',true);
		// disable submit button
		// checkConsent($('#gdprAgreed').prop('checked'));
		//add trigger when validation succeed: disable all buttons
		$("#m1100ActionForm").bind("jqv.form.result", function(event , errorFound){
			if(!errorFound) { disableAllButtons();};
		});				
	});

	function checkConsent(gdprAgreed) {
		// $('input[type="submit"]').prop('disabled', !gdprAgreed);
	}

	//load address list from server
	var addressList=null;
	var aEEACountries = null;
	function loadAddressList()
	{
		//load TPM addressList
		var addressListString = 'addressList=${M1110ActionForm.jsonAddressList}';
		eval(addressListString);
		addressList = addressList.addressList;//then it is an array of address objects
		
		//load EEA country list
		var eeaCountryStr = 'eeaCountries=${M1110ActionForm.jsonEEACountryList}';
		eval(eeaCountryStr);
		aEEACountries = eeaCountries.eeaCountryList;

		var shipCountry=$('#shiptocountry').val();
		if(''!=shipCountry)
			checkTPM(shipCountry);
	}
	

	//get tpm by country
	function checkTPM(country)
	{
		var html="";
		var iPtr;
		var iTpmCount=0;
		for(iPtr=0;iPtr<addressList.length;iPtr++)
		{
			if(addressList[iPtr].COUNTRY==country)
			{
				html += "<LI><input class='validate[required] radio' type='radio' name='tpmId' value='"+addressList[iPtr].ORG_ID+"'/>"+addressList[iPtr].ADDRESS+"</LI>";
				iTpmCount++;
			}
		}
		html = "<UL>"+html+"</UL";
		$('#tpmTD').html(html);
		if(iTpmCount>=2)
			$('#tpmTR').show();
		else
			$('#tpmTR').hide();
		
	}

	//copy ship address to bill address
	function copyAddress() {
		var arrShipToID = [
		     				"shiptoFirstname", "shiptoSurname", "shiptophone","shiptoFax","shiptoMobile", "shiptoEmail",
		     				"shiptoaddr","shiptoaddr2", "shiptocity",  "txtShiptoProvince","shiptoState",
		     				"shiptocountry", "shiptozip", "shiptoCompanyName"];
		var arrBillToID = [ 
		                   "billtoFirstname", "billtoSurname","billtophone", "billtoFax","billtoMobile", "billtoEmail",
		     			   "billtoaddr", "billtoaddr2", "billtocity", "txtBilltoProvince","billtoState",
		     			   "billtocountry", "billtozip", "billtoCompanyName"  ];
		
		if (document.forms[0].select.checked == true) {
			var country = $('#shiptocountry').val();
			var billCountry = $('#billtocountry').val();
			switchStateProvince(country, 'billtoState','txtBilltoProvince');
			//copy addresses values
			for ( var iPtr = 0; iPtr < arrShipToID.length; iPtr++) {
				$('#'+arrBillToID[iPtr]).val ($('#'+arrShipToID[iPtr]).val());
			}
			//check if country is changed
			if(country!=billCountry){
				updateStateList(country, 'billtoState');
				//copy state
				$('#billtoState').val ($('#shiptoState').val());
			}

		} else {
			//clear bill addresses values
			for ( var iPtr = 0; iPtr < arrShipToID.length; iPtr++) {
				$('#'+arrBillToID[iPtr]).val ('');
			}
		}
	}
 
	function checkUsername(username) {
		var param = {
				method : "checkUsername",
				username: username
			};		
		callJQueryAjax("commonAjaxAction", param, setUserInfo, "Fail to verify username!" );
	}
	function setUserInfo(vResult) {
		if(!vResult.success)
			$('#username').focus();
		else
		{
			if ("" != vResult.data) {
				alert("Sorry this username has been used by another account, please try other username!");
				$('#username').val("");
				$('#username').focus();
			}
		}
	}
	
	//refresh statelist by country
	function updateStateList(country, stateId)
	{
		var param = {
				method : "getStateList",
				country: country
			};		
		//callJQueryAjax("m3340CreateRMAAction.do", param, callBackAddress, "Fail to Validate Address Detail!" );
		jQuery.ajax({
		    url: "m3340CreateRMAAction.do",
		    type: "post",
	        dataType: "json",
	        data: param,
	        timeout:  20000,
	        error: function(data) {
	        	alert("Fail to get state/province list!");
	        	bRet = false;
	        }, 
	        success: function(data, status) {
	        	if(data.success){
	        		//clear statelist
	        		var stateCtrl=$('#'+stateId).empty();
	        		//add items
	        		var stateList=data.stateList;
	        		for(var iPtr=0;iPtr<stateList.length;iPtr++){
	        			stateCtrl.append("<option value='" + stateList[iPtr].value+ "'>" + stateList[iPtr].label + "</option>");
	        		}
	        	}
	        },
		    async:false
		  });
	}	
 
	function initStateList()
	{
		if($('#shiptocountry').val()!='USA'&&$('#shiptocountry').val()!='CANADA'){
			switchStateProvince($('#shiptocountry').val(),'shiptoState','txtShiptoProvince');
			switchStateProvince($('#billtocountry').val(),'billtoState','txtBilltoProvince');
		}
	}
</SCRIPT>
<%
 
	String funtype = request.getParameter("funtype");
	String avai = "0";
	if (funtype != null && funtype.equals("MSS"))
	{
		avai = "1";
	} 
 
%>

<body style="font-family: Arial" onload="initStateList();loadAddressList();">
	<c:set var="host" value="${fn:toLowerCase(pageContext.request.serverName)}" />
	<!--body container-->
	<div class="content_group">
		<div class="content_center">
			<div class="content_info">

				<form:form id="m1100ActionForm" action="${ctx}/M1110action" method="POST" modelAttribute="M1110ActionForm">
					<table     class="normal fourcells">
							<tr>
							<td colspan="4"   class="subheading"><mtag:message key="WEB.Profile" />:</td>
							</tr>
							<tr >
								<td class="label2 requiredLabel" ><mtag:message key="WEB.CustomerName" />:</td>
								<td class="field2" >
									<form:input path="customer_name" cssClass="fieldinput2 validate[required,maxSize[100]]" maxlength="100" tabindex="1" id="customer_name" />
									<input type="hidden" name="customer_referno" id="customer_referno" >
									<input type="hidden" name="customer_type" id="customer_type" value="4" />    
									<input type="hidden" name="other_desc" id="other_desc" value=""> 
									<input type="hidden" name="avai" id="avai" value="<%=avai%>"></td>
								<c:if test="${fn:contains(host,'vw') or fn:contains(host,'vip')}" >
									<td></td>
									<td>
										<input type="hidden" name="currency" value="2" />
									</td>	
								</c:if>
								<c:if test="${not fn:contains(host,'vw') and not fn:contains(host,'vip')}" >
								<td class="label2" ><mtag:message key="WEB.Currency" />:</td>
								<td class="field2" >
									<form:select path="currency" tabindex="1" cssClass="fieldinput2">
										<form:options items="${M1110ActionForm.currencyList}" itemValue="value" itemLabel="label" />
									</form:select>
								 </td>
								</c:if>
								 
						</tr>
					</table>
					<br>

					<table class="normal fourcells">
						<tr class="subheading" >
							<td  colspan="2"><mtag:message key="WEB.ShiptoAddress" /></td>
							<td  colspan="2"><mtag:message key="WEB.BilltoAddress" /></td>
						</tr>

			 
						<tr >
							<td  nowrap colspan="2">&nbsp;</td>
							<td  colspan="2"><input type="checkbox" name="select" onclick="copyAddress()"> <mtag:message key="WEB.CopyAddress" /></td>
						</tr>
						<tr >
							<td class="label2 requiredLabel"  nowrap><mtag:message key="WEB.Company" /> <mtag:message key="WEB.Name" />:</td>
							<td class="field2"  nowrap><form:input path="shiptoCompanyName" cssClass="fieldinput2 validate[required,maxSize[100]]" tabindex="2" maxlength="100" id="shiptoCompanyName" /></td>
							<td class="label2 requiredLabel"  nowrap><mtag:message key="WEB.Company" /> <mtag:message key="WEB.Name" />:</td>
							<td class="field2"  nowrap><form:input path="billtoCompanyName" cssClass="fieldinput2 validate[required,maxSize[100]]" tabindex="22" maxlength="100" id="billtoCompanyName" /></td>
						</tr>
						<tr >
							<td class="label2 requiredLabel"  nowrap><mtag:message key="WEB.ContactPerson" />:</td>
							<td class="field2"  nowrap><form:input path="shiptoFirstname" cssClass="fieldinput2 validate[required,maxSize[50]]" tabindex="3" maxlength="50" id="shiptoFirstname" /></td>
							<td class="label2 requiredLabel"  nowrap><mtag:message key="WEB.ContactPerson" />:</td>
							<td class="field2"  nowrap><form:input path="billtoFirstname" cssClass="fieldinput2 validate[required,maxSize[50]]" tabindex="23" maxlength="50" id="billtoFirstname" /></td>
						</tr>
						<tr >
							<td class="label2 requiredLabel"  nowrap><mtag:message key="WEB.Phone" />:</td>
							<td class="field2"  nowrap><form:input path="shiptophone" cssClass="fieldinput2 validate[required,maxSize[50]]" tabindex="4" maxlength="50" id="shiptophone" /></td>
							<td class="label2 requiredLabel"  nowrap><mtag:message key="WEB.Phone" />:</td>
							<td class="field2"  nowrap><form:input path="billtophone" cssClass="fieldinput2 validate[required,maxSize[50]]" tabindex="24" maxlength="50" id="billtophone" /></td>
						</tr>
						<tr >
							<td class="label2 requiredLabel"  ><mtag:message key="WEB.Mobile" />:</td>
							<td class="field2"  nowrap><form:input path="shiptoMobile" cssClass="fieldinput2 validate[required,maxSize[50]]" tabindex="6" maxlength="50" id="shiptoMobile" /></td>
							<td class="label2 requiredLabel"  ><mtag:message key="WEB.Mobile" />:</td>
							<td class="field2"  nowrap><form:input path="billtoMobile" cssClass="fieldinput2 validate[required,maxSize[50]]" tabindex="26" maxlength="50" id="billtoMobile" /></td>
						</tr>
						<tr >
							<td class="label2 requiredLabel"  nowrap><mtag:message key="WEB.EMail" />:</td>
							<td class="field2"  nowrap><form:input path="shiptoEmail" cssClass="fieldinput2 validate[required,custom[email],maxSize[50]]" tabindex="7" maxlength="50" id="shiptoEmail" /></td>
							<td class="label2 requiredLabel"  nowrap><mtag:message key="WEB.EMail" />:</td>
							<td class="field2"  nowrap><form:input path="billtoEmail" cssClass="fieldinput2 validate[required,custom[email],maxSize[50]]" tabindex="27" maxlength="50" id="billtoEmail" /></td>
						</tr>
						<tr >
							<td class="label2 requiredLabel"  nowrap><mtag:message key="WEB.Country" />:</td>
							<td class="field2"  nowrap>
							<form:select path="shiptocountry" id="shiptocountry" tabindex="8" cssClass="fieldinput2  validate[required]"
								onchange="switchStateProvince($('#shiptocountry').val(),'shiptoState','txtShiptoProvince');  checkTPM(this.value); updateStateList(this.value, 'shiptoState');">
									<form:options items="${M1110ActionForm.countryList}" itemValue="value" itemLabel="label" />
							</form:select>
							</td>
							 
							<td class="label2 requiredLabel"  nowrap><mtag:message key="WEB.Country" />:</td>
							<td class="field2"  nowrap>
								<form:select path="billtocountry" id="billtocountry" tabindex="28" cssClass="fieldinput2  validate[required]"
									onchange="switchStateProvince($('#billtocountry').val(),'billtoState','txtBilltoProvince');updateStateList(this.value, 'billtoState');">
									<form:options items="${M1110ActionForm.countryList}" itemValue="value" itemLabel="label" />
								</form:select>
							</td>
						</tr>

						
						<tr >
							<td class="label2 requiredLabel"  nowrap><mtag:message key="WEB.AddressLine1" />:</td>
							<td class="field2"  nowrap><form:input path="shiptoaddr" cssClass="fieldinput2 validate[required,minSize[5],maxSize[240]]" tabindex="9" maxlength="240" id="shiptoaddr" /></td>
							<td class="label2 requiredLabel"  nowrap><mtag:message key="WEB.AddressLine1" />:</td>
							<td class="field2"  nowrap><form:input path="billtoaddr" cssClass="fieldinput2 validate[required,minSize[5],maxSize[240]]" tabindex="29" maxlength="240" id="billtoaddr" /></td>
						</tr>
						<tr >
							<td class="label2"  nowrap><mtag:message key="WEB.AddressLine2" />:</td>
							<td class="field2"  nowrap><form:input path="shiptoaddr2" cssClass="fieldinput2 validate[maxSize[150]]" tabindex="10" maxlength="150" id="shiptoaddr2" /></td>
							<td class="label2"  nowrap><mtag:message key="WEB.AddressLine2" />:</td>
							<td class="field2"  nowrap><form:input path="billtoaddr2" cssClass="fieldinput2 validate[maxSize[150]]" tabindex="30" maxlength="150" id="billtoaddr2" /></td>
						</tr>
						<tr >
							<td class="label2 requiredLabel"  nowrap><mtag:message key="WEB.City" />:</td>
							<td class="field2"  nowrap><form:input path="shiptocity" cssClass="fieldinput2 validate[required,maxSize[100]]" tabindex="11" maxlength="100" id="shiptocity" /></td>
							<td class="label2 requiredLabel"  nowrap><mtag:message key="WEB.City" />:</td>
							<td class="field2"  nowrap><form:input path="billtocity" cssClass="fieldinput2 validate[required,maxSize[100]]" tabindex="31" maxlength="100" id="billtocity" /></td>
						</tr>
						<tr >
							<td class="label2"  nowrap><mtag:message key="WEB.StateProvince" />:</td>
							<td class="field2"  nowrap><form:input path="txtShiptoProvince" id="txtShiptoProvince" tabindex="13" maxlength="20" cssClass="fieldinput2 validate[maxSize[20]]" style="display:none" />
								<form:select path="shiptoState" id="shiptoState" tabindex="13" cssClass="fieldinput2" >
									<form:options items="${M1110ActionForm.stateList}" itemValue="value" itemLabel="label" />
								</form:select>
							</td>
							<td class="label2"  nowrap><mtag:message key="WEB.StateProvince" />:</td>
							<td class="field2"  nowrap><form:input path="txtBilltoProvince" id="txtBilltoProvince" tabindex="33" maxlength="20" cssClass="fieldinput2 validate[maxSize[20]]" style="display:none" />
								<form:select path="billtoState" id="billtoState" tabindex="33" cssClass="fieldinput2" >
									<form:options items="${M1110ActionForm.stateList}" itemValue="value" itemLabel="label" />
								</form:select>
							</td>
						</tr>
						<tr >
							<td class="label2 requiredLabel"  nowrap><mtag:message key="WEB.Postcode" />:</td>
							<td class="field2"  nowrap><form:input path="shiptozip" cssClass="fieldinput2 validate[required,maxSize[20]]" tabindex="14" maxlength="20" id="shiptozip" /></td>
							<td class="label2 requiredLabel"  nowrap><mtag:message key="WEB.Postcode" />:</td>
							<td class="field2"  nowrap><form:input path="billtozip" cssClass="fieldinput2 validate[required,maxSize[20]]" tabindex="34" maxlength="20" id="billtozip" /></td>
						</tr>
						
						<tr  id="tpmTR" style="display:none">
							<td class="label2 requiredLabel"  nowrap><mtag:message key="WEB.RepairCenterAddress" />:</td>
							<td colspan="3" id="tpmTD"></td>
						</tr>
					</table>
					<br>
					<table  class="normal accountInfo">
						<tr>
							<td colspan="4" class="subheading requiredLabel"><mtag:message key="WEB.WebAccount" /> </td>
						 </tr>
						 
						<tr >
							<td class="label2" ><mtag:message key="WEB.USERID" />:</td>
							<td class="field2"   colspan="3" >
							<form:input path="username" cssClass="fieldinput2 AUTO_UPPERCASE validate[required,minSize[8],maxSize[100],custom[email]]" tabindex="41" id="username"
									maxlength="100"    onchange="checkUsername(this.value)" /></td>
						</tr>
						<tr >
							<td class="label2"  nowrap><mtag:message key="WEB.Password" />:</td>
							<td class="field2"   colspan="3" nowrap>
							<form:password path="password" id="password" cssClass="fieldinput2 validate[required,minSize[8],maxSize[20]]" maxlength="20" tabindex="42" />   </td>
						</tr>
						<tr >
							<td class="label2"  nowrap><mtag:message key="WEB.RepeatPassword" />:</td>
							<td class="field2"   colspan="3" nowrap>
							<form:password path="cfmpwd" id="cfmpwd" cssClass="fieldinput2 validate[required,equals[password]]" maxlength="20" tabindex="43" />    </td>
						</tr>
						<tr>
							<td colspan="4">
								<div class="notice-area">
									<br/>
									<div><label for="gdprAgreed"><mtag:message key="WEB.PERSONAL_DATA_MESSAGE"/></label></div>
									<br/>
									<div class="label2"><input id="gdprAgreed" name="gdprAgreed" value="Y" type="hidden"  /> </div>
								</div>
							</td>
						</tr>
					</table>
					<br>
					<div class="centerDiv">
	 
						<input type="hidden" name="method" value="createCompany" />
						<form:hidden path="soNumber" />
						<form:hidden path="registerFrom" />
						<form:hidden path="customerId" id="customerId" />
						<form:hidden path="otsTrackingNumber" id="otsTrackingNumber" />
						<input type="submit" tabindex="44"  class="buttonleg" value='<mtag:message key="WEB.Submit"/>' name="btnSubmit">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
						<input type="reset" class="buttonleg" tabindex="45"   value='<mtag:message key="WEB.Reset"/>' onclick="jQuery('#m1100ActionForm').validationEngine('hide')">
					</div>
				</form:form>

			</div>
		</div>
	</div>
<%@ include file="/Header/GDPRNotice.jsp"%>
	
</body>
</html>
