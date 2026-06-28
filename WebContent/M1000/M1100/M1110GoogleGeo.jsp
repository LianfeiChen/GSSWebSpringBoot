<%@ include file="/Header/TagHeader.jsp"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!-- 
	/**
	 * @author Abbie.Ai
	 * @version 1.0
	 * @Create Date 2004/10

	 * @This function is produced for add customer/company.

	   getSelectBoxBean:select type;
	   selectCountry:select country

	 * @function copyAddress():billto info equals to shipto info

	
	 * @jave Files Index:src/MSS/M1000/M1100/ & src/MSS/Query/M1110 3 files total
	 */
 -->
<%@ page import="MSS.Query.M1100.selectCountry"%> 
<html:html>
<head>
<title>M1100 Add Company</title>

<%@ include file="/Header/JQueryValidationHeader.jsp"%>
<%@ include file="/Header/StyleJSHeader.jsp"%>
<%@ include file="/Header/GoogleGeoHeader.jsp"%>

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
.accountInfo input{
	width: 100%;
}
</style>
<SCRIPT type="text/javascript">
	jQuery(document).ready(function(){
		// binds form submission and fields to the validation engine
		//jQuery("#m1100ActionForm").validationEngine();
		//make user id readonly if it is not empty and customerId exists
		if($('#username').val()!='' && $('#customerId').val()!='' )
			$('#username').prop('readonly',true);
		//add trigger when validation succeed: disable all buttons
		$("#m1100ActionForm").bind("jqv.form.result", function(event , errorFound){
			if(!errorFound) { disableAllButtons();};
		});
		
        $("#shiptoaddr").geocomplete().bind("geocode:result", function(event, result){
			//$.log("Result: " + result.formatted_address);
	        var addrObj = new GeoAddressWidget().convertAddress(result);
	        //start to set address
	        var addrLine = addrObj.addressLine1;
	        if(addrObj.streetNumber)
	        	addrLine = addrObj.streetNumber +" "+ addrObj.addressLine1;
	        if(addrLine)
	        	$('#shiptoaddr').val(addrLine);
	        $('#shiptoaddr2').val("");
	        $('#shiptocity').val(addrObj.city);
	        $('#shiptoState').val(addrObj.stateCode);
	        $('#txtShiptoProvince').val(addrObj.state);
	        $('#shiptozip').val(addrObj.postalCode);
	        if(addrObj.countryCode)
	        	$('#shiptocountry').val(addrObj.countryCode);
        });
        $('#shiptoaddr').focus(function(){$(this).css("width",400);});
        $('#shiptoaddr').focusout(function(){$(this).css("width",200);});
	});

	//load address list from server
	var addressList=null;
	function loadAddressList()
	{
		return;
		var addressListString = 'addressList=${M1110ActionForm.jsonAddressList}';
		eval(addressListString);
		addressList = addressList.addressList;//then it is an array of address objects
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
		     				"shiptoaddr","shiptoaddr2", "shiptocity","shiptoCounty", "txtShiptoProvince","shiptoState",
		     				"shiptocountry", "shiptozip", "shiptoCompanyName"];
		var arrBillToID = [ 
		                   "billtoFirstname", "billtoSurname","billtophone", "billtoFax","billtoMobile", "billtoEmail",
		     			   "billtoaddr", "billtoaddr2", "billtocity","billtoCounty","txtBilltoProvince","billtoState",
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
		callJQueryAjax("commonAjaxAction.do", param, setUserInfo, "Fail to verify username!" );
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

<META HTTP-EQUIV="Pragma" CONTENT="no-cache">
<META HTTP-EQUIV="Cache-Control" CONTENT="no-cache">
<META HTTP-EQUIV="Expires" CONTENT="0">
 
<%
 
	String funtype = request.getParameter("funtype");
	String avai = "0";
	if (funtype != null && funtype.equals("MSS"))
	{
		avai = "1";
	} 
 
%>

<body style="font-family: Arial" onload="initStateList();loadAddressList();">
	<!--body container-->
	<div class="content_group">
		<div class="content_center">
			<div class="content_info">

				<html:form styleId="m1100ActionForm" action="/M1110action" method="POST" >
					<table     class="normal">
							<tr>
							<td colspan="4"   class="subheading"><mtag:message key="WEB.Profile" />:</td>
							</tr>
							<tr align="left">
								<td class="label2" width="20%"><mtag:message key="WEB.CustomerName" /><font color="red">*</font>:</td>
								<td class="field2" width="30%">
									<html:text property="customer_name" styleClass="fieldinput2 validate[required]" tabindex="1"  styleId="customer_name" /> 
									<input type="hidden" name="customer_referno" id="customer_referno" > 
									<input type="hidden" name="customer_type" id="customer_type" value="4" />    
									<input type="hidden" name="other_desc" id="other_desc" value=""> 
									<input type="hidden" name="avai" id="avai" value="<%=avai%>"></td>
								<td class="label2" width="20%"><mtag:message key="WEB.Currency" />:</td>
								<td class="field2" width="30%">
									<html:select property="currency" tabindex="1" styleClass="fieldinput2" >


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
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.Company" /> <mtag:message key="WEB.Name" />:<font color="red">*</font></td>
							<td class="field2" width="30%" nowrap><html:text property="shiptoCompanyName" styleClass="fieldinput2 validate[required]" tabindex="2"  styleId="shiptoCompanyName" /></td>
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.Company" /> <mtag:message key="WEB.Name" />:<font color="red">*</font></td>
							<td class="field2" width="30%" nowrap><html:text property="billtoCompanyName" styleClass="fieldinput2 validate[required]" tabindex="22"  styleId="billtoCompanyName" /></td>
						</tr>
						<tr align="left">
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.ContactPerson" />:<font color="red">*</font></td>
							<td class="field2" width="30%" nowrap><html:text property="shiptoFirstname" styleClass="fieldinput2 validate[required]" tabindex="3"  styleId="shiptoFirstname" /></td>
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.ContactPerson" />:<font color="red">*</font></td>
							<td class="field2" width="30%" nowrap><html:text property="billtoFirstname" styleClass="fieldinput2 validate[required]" tabindex="23"  styleId="billtoFirstname" /></td>
						</tr>
						<tr align="left">
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.Phone" />:<font color="red">*</font></td>
							<td class="field2" width="30%" nowrap><html:text property="shiptophone" styleClass="fieldinput2 validate[required]" tabindex="4"  styleId="shiptophone" /></td>
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.Phone" />:<font color="red">*</font></td>
							<td class="field2" width="30%" nowrap><html:text property="billtophone" styleClass="fieldinput2 validate[required]" tabindex="24"  styleId="billtophone" /></td>
						</tr>
						<tr align="left">
							<td class="label2" width="20%" ><mtag:message key="WEB.Mobile" />:<font color="red">*</font></td>
							<td class="field2" width="30%" nowrap><html:text property="shiptoMobile" styleClass="fieldinput2 validate[required]" tabindex="6"  styleId="shiptoMobile" /></td>
							<td class="label2" width="20%" ><mtag:message key="WEB.Mobile" />:<font color="red">*</font></td>
							<td class="field2" width="30%" nowrap><html:text property="billtoMobile" styleClass="fieldinput2 validate[required]" tabindex="26"  styleId="billtoMobile" /></td>
						</tr>
						<tr align="left">
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.EMail" />:<font color="red">*</font></td>
							<td class="field2" width="30%" nowrap><html:text property="shiptoEmail" styleClass="fieldinput2 validate[required,custom[email]]" tabindex="7"  styleId="shiptoEmail" /></td>
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.EMail" />:<font color="red">*</font></td>
							<td class="field2" width="30%" nowrap><html:text property="billtoEmail" styleClass="fieldinput2 validate[required,custom[email]]" tabindex="27"  styleId="billtoEmail" /></td>
						</tr>
						<tr align="left">
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.Country" />:<font color="red">*</font></td>
							<td class="field2" width="30%" nowrap>
							<html:select property="shiptocountry" styleId="shiptocountry"  tabindex="8" styleClass="fieldinput2  validate[required]" 
								onchange="switchStateProvince($('#shiptocountry').val(),'shiptoState','txtShiptoProvince'); checkTPM(this.value); updateStateList(this.value, 'shiptoState');">
																			<option value='AF'>AFGHANISTAN</option>
<option value='AX'>ALAND ISLANDS</option>
<option value='AL'>ALBANIA</option>
<option value='DZ'>ALGERIA</option>
<option value='AS'>AMERICAN SAMOA</option>
<option value='AD'>ANDORRA</option>
<option value='AO'>ANGOLA</option>
<option value='AI'>ANGUILLA</option>
<option value='AG'>ANTIGUA AND BARBUDA</option>
<option value='AR'>ARGENTINA</option>
<option value='AM'>ARMENIA</option>
<option value='AW'>ARUBA</option>
<option value='AU'>AUSTRALIA</option>
<option value='AT'>AUSTRIA</option>
<option value='AZ'>AZERBAIJAN</option>
<option value='BS'>BAHAMAS</option>
<option value='BH'>BAHRAIN</option>
<option value='BD'>BANGLADESH</option>
<option value='BB'>BARBADOS</option>
<option value='BY'>BELARUS</option>
<option value='BE'>BELGIUM</option>
<option value='BZ'>BELIZE</option>
<option value='BJ'>BENIN</option>
<option value='BM'>BERMUDA</option>
<option value='BT'>BHUTAN</option>
<option value='BO'>BOLIVIA</option>
<option value='BQ'>BONAIRE, SINT EUSTATIUS AND SABA</option>
<option value='BA'>BOSNIA AND HERZEGOVINA</option>
<option value='BW'>BOTSWANA</option>
<option value='BV'>BOUVET ISLAND</option>
<option value='BR'>BRAZIL</option>
<option value='IO'>BRITISH INDIAN OCEAN TERRITORY</option>
<option value='BN'>BRUNEI DARUSSALAM</option>
<option value='BG'>BULGARIA</option>
<option value='BF'>BURKINA FASO</option>
<option value='MM'>BURMA</option>
<option value='BI'>BURUNDI</option>
<option value='KH'>CAMBODIA</option>
<option value='CM'>CAMEROON</option>
<option value='CA'>CANADA</option>
<option value='CV'>CAPE VERDE</option>
<option value='KY'>CAYMAN ISLANDS</option>
<option value='CF'>CENTRAL AFRICA</option>
<option value='TD'>CHAD</option>
<option value='CL'>CHILE</option>
<option value='CN'>CHINA</option>
<option value='CX'>CHRISTMAS ISLAND</option>
<option value='CC'>COCOS ISLANDS</option>
<option value='CO'>COLOMBIA</option>
<option value='KM'>COMOROS</option>
<option value='CG'>CONGO</option>
<option value='CD'>CONGO, THE DEMOCRATIC REPUBLIC OF THE</option>
<option value='CK'>COOK ISLANDS</option>
<option value='CR'>COSTA RICA</option>
<option value='HR'>CROATIA</option>
<option value='CU'>CUBA</option>
<option value='CW'>CURAǁO</option>
<option value='CY'>CYPRUS</option>
<option value='CZ'>CZECH REPUBLIC</option>
<option value='DK'>DENMARK</option>
<option value='DJ'>DJIBOUTI</option>
<option value='DM'>DOMINICA</option>
<option value='DO'>DOMINICAN</option>
<option value='EC'>ECUADOR</option>
<option value='EG'>EGYPT</option>
<option value='SV'>EL SALVADOR</option>
<option value='GQ'>EQUATORIAL GUINEA</option>
<option value='ER'>ERITREA</option>
<option value='EE'>ESTONIA</option>
<option value='ET'>ETHIOPIA</option>
<option value='FK'>FALKLAND ISLANDS</option>
<option value='FO'>FAROE ISLANDS</option>
<option value='FJ'>FIJI</option>
<option value='FI'>FINLAND</option>
<option value='FR'>FRANCE</option>
<option value='GF'>FRENCH GUIANA</option>
<option value='PF'>FRENCH POLYNESIA</option>
<option value='TF'>FRENCH SOUTHERN TERRITORIES</option>
<option value='GA'>GABON</option>
<option value='GM'>GAMBIA</option>
<option value='GE'>GEORGIA</option>
<option value='DE'>GERMANY</option>
<option value='GH'>GHANA</option>
<option value='GI'>GIBRALTAR</option>
<option value='GR'>GREECE</option>
<option value='GL'>GREENLAND</option>
<option value='GD'>GRENADA</option>
<option value='GP'>GUADELOUPE ISLAND</option>
<option value='GU'>GUAM</option>
<option value='GT'>GUATEMALA</option>
<option value='GG'>GUERNSEY</option>
<option value='GN'>GUINEA</option>
<option value='GW'>GUINEA-BISSAU</option>
<option value='GY'>GUYANA</option>
<option value='HT'>HAITI</option>
<option value='HM'>HEARD ISLAND AND MCDONALD ISLANDS</option>
<option value='HN'>HONDURAS</option>
<option value='HK'>HONG KONG</option>
<option value='HU'>HUNGARY</option>
<option value='IS'>ICELAND</option>
<option value='IN'>INDIA</option>
<option value='ID'>INDONESIA</option>
<option value='IR'>IRAN</option>
<option value='IQ'>IRAQ</option>
<option value='IE'>IRELAND</option>
<option value='IM'>ISLE OF MAN</option>
<option value='IL'>ISRAEL</option>
<option value='IT'>ITALY</option>
<option value='CI'>IVORY COAST</option>
<option value='JM'>JAMAICA</option>
<option value='JP'>JAPAN</option>
<option value='JE'>JERSEY</option>
<option value='JO'>JORDAN</option>
<option value='KZ'>KAZAKHSTAN</option>
<option value='KE'>KENYA</option>
<option value='KI'>KIRIBATI</option>
<option value='KS'>KOSOVO</option>
<option value='KW'>KUWAIT</option>
<option value='KG'>KYRGYZSTAN</option>
<option value='LA'>LAOS</option>
<option value='LV'>LATVIA</option>
<option value='LB'>LEBANON</option>
<option value='LS'>LESOTHO</option>
<option value='LR'>LIBERIA</option>
<option value='LY'>LIBYA</option>
<option value='LI'>LIECHTENSTEIN</option>
<option value='LT'>LITHUANIA</option>
<option value='LU'>LUXEMBOURG</option>
<option value='MO'>MACAO</option>
<option value='MK'>MACEDONIA</option>
<option value='MG'>MADAGASCAR</option>
<option value='MW'>MALAWI</option>
<option value='MY'>MALAYSIA</option>
<option value='MV'>MALDIVES</option>
<option value='ML'>MALI</option>
<option value='MT'>MALTA</option>
<option value='MP'>MARIANA ISLANDS</option>
<option value='MH'>MARSHALL ISLANDS</option>
<option value='MQ'>MARTINIQUE</option>
<option value='MR'>MAURITANIA</option>
<option value='MU'>MAURITIUS</option>
<option value='YT'>MAYOTTE ISLAND</option>
<option value='MX'>MEXICO</option>
<option value='FM'>MICRONESIA</option>
<option value='MD'>MOLDOVA</option>
<option value='MC'>MONACO</option>
<option value='MN'>MONGOLIA</option>
<option value='ME'>MONTENEGRO</option>
<option value='MS'>MONTSERRAT ISLAND</option>
<option value='MA'>MOROCCO</option>
<option value='MZ'>MOZAMBIQUE</option>
<option value='NA'>NAMIBIA</option>
<option value='NR'>NAURU</option>
<option value='NP'>NEPAL</option>
<option value='NL'>NETHERLANDS</option>
<option value='NC'>NEW CALEDONIA</option>
<option value='NZ'>NEW ZEALAND</option>
<option value='NI'>NICARAGUA</option>
<option value='NE'>NIGER</option>
<option value='NG'>NIGERIA</option>
<option value='NU'>NIUE ISLAND</option>
<option value='NF'>NORFOLK ISLAND</option>
<option value='KP'>NORTH KOREA</option>
<option value='NO'>NORWAY</option>
<option value='OM'>OMAN</option>
<option value='PK'>PAKISTAN</option>
<option value='PW'>PALAU</option>
<option value='PS'>PALESTINIAN TERRITORY</option>
<option value='PA'>PANAMA</option>
<option value='PG'>PAPUA NEW GUINEA</option>
<option value='PY'>PARAGUAY</option>
<option value='PE'>PERU</option>
<option value='PH'>PHILIPPINES</option>
<option value='PN'>PITCAIRN</option>
<option value='PL'>POLAND</option>
<option value='PT'>PORTUGAL</option>
<option value='PR'>PUERTO RICO</option>
<option value='QA'>QATAR</option>
<option value='RE'>REUNION ISLAND</option>
<option value='RO'>ROMANIA</option>
<option value='RU'>RUSSIA</option>
<option value='RW'>RWANDA</option>
<option value='BL'>SAINT BARTHɌEMY</option>
<option value='KN'>SAINT CHRISTOPHER AND NEVIS</option>
<option value='SH'>SAINT HELENA, ASCENSION AND TRISTAN DA CUNHA</option>
<option value='LC'>SAINT LUCIA</option>
<option value='MF'>SAINT MARTIN (FRENCH PART)</option>
<option value='PM'>SAINT PIERRE AND MIQUELON</option>
<option value='VC'>SAINT VINCENT AND THE GRENADINES</option>
<option value='WS'>SAMOA</option>
<option value='SM'>SAN MARINO</option>
<option value='ST'>SAO TOME AND PRINCIPE</option>
<option value='SA'>SAUDI ARABIA</option>
<option value='SN'>SENEGAL</option>
<option value='RS'>SERBIA</option>
<option value='SC'>SEYCHELLES</option>
<option value='SL'>SIERRA LEONE</option>
<option value='SG'>SINGAPORE</option>
<option value='SX'>SINT MAARTEN (DUTCH PART)</option>
<option value='SK'>SLOVAKIA</option>
<option value='SI'>SLOVENIA</option>
<option value='SB'>SOLOMON ISLANDS</option>
<option value='SO'>SOMALIA</option>
<option value='ZA'>SOUTH AFRICA</option>
<option value='GS'>SOUTH GEORGIA AND SOUTH SANDWICH ISLANDS</option>
<option value='KR'>SOUTH KOREA</option>
<option value='SS'>SOUTH SUDAN</option>
<option value='ES'>SPAIN</option>
<option value='LK'>SRI LANKA</option>
<option value='SD'>SUDAN</option>
<option value='SR'>SURINAME</option>
<option value='SJ'>SVALBARD AND JAN MAYEN</option>
<option value='SZ'>SWAZILAND</option>
<option value='SE'>SWEDEN</option>
<option value='CH'>SWITZERLAND</option>
<option value='SY'>SYRIA</option>
<option value='TW'>TAIWAN</option>
<option value='TJ'>TAJIKISTAN</option>
<option value='TZ'>TANZANIA</option>
<option value='TH'>THAILAND</option>
<option value='TL'>TIMOR-LESTE</option>
<option value='TG'>TOGO</option>
<option value='TK'>TOKELAU ISLANDS</option>
<option value='TO'>TONGA</option>
<option value='TT'>TRINIDAD AND TOBAGO</option>
<option value='TN'>TUNISIA</option>
<option value='TR'>TURKEY</option>
<option value='TM'>TURKMENISTAN</option>
<option value='TC'>TURKS AND CAICOS ISLANDS</option>
<option value='TV'>TUVALU</option>
<option value='AE'>U.A.E.</option>
<option value='UG'>UGANDA</option>
<option value='GB'>UK</option>
<option value='UA'>UKRAINE</option>
<option value='UM'>UNITED STATES MINOR OUTLYING ISLANDS</option>
<option value='UY'>URUGUAY</option>
<option value='US' selected="selected">USA</option>
<option value='UZ'>UZBEKISTAN</option>
<option value='VU'>VANUATU</option>
<option value='VA'>VATICAN</option>
<option value='VE'>VENEZUELA</option>
<option value='VN'>VIETNAM</option>
<option value='VG'>VIRGIN ISLANDS, BRITISH</option>
<option value='VI'>VIRGIN ISLANDS, U.S.</option>
<option value='WF'>WALLIS AND FUTUNA ISLANDS</option>
<option value='EH'>WESTERN SAHARA</option>
<option value='YE'>YEMEN</option>
<option value='ZM'>ZAMBIA</option>
<option value='ZW'>ZIMBABWE</option>
							</html:select> 
							</td>
							 
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.Country" />:<font color="red">*</font></td>
							<td class="field2" width="30%" nowrap>
								<html:select property="billtocountry" styleId="billtocountry"   tabindex="28" styleClass="fieldinput2  validate[required]"
									onchange="switchStateProvince($('#billtocountry').val(),'billtoState','txtBilltoProvince');updateStateList(this.value, 'billtoState');">
									<--html:optionsCollection property="countryList" />
								</html:select>
							</td>
						</tr>

						
						<tr align="left">
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.AddressLine1" />:<font color="red">*</font></td>
							<td class="field2" width="30%" nowrap><html:text property="shiptoaddr"  styleClass="fieldinput2 validate[required]" tabindex="9"  styleId="shiptoaddr" /></td>
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.AddressLine1" />:<font color="red">*</font></td>
							<td class="field2" width="30%" nowrap><html:text property="billtoaddr" styleClass="fieldinput2 validate[required]" tabindex="29"  styleId="billtoaddr" /></td>
						</tr>
						<tr align="left">
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.AddressLine2" />:</td>
							<td class="field2" width="30%" nowrap><html:text property="shiptoaddr2" styleClass="fieldinput2" tabindex="10"  styleId="shiptoaddr2" /></td>
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.AddressLine2" />:</td>
							<td class="field2" width="30%" nowrap><html:text property="billtoaddr2" styleClass="fieldinput2" tabindex="30"  styleId="billtoaddr2" /></td>
						</tr>
						<tr align="left">
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.City" />:<font color="red">*</font></td>
							<td class="field2" width="30%" nowrap><html:text property="shiptocity" styleClass="fieldinput2 validate[required]" tabindex="11"  styleId="shiptocity" /></td>
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.City" />:<font color="red">*</font></td>
							<td class="field2" width="30%" nowrap><html:text property="billtocity" styleClass="fieldinput2 validate[required]" tabindex="31"  styleId="billtocity" /></td>
						</tr>
						<tr align="left">
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.County" />:</td>
							<td class="field2" width="30%" nowrap><html:text property="shiptoCounty" styleClass="fieldinput2" tabindex="12"  styleId="shiptoCounty" /></td>
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.County" />:</td>
							<td class="field2" width="30%" nowrap><html:text property="billtoCounty" styleClass="fieldinput2" tabindex="32"  styleId="billtoCounty" /></td>
						</tr>
						<tr align="left">
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.StateProvince" />:</td>
							<td class="field2" width="30%" nowrap><html:text property="txtShiptoProvince" styleId="txtShiptoProvince" tabindex="13" styleClass="fieldinput2" style="display:none" />
								<html:select property="shiptoState" styleId="shiptoState"  tabindex="13" styleClass="fieldinput2" >
									<--html:optionsCollection property="stateList" />
								</html:select>  
							</td>
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.StateProvince" />:</td>
							<td class="field2" width="30%" nowrap><html:text property="txtBilltoProvince" styleId="txtBilltoProvince" tabindex="33" styleClass="fieldinput2" style="display:none" /> 
								<html:select property="billtoState" styleId="billtoState"  tabindex="33" styleClass="fieldinput2" >
									<--html:optionsCollection property="stateList" />
								</html:select>  
							</td>
						</tr>
						<tr align="left">
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.Postcode" />:<font color="red">*</font></td>
							<td class="field2" width="30%" nowrap><html:text property="shiptozip" styleClass="fieldinput2 validate[required]" tabindex="14"  styleId="shiptozip" /></td>
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.Postcode" />:<font color="red">*</font></td>
							<td class="field2" width="30%" nowrap><html:text property="billtozip" styleClass="fieldinput2 validate[required]" tabindex="34"  styleId="billtozip" /></td>
						</tr>
						
						<tr align="left" id="tpmTR" style="display:none">
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.RepairCenterAddress" />:<font color="red">*</font></td>
							<td colspan="3" id="tpmTD"></td>
						</tr>
					</table>
					<br>
					<table  class="normal accountInfo">
						<tr>
							<td colspan="4" class="subheading"><mtag:message key="WEB.WebAccount" /><font color="red">*</font></td>
						 </tr>
						 
						<tr align="left">
							<td class="label2" width="20%"><mtag:message key="WEB.USERID" />:</td>
							<td class="field2" width="80%" colspan="3" >
							<html:text property="username" styleClass="fieldinput2 validate[required,minSize[8],maxSize[100],custom[email]]" tabindex="41"  styleId="username"  
									maxlength="100"    onchange="checkUsername(this.value)" /></td>
						</tr>
						<tr align="left">
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.Password" />:</td>
							<td class="field2" width="80%" colspan="3" nowrap>
							<html:password property="password" styleId="password" styleClass="fieldinput2 validate[required,minSize[8]]" maxlength="20" tabindex="42" />   </td>
						</tr>
						<tr align="left">
							<td class="label2" width="20%" nowrap><mtag:message key="WEB.RepeatPassword" />:</td>
							<td class="field2" width="80%" colspan="3" nowrap>
							<html:password property="cfmpwd" styleId="cfmpwd" styleClass="fieldinput2 validate[required,equals[password]]" maxlength="20" tabindex="43" />    </td>
						</tr>
			 
					</table>
					<br>
					<div align="center">
						<c:if test="${TAG_LANG=='tw'}">
							<input id="chkAgree" type="checkbox" name="chkAgree" class="validate[required]">
							<label for="chkAgree">
							我已經詳細閱讀<a href="http://tw.getac.com/term-of-use.html" target="_blank">使用條款</a>及<a href="http://tw.getac.com/privacy-policy.html" target="_blank">隱私權原則</a></label>	
							<br/>
							<br/>
						</c:if>
						<input type="hidden" name="method" value="createCompany" />
						<html:hidden property="soNumber" />
						<html:hidden property="customerId" styleId="customerId" />
						<html:hidden property="otsTrackingNumber" styleId="otsTrackingNumber" />
						<input type="submit" tabindex="44"  class="buttonleg" value="<mtag:message key="WEB.Submit"/>" name="btnSubmit">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; 
						<input type="reset" class="buttonleg" tabindex="45"   value="<mtag:message key="WEB.Reset"/>" onclick="jQuery('#m1100ActionForm').validationEngine('hide')">
					</div>
				</html:form>

			</div>
		</div>
	</div>
</body>
</html:html>
