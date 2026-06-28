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
 

				<html:form styleId="m1190ActionForm" action="/M1190Action" method="POST" >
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
									<html:select property="currency" tabindex="1" styleClass="fieldinput2" >
										<html:optionsCollection property="currencyList" />
									</html:select> 											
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
							<td class="field2" width="30%" nowrap><html:text property="shiptolocation" styleId="shiptolocation" tabindex="1" styleClass="fieldinput2 validate[required]" /></td>
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.Location" />:<font color="red">*</font></td>
							<td class="field2" width="30%" nowrap><html:text property="billtolocation" styleId="billtolocation" tabindex="21" styleClass="fieldinput2 validate[required]" /></td>
						</tr>
						<tr align="left">
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.Firstname" />:<font color="red">*</font></td>
							<td class="field2" width="30%" nowrap><html:text property="shiptoFirstname" styleId="shiptoFirstname" tabindex="2" styleClass="fieldinput2 validate[required]" /></td>
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.Firstname" />:<font color="red">*</font></td>
							<td class="field2" width="30%" nowrap><html:text property="billtoFirstname" styleId="billtoFirstname" tabindex="22" styleClass="fieldinput2 validate[required]" /></td>
						</tr>
						<tr align="left">
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.Surname" />:<font color="red">*</font></td>
							<td class="field2" width="30%" nowrap><html:text property="shiptoSurname" styleId="shiptoSurname" tabindex="3" styleClass="fieldinput2 validate[required]" /></td>
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.Surname" />:<font color="red">*</font></td>
							<td class="field2" width="30%" nowrap><html:text property="billtoSurname" styleId="billtoSurname" tabindex="23" styleClass="fieldinput2 validate[required]" /></td>
						</tr>
						<tr align="left">
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.Phone" />:<font color="red">*</font></td>
							<td class="field2" width="30%" nowrap><html:text property="shiptophone" styleId="shiptophone" tabindex="4" styleClass="fieldinput2 validate[required]" /></td>
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.Phone" />:<font color="red">*</font></td>
							<td class="field2" width="30%" nowrap><html:text property="billtophone" styleId="billtophone" tabindex="24" styleClass="fieldinput2 validate[required]" /></td>
						</tr>
						<tr align="left">
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.Fax" />:</td>
							<td class="field2" width="30%" nowrap><html:text property="shiptoFax" styleId="shiptoFax" tabindex="5" styleClass="fieldinput2" /></td>
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.Fax" />:</td>
							<td class="field2" width="30%" nowrap><html:text property="billtoFax" styleId="billtoFax" tabindex="25" styleClass="fieldinput2" /></td>
						</tr>
						<tr align="left">
							<td class="label2" width="20%" ><mtag:message key="WEB.Mobile" />:<font color="red">*</font></td>
							<td class="field2" width="30%" nowrap><html:text property="shiptoMobile" styleId="shiptoMobile" tabindex="6" styleClass="fieldinput2 validate[required]" /></td>
							<td class="label2" width="20%" ><mtag:message key="WEB.Mobile" />:<font color="red">*</font></td>
							<td class="field2" width="30%" nowrap><html:text property="billtoMobile" styleId="billtoMobile" tabindex="26" styleClass="fieldinput2 validate[required]" /></td>
						</tr>
						<tr align="left">
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.EMail" />:<font color="red">*</font></td>
							<td class="field2" width="30%" nowrap><html:text property="shiptoEmail" styleId="shiptoEmail" tabindex="7" styleClass="fieldinput2 validate[required,custom[email]]" /></td>
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.EMail" />:<font color="red">*</font></td>
							<td class="field2" width="30%" nowrap><html:text property="billtoEmail" styleId="billtoEmail" tabindex="27" styleClass="fieldinput2 validate[required,custom[email]]" /></td>
						</tr>
						<tr align=left>
							<td width="20%" nowrap class="label2"><mtag:message key="WEB.CustomerName" /><font color=red>*</font>:</td>
							<td width="30%" nowrap><html:text styleClass="fieldinput2" property="shiptoCompanyName" styleId="shiptoCompanyName" /></td>
							<td width="20%" nowrap class="label2"><mtag:message key="WEB.CustomerName" /><font color=red>*</font>:</td>
							<td width="30%" nowrap><html:text styleClass="fieldinput2" property="billtoCompanyName" styleId="billtoCompanyName" /></td>
						</tr>
						<tr align="left">
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.AddressLine1" />:<font color="red">*</font></td>
							<td class="field2" width="30%" nowrap><html:text property="shiptoaddr" styleId="shiptoaddr" tabindex="8" styleClass="fieldinput2 validate[required]" /></td>
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.AddressLine1" />:<font color="red">*</font></td>
							<td class="field2" width="30%" nowrap><html:text property="billtoaddr" styleId="billtoaddr" tabindex="28" styleClass="fieldinput2 validate[required]" /></td>
						</tr>
						<tr align="left">
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.AddressLine2" />:</td>
							<td class="field2" width="30%" nowrap><html:text property="shiptoaddr2" styleId="shiptoaddr2" tabindex="9" styleClass="fieldinput2" /></td>
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.AddressLine2" />:</td>
							<td class="field2" width="30%" nowrap><html:text property="billtoaddr2" styleId="billtoaddr2" tabindex="29" styleClass="fieldinput2" /></td>
						</tr>
						<tr align="left">
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.City" />:<font color="red">*</font></td>
							<td class="field2" width="30%" nowrap><html:text property="shiptocity" styleId="shiptocity" tabindex="10" styleClass="fieldinput2 validate[required]" /></td>
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.City" />:<font color="red">*</font></td>
							<td class="field2" width="30%" nowrap><html:text property="billtocity" styleId="billtocity" tabindex="30" styleClass="fieldinput2 validate[required]" /></td>
						</tr>
						<tr align="left">
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.County" />:</td>
							<td class="field2" width="30%" nowrap><html:text property="shiptoCounty" styleId="shiptoCounty" tabindex="11" styleClass="fieldinput2" /></td>
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.County" />:</td>
							<td class="field2" width="30%" nowrap><html:text property="billtoCounty" styleId="billtoCounty" tabindex="31" styleClass="fieldinput2" /></td>
						</tr>
						<tr align="left">
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.StateProvince" />:</td>
							<td class="field2" width="30%" nowrap><html:text property="txtShiptoProvince" styleId="txtShiptoProvince" tabindex="12" styleClass="fieldinput2" style="display:none" />
								<html:select property="shiptoState" styleId="shiptoState"  tabindex="12" styleClass="fieldinput2">
										<html:optionsCollection property="usaStateList" />
								</html:select>
							</td>
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.StateProvince" />:</td>
							<td class="field2" width="30%" nowrap><html:text property="txtBilltoProvince" styleId="txtBilltoProvince" tabindex="32" styleClass="fieldinput2" style="display:none" />
							<html:select property="billtoState" styleId="billtoState"  tabindex="32" styleClass="fieldinput2">
								<html:optionsCollection property="usaStateList" />
							</html:select>
						</tr>
						<tr align="left">
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.Country" />:<font color="red">*</font></td>
							<td class="field2" width="30%" nowrap>
							<html:select property="shiptocountry" styleId="shiptocountry"  tabindex="13" styleClass="fieldinput2  validate[required]" 
								onchange="checkIsUSA('shiptocountry','shiptoState','txtShiptoProvince'); checkTPM(this.value, null);">
									<html:optionsCollection property="countryList" />
							</html:select> 
							</td>
							 
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.Country" />:<font color="red">*</font></td>
							<td class="field2" width="30%" nowrap>
								<html:select property="billtocountry" styleId="billtocountry"   tabindex="33" styleClass="fieldinput2  validate[required]"
									onchange="checkIsUSA('billtocountry','billtoState','txtBilltoProvince')">
									<html:optionsCollection property="countryList" />
								</html:select>
							</td>
						</tr>

						<tr align="left">
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.Postcode" />:<font color="red">*</font></td>
							<td class="field2" width="30%" nowrap><html:text property="shiptozip" styleId="shiptozip" tabindex="14" styleClass="fieldinput2 validate[required]" /></td>
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.Postcode" />:<font color="red">*</font></td>
							<td class="field2" width="30%" nowrap><html:text property="billtozip" styleId="billtozip" tabindex="34" styleClass="fieldinput2 validate[required]" /></td>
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
							<td class="field2" width="30%" nowrap><html:text styleClass="fieldinput2 validate[required,minSize[8],maxSize[100],custom[email]]"  
							property="username" styleId="username" size="20" maxlength="100"  tabindex="41"    onchange="checkUsername(this.value)" /></td>
							<td class="label2" width="20%" nowrap>&nbsp;</td>
							<td class="field2" width="30%">&nbsp;</td>
						</tr>
						<tr align="left">
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.Password" />:</td>
							<td class="field2" width="30%" nowrap>
								<html:password tabindex="42" property="password"  styleId="password" styleClass="fieldinput2 validate[required,minSize[8]]" size="20" maxlength="20" /></td>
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
					<div align="center">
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
