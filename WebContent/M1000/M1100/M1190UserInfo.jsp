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
<html lang="en">
<head>
<title>M1190 Modify Company</title>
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
<SCRIPT type="text/javascript">
	
	jQuery(document).ready(function(){
		// binds form submission and fields to the validation engine
		jQuery("#m1190ActionForm").validationEngine();
		
		
		//add trigger when validation succeed: disable all buttons
		$("#m1190ActionForm").bind("jqv.form.result", function(event , errorFound){
			if(!errorFound) {disableAllButtons();};
		});				
	});

	//load address list from server
	var addressList=null;
	function loadAddressList()
	{
		var addressListString = 'addressList=${M1190ActionForm.jsonAddressList}';
		eval(addressListString);
		addressList = addressList.addressList;//then it is an array of address objects
		var shipCountry=$('#shiptocountry').val();
		if(''!=shipCountry)
			checkTPM(shipCountry, '${M1190ActionForm.tpmId}');
	}
	//get tpm by country
	function checkTPM(country,selectedTpmId)
	{
		var html="";
		var iPtr;
		var iTpmCount=0;
		//var checkedStr ;
		for(iPtr=0;iPtr<addressList.length;iPtr++)
		{
			if(addressList[iPtr].COUNTRY==country)
			{
				//checkedStr = (addressList[iPtr].ORG_ID==selectedTpmId)?"checked='checked'":"";
				html += "<LI><input class='validate[required] radio' type='radio' name='tpmId'"+
				((addressList[iPtr].ORG_ID==selectedTpmId)?"checked='checked'":"")+
					" value='"+addressList[iPtr].ORG_ID+"'/>"+addressList[iPtr].ADDRESS+"</LI>";
				iTpmCount++;
			}
		}
		html = "<UL>"+html+"</UL";
		$('#tpmTD').html(html);
		if(iTpmCount>=2)//if 2 of them there create a tpm link
			$('#tpmTR').show();
		else
			$('#tpmTR').hide();
		
	}
	function checkIsUSA(sCountry, sState, txtState)
	{
		var oCountry = document.getElementById(sCountry);
		var oState = document.getElementById(sState);
		var oTxtState = document.getElementById(txtState);
	
		if(oCountry.value == "USA")
		{
			$('#'+sState).show();
			$('#'+sState).addClass('fieldinput2');
			$('#'+txtState).hide();
			$('#'+txtState).removeClass('fieldinput2');
			//$('#'+txtState).val('');
		}
		else
		{
			$('#'+sState).hide();
			$('#'+sState).removeClass('fieldinput2');
			$('#'+txtState).show();
			$('#'+txtState).addClass('fieldinput2');
			//$('#'+txtState).val('');
			
			//oState.options[0].selected = true;
		}
	}

	//copy ship address to bill address
	function copyAddress() {
		var arrShipToID = ["shiptolocation",
		     				"shiptoFirstname", "shiptoSurname", "shiptophone","shiptoFax","shiptoMobile", "shiptoEmail",
		     				"shiptoaddr","shiptoaddr2", "shiptocity","shiptoCounty", "txtShiptoProvince","shiptoState",
		     				"shiptocountry", "shiptozip","shiptoCompanyName"];
		var arrBillToID = ["billtolocation", 
		                   "billtoFirstname", "billtoSurname","billtophone", "billtoFax","billtoMobile", "billtoEmail",
		     			   "billtoaddr", "billtoaddr2", "billtocity","billtoCounty","txtBilltoProvince","billtoState",
		     			   "billtocountry", "billtozip","billtoCompanyName" ];
		
		if (document.forms[0].select.checked == true) {
			var country = $('#shiptocountry').val();
			if (country == "USA") {
				$('#billtoState').show();
				$('#txtBilltoProvince').hide();
			} else {
				$('#billtoState').hide();
				$('#txtBilltoProvince').show();
			}
			//copy addresses values
			for ( var iPtr = 0; iPtr < arrShipToID.length; iPtr++) {
				$('#'+arrBillToID[iPtr]).val ($('#'+arrShipToID[iPtr]).val());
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
		callJQueryAjax("commonAjaxAction.do", param, setUserInfo, "Fail to verify username!" );
	}
	var oldUsername="${M1190ActionForm.username}";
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
</SCRIPT>

<META HTTP-EQUIV="Pragma" CONTENT="no-cache">
<META HTTP-EQUIV="Cache-Control" CONTENT="no-cache">
<META HTTP-EQUIV="Expires" CONTENT="0">
 
 

<body style="font-family: Arial" onload="checkIsUSA('shiptocountry','shiptoState','txtShiptoProvince');checkIsUSA('billtocountry','billtoState','txtBilltoProvince');loadAddressList();">
<!-- add header  -->
 <%@ include file="/Header/cssBodyHeader.inc"%>

	<!--body container-->
 

				<form:form id="m1190ActionForm" action="${ctx}/M1190Action" method="post" modelAttribute="M1190ActionForm">
					<table     class="normal">
							<tr>
							<td colspan="4"   class="subheading"><mtag:message key="WEB.Profile" />:</td>
							</tr>
					 
							<tr align="left">
								<td class="label2" width="20%"><mtag:message key="WEB.CustomerName" />:</td>
								<td class="field2" width="30%">${M1190ActionForm.customer_name} 
									<input type="hidden" name="customer_referno" id="customer_referno" > 
									<input type="hidden" name="customer_type" id="customer_type" value="4" />    <input
									type="hidden" name="other_desc" id="other_desc" value="">  </td>
								<td class="label2" width="20%"><mtag:message key="WEB.Currency" />:</td>
								<td class="field2" width="30%">
									<form:select path="currency" tabindex="1" cssClass="fieldinput2" >
										<form:options items="${M1190ActionForm.currencyList}" itemValue="value" itemLabel="label" />
									</form:select>
							 	</td>
								 
						</tr>
					</table>
					<br>

					<table class="normal">
						<tr class="subheading" align="left">
							<td width="50%" colspan="2"><mtag:message key="WEB.ShiptoAddress" /></td>
							<td width="50%" colspan="2"><mtag:message key="WEB.BilltoAddress" /></td>
						</tr>

			 
						<tr align="left">
							<td width="50%" nowrap colspan="2">&nbsp;</td>
							<td width="50%" colspan="2"><input type="checkbox" name="select" onclick="copyAddress()"> <mtag:message key="WEB.CopyAddress" /></td>
						</tr>
						<tr align="left">
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.Location" />:<font color="red">*</font></td>
							<td class="field2" width="30%" nowrap><form:input path="shiptolocation" id="shiptolocation" tabindex="1" cssClass="fieldinput2 validate[required]" /></td>
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.Location" />:<font color="red">*</font></td>
							<td class="field2" width="30%" nowrap><form:input path="billtolocation" id="billtolocation" tabindex="21" cssClass="fieldinput2 validate[required]" /></td>
						</tr>
						<tr align="left">
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.Firstname" />:<font color="red">*</font></td>
							<td class="field2" width="30%" nowrap><form:input path="shiptoFirstname" id="shiptoFirstname" tabindex="2" cssClass="fieldinput2 validate[required]" /></td>
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.Firstname" />:<font color="red">*</font></td>
							<td class="field2" width="30%" nowrap><form:input path="billtoFirstname" id="billtoFirstname" tabindex="22" cssClass="fieldinput2 validate[required]" /></td>
						</tr>
						<tr align="left">
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.Surname" />:<font color="red">*</font></td>
							<td class="field2" width="30%" nowrap><form:input path="shiptoSurname" id="shiptoSurname" tabindex="3" cssClass="fieldinput2 validate[required]" /></td>
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.Surname" />:<font color="red">*</font></td>
							<td class="field2" width="30%" nowrap><form:input path="billtoSurname" id="billtoSurname" tabindex="23" cssClass="fieldinput2 validate[required]" /></td>
						</tr>
						<tr align="left">
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.Phone" />:<font color="red">*</font></td>
							<td class="field2" width="30%" nowrap><form:input path="shiptophone" id="shiptophone" tabindex="4" cssClass="fieldinput2 validate[required]" /></td>
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.Phone" />:<font color="red">*</font></td>
							<td class="field2" width="30%" nowrap><form:input path="billtophone" id="billtophone" tabindex="24" cssClass="fieldinput2 validate[required]" /></td>
						</tr>
						<tr align="left">
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.Fax" />:</td>
							<td class="field2" width="30%" nowrap><form:input path="shiptoFax" id="shiptoFax" tabindex="5" cssClass="fieldinput2" /></td>
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.Fax" />:</td>
							<td class="field2" width="30%" nowrap><form:input path="billtoFax" id="billtoFax" tabindex="25" cssClass="fieldinput2" /></td>
						</tr>
						<tr align="left">
							<td class="label2" width="20%" ><mtag:message key="WEB.Mobile" />:<font color="red">*</font></td>
							<td class="field2" width="30%" nowrap><form:input path="shiptoMobile" id="shiptoMobile" tabindex="6" cssClass="fieldinput2 validate[required]" /></td>
							<td class="label2" width="20%" ><mtag:message key="WEB.Mobile" />:<font color="red">*</font></td>
							<td class="field2" width="30%" nowrap><form:input path="billtoMobile" id="billtoMobile" tabindex="26" cssClass="fieldinput2 validate[required]" /></td>
						</tr>
						<tr align="left">
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.EMail" />:<font color="red">*</font></td>
							<td class="field2" width="30%" nowrap><form:input path="shiptoEmail" id="shiptoEmail" tabindex="7" cssClass="fieldinput2 validate[required,custom[email]]" /></td>
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.EMail" />:<font color="red">*</font></td>
							<td class="field2" width="30%" nowrap><form:input path="billtoEmail" id="billtoEmail" tabindex="27" cssClass="fieldinput2 validate[required,custom[email]]" /></td>
						</tr>
						<tr align=left>
							<td width="20%" nowrap class="label2"><mtag:message key="WEB.CustomerName" /><font color=red>*</font>:</td>
							<td width="30%" nowrap><form:input cssClass="fieldinput2" path="shiptoCompanyName" id="shiptoCompanyName" /></td>
							<td width="20%" nowrap class="label2"><mtag:message key="WEB.CustomerName" /><font color=red>*</font>:</td>
							<td width="30%" nowrap><form:input cssClass="fieldinput2" path="billtoCompanyName" id="billtoCompanyName" /></td>
						</tr>
						<tr align="left">
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.AddressLine1" />:<font color="red">*</font></td>
							<td class="field2" width="30%" nowrap><form:input path="shiptoaddr" id="shiptoaddr" tabindex="8" cssClass="fieldinput2 validate[required]" /></td>
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.AddressLine1" />:<font color="red">*</font></td>
							<td class="field2" width="30%" nowrap><form:input path="billtoaddr" id="billtoaddr" tabindex="28" cssClass="fieldinput2 validate[required]" /></td>
						</tr>
						<tr align="left">
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.AddressLine2" />:</td>
							<td class="field2" width="30%" nowrap><form:input path="shiptoaddr2" id="shiptoaddr2" tabindex="9" cssClass="fieldinput2" /></td>
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.AddressLine2" />:</td>
							<td class="field2" width="30%" nowrap><form:input path="billtoaddr2" id="billtoaddr2" tabindex="29" cssClass="fieldinput2" /></td>
						</tr>
						<tr align="left">
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.City" />:<font color="red">*</font></td>
							<td class="field2" width="30%" nowrap><form:input path="shiptocity" id="shiptocity" tabindex="10" cssClass="fieldinput2 validate[required]" /></td>
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.City" />:<font color="red">*</font></td>
							<td class="field2" width="30%" nowrap><form:input path="billtocity" id="billtocity" tabindex="30" cssClass="fieldinput2 validate[required]" /></td>
						</tr>
						<tr align="left">
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.County" />:</td>
							<td class="field2" width="30%" nowrap><form:input path="shiptoCounty" id="shiptoCounty" tabindex="11" cssClass="fieldinput2" /></td>
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.County" />:</td>
							<td class="field2" width="30%" nowrap><form:input path="billtoCounty" id="billtoCounty" tabindex="31" cssClass="fieldinput2" /></td>
						</tr>
						<tr align="left">
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.StateProvince" />:</td>
							<td class="field2" width="30%" nowrap><form:input path="txtShiptoProvince" id="txtShiptoProvince" tabindex="12" cssClass="fieldinput2" style="display:none" />
								<form:select path="shiptoState" id="shiptoState"  tabindex="12" cssClass="fieldinput2">
									<form:options items="${M1190ActionForm.usaStateList}" itemValue="value" itemLabel="label" />
								</form:select>
							</td>
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.StateProvince" />:</td>
							<td class="field2" width="30%" nowrap><form:input path="txtBilltoProvince" id="txtBilltoProvince" tabindex="32" cssClass="fieldinput2" style="display:none" />
							<form:select path="billtoState" id="billtoState"  tabindex="32" cssClass="fieldinput2">
								<form:options items="${M1190ActionForm.usaStateList}" itemValue="value" itemLabel="label" />
							</form:select>
						</tr>
						<tr align="left">
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.Country" />:<font color="red">*</font></td>
							<td class="field2" width="30%" nowrap>
							<form:select path="shiptocountry" id="shiptocountry"  tabindex="13" cssClass="fieldinput2  validate[required]"
								onchange="checkIsUSA('shiptocountry','shiptoState','txtShiptoProvince'); checkTPM(this.value, null);">
								<form:options items="${M1190ActionForm.countryList}" itemValue="value" itemLabel="label" />
							</form:select>
							</td>
							 
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.Country" />:<font color="red">*</font></td>
							<td class="field2" width="30%" nowrap>
								<form:select path="billtocountry" id="billtocountry"   tabindex="33" cssClass="fieldinput2  validate[required]"
									onchange="checkIsUSA('billtocountry','billtoState','txtBilltoProvince')">
									<form:options items="${M1190ActionForm.countryList}" itemValue="value" itemLabel="label" />
								</form:select>
							</td>
						</tr>

						<tr align="left">
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.Postcode" />:<font color="red">*</font></td>
							<td class="field2" width="30%" nowrap><form:input path="shiptozip" id="shiptozip" tabindex="14" cssClass="fieldinput2 validate[required]" /></td>
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.Postcode" />:<font color="red">*</font></td>
							<td class="field2" width="30%" nowrap><form:input path="billtozip" id="billtozip" tabindex="34" cssClass="fieldinput2 validate[required]" /></td>
						</tr>
						
						<tr align="left" id="tpmTR" style="display:none">
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.RepairCenterAddress" />:<font color="red">*</font></td>
							<td colspan="3" id="tpmTD"></td>
						</tr>
					</table>
					<br>
					<table  class="normal">
						<tr>
							<td colspan="4" class="subheading"><mtag:message key="WEB.WebAccount" /><font color="red">*</font></td>
						 </tr>
						 
						<tr align="left">
							<td class="label2" width="20%"><mtag:message key="WEB.USERID" />:</td>
							<td class="field2" width="30%" nowrap><form:input cssClass="fieldinput2 validate[required,minSize[8],maxSize[100],custom[email]]"
							path="username" id="username" size="20" maxlength="100"  tabindex="41"    onchange="checkUsername(this.value)" /></td>
							<td class="label2" width="20%" nowrap>&nbsp;</td>
							<td class="field2" width="30%">&nbsp;</td>
						</tr>
						<tr align="left">
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.Password" />:</td>
							<td class="field2" width="30%" nowrap>
								<form:password tabindex="42" path="password"  id="password" cssClass="fieldinput2 validate[required,minSize[8]]" size="20" maxlength="20" /></td>
							<td class="label2" width="20%" nowrap>&nbsp;</td>
							<td class="field2" width="30%">&nbsp;</td>
						</tr>
						<tr align="left">
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.RepeatPassword" />:</td>
							<td class="field2" width="30%" nowrap>
							<form:password tabindex="43" id="cfmpwd"  path="cfmpwd" cssClass="fieldinput2 validate[required,equals[password]]" size="20" maxlength="20" />
							</td>
							<td class="label2" width="20%" nowrap>&nbsp;</td>
							<td class="field2" width="30%">&nbsp;</td>
						</tr>
			 
					</table>
					<br>
					<div align="center">
						<input type="submit" tabindex="44" class="buttonleg" value="Update" name="btnSubmit">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
						<input type="hidden" name="sub" value="doUpdate" >
						<form:hidden path="org_id" id="org_id"/>
						<form:hidden path="emp_sys_id" id="emp_sys_id"/>
					</div>
				</form:form>

	 
<!-- add footer -->
 <%@ include file="/Header/cssBodyFooter.inc"%>        
	
</body>
</html>
