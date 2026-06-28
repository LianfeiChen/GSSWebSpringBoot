<%@ include file="/Header/TagHeader.jsp"%>

<html:html>
<head>
<title>	M3353 Register RMA </title>
<%@ include file="/Header/StyleJSHeader.jsp"%>
<script type='text/javascript' src='${ctx}/dwr/interface/M3343MBDWRBean.js'></script>
<script type='text/javascript' src='${ctx}/dwr/engine.js'></script>
<script type='text/javascript' src='${ctx}/dwr/util.js'></script>
<Script type='text/javascript'>

function doApply(Form)
{
	document.all.sub.value = "doApply";
	document.all.btnSubmit.disabled=true;
	Form.submit();
}
function state1OnChange(){
	document.forms[0].state.value = document.forms[0].state1.value;
}
function checkCountry(value){

	if(value == "USA"){
		document.getElementById("state").style.display = "none";
		document.getElementById("state1").style.display = "";
		document.forms[0].state.value = document.forms[0].state1.value;
	}
	else{

		document.getElementById("state1").style.display = "none";
		document.getElementById("state").style.display = "";
	}
}
function onLoad()
{
	getAddressInfo(document.all.shipping_address.value);
	//getCategory();
	checkWar_agree();
	checkBox();
	checkCountry(document.all.country.value);
}
function checkForm(){
	 document.forms[0].submit2.disabled=true;

	  if(document.all.checkMailBox.checked==true){
		  var arrElementID = ["address","country", "city","zip", "phone", "attention1","email"];
		  var arrMessage = ["Address Line 1","Country", "City","Zip", "Phone","Attention1", "eMail"];
		  if(!checkElement(arrElementID, arrMessage))
		  return false;
		  if(document.all.country.value=="USA" && document.all.state.value==""){
			  alert("Please Input the [State/Province*]!");
			  document.forms[0].submit2.disabled=false;
			  return false;
		  }
	  }
	  else{
		  var arrElementID = ["companyName","email", "country","city", "state", "zip","fax", "phone","address", "address2","attention1", "shipping_address"];
		  var arrDisabled = [false,false,false,false,false,false,false,false,false,false,false,true ];
		  setObjectDisabled(arrElementID, arrDisabled);

		  if(document.all.shipto_sys_id.value == ""){
			  alert("Please Change Ship to Address!");
			  document.forms[0].submit2.disabled=false;
			  document.all.checkMailBox.checked=true;
			  return false;
		  }
	  }

	  var arrElementID2 = ["serialnumber", "partnumber","model", "description"];
	  var arrMessage2 = ["Getac SN", "Part Number","Getac Model", "Description"];
	  if(!checkElement(arrElementID2, arrMessage2))
	  return false;

	  return true;

  }
  function textCounter(field, maxlimit) {

	  if (field.value.length >= maxlimit) // if too long...trim it!
	  field.value = field.value.substring(0, maxlimit-1);
  }
function checkElement(arrElementID, arrMessage)
{
	for(var i = 0; i<arrElementID.length; i++ )
	{
		var oElement = document.getElementById(arrElementID[i]);

		if(oElement.value=="")
		{
			alert("Please Input the ["+arrMessage[i]+"]!");
			oElement.focus();
			document.forms[0].submit2.disabled=false;
			return false ;
		}
	}
	return true;

}
function setObjectDisabled(arrElementID, arrDisabled)
{
	for(var i = 0; i<arrElementID.length; i++ )
	{
		var oElement = document.getElementById(arrElementID[i]);
		oElement.disabled = arrDisabled[i];
	}

}

 function checkBox(){
	  if(document.all.checkMailBox.checked==false){

		  var arrElementID = ["companyName","email", "country","city", "state","state1", "zip","fax", "phone","address", "address2","attention1", "shipping_address"];
		  var arrDisabled = [true,true,true,true,true,true,true,true,true,true,true,true,false ];
		  setObjectDisabled(arrElementID, arrDisabled);
		  document.all.shipto_sys_id.value = document.all.shipping_address.value;
	  }
	  else
	  {
		  var arrElementID = ["companyName","email", "country","city", "state","state1", "zip","fax", "phone","address", "address2","attention1", "shipping_address"];
		  var arrDisabled = [false,false,false,false,false,false,false,false,false,false,false,false,true ];
		  setObjectDisabled(arrElementID, arrDisabled);
		  document.all.shipto_sys_id.value = "";
	  }

  }

function getAddressInfo(shippaddressid){

       if(document.all.checkMailBox.checked==false){
		   shippaddressid = new String(shippaddressid);
		   shippaddressid = shippaddressid.toUpperCase();
		   DWREngine.setAsync(false);
		   M3343MBDWRBean.getAddress(shippaddressid, callBackAddress);
	   }
  }
  function callBackAddress(vRet){
  if(vRet != null){
		  document.all.companyName.value = vRet.ORG_ENG_NAME;
		  document.all.email.value=vRet.E_MAIL;
		  if(document.all.country.value=="")
		  document.all.country.value="USA";
		  else
		  document.all.country.value=vRet.COUNTRY;
		  document.all.phone.value=vRet.TELEPHONE;
		  document.all.city.value=vRet.CITY;
		  document.all.state.value=vRet.STATE;
		  document.all.state1.value=vRet.STATE;
		  document.all.zip.value=vRet.POSTCODE;
		  document.all.fax.value=vRet.FAX;
		  document.all.address.value=vRet.ADDRL1;
		  document.all.address2.value=vRet.ADDRL2;
		  document.all.attention1.value=vRet.CONTACT_FIRNAME;
	  }
  }
function checkWar_agree()
{
	if (document.forms[0].war_agree.checked==true )
	document.forms[0].btnSubmit.disabled=false;
	else
	document.forms[0].btnSubmit.disabled=true;
}
function doChangeAddr(sAddID)
{
	getAddressInfo(sAddID);
	checkCountry(document.all.country.value);
}
 function searchModelInfo(sn) {
    if (sn != "") {
      sn = new String(sn);
      sn = sn.toUpperCase();
      DWREngine.setAsync(false);
      M3343MBDWRBean.getModelInfo(sn, callback);
    }
  }
  function callback(vRet) {
	  var iDifferDates = 0;

	  if(vRet != null){
		  document.all.partnumber.value = vRet.COM_PART_ID;
		   DWRUtil.setValue('lbPN',vRet.COM_PART_ID);
		  if(vRet.SHIP_DATE != ""){
			  //alert(vRet.SHIP_DATE);
			  iDifferDates = parseInt(differDate(vRet.SHIP_DATE), 10);
			  if(iDifferDates >180)
			  {
				  document.all.warranty.value="1";
				  document.all.lbWarranty.innerHTML = "<font color = 'red'><b>No</b></font>";
				  //DWRUtil.setValue('lbWarranty',"<font size = size+1 color = 'red'>No</font>");
			  }
			  else
			  {
				  document.all.warranty.value="0";
				  DWRUtil.setValue('lbWarranty',"Yes");
			  }

		  }
		  if(vRet.COM_MODEL_ID != ""){
			  document.all.model.value=vRet.COM_MODEL_ID;
			  DWRUtil.setValue('lbModel',vRet.COM_MODEL_NAME);
		  }
	  }
	  else
	  {
		  document.all.serialnumber.value = "";
		  alert("Can not find Serial Number");
	  }

  }
  function differDate(strStartDate) {
	  today = new Date();

	 // var strStartDate = "2011-01-01";//document.all.opday.value;
	  var strEndDate = "2011-09-29";//today.getFullYear()+"/"+ (today.getMonth()+1)+ "/" + today.getDate() ;//document.form2.edday.value;
	  strStartDate=strStartDate.replace(/-/g,"/");
	  strEndDate=strEndDate.replace(/-/g,"/");

	  var date_S   =   Date.parse(strStartDate);
	  var date_E   =   Date.parse(strEndDate);
	  var differDate = Math.floor((date_E-date_S)/(60*60*1000*24) );
	  //alert(strEndDate);
	  //alert(differDate);
	 return differDate;
  }

</Script>
</head>
<body bgcolor="#FFFFFF" onload="onLoad()">
	<div align="center">
		${m3353ActionForm.strMessage}
	</div>

	<html:form action="/m3353Action.do" method="POST" onsubmit="return checkForm()">
<!--<input type="button" value="t" onclick="differDate()"/>-->
		<br>
			<table  style=" border-spacing: 0px; width: 900px; margin-right: auto; margin-left: auto;"  class = "normal" border="1">
				<tr bgcolor="E4E4E4" valign=middle>
					<td width="100%" colspan=4 align="left"><b> <mtag:message key="WEB.ShippingAddress"/>:</b><mtag:message key="WEB.ChangeShiptoAddress"/>
						<input type="checkbox" name="checkMailBox" onclick="checkBox()"></td>
					</tr>
					<tr>
						<td class="oddfield" width="15%"><font face="Arial" size=2><mtag:message key="WEB.Location"/>:</font></td>
						<td width="25%"> 
							<html:select property="shipping_address" styleId="shipping_address"  onchange="doChangeAddr(this.value)" >
								<html:optionsCollection property="listAddress"/>
							</html:select>
							</td>

							<td class="oddfield" width="15%"><mtag:message key="WEB.CustomerName"/>:</td>
							<td class="oddfield" width="25%">
								<html:text property="companyName" styleId="companyName"  />
							</td>
						</tr>
						<tr>
							<td class="oddfield" width="15%"><mtag:message key="WEB.AddressLine1"/><font class="warning">*</font>:</td>
							<td class="oddfield" width="25%">
								<html:text property="address"  styleId="address" size="28" />
							</td>
							<td class="oddfield" width="15%"><mtag:message key="WEB.AddressLine2"/>:</td>
							<td class="oddfield" width="25%">
								<html:text property="address2"  styleId="address2" size="28" />
							</td>
						</tr>
						<tr>
							<td class="oddfield" width="15%"><mtag:message key="WEB.City"/><font class="warning">*</font>:</td>
							<td class="oddfield" width="25%">
								<html:text property="city" size="15"  styleId="city" />
							</td>
							<td class="oddfield" width="15%"><mtag:message key="WEB.StateProvince"/><font class="warning">*</font>:</td>
							<td  width="25%">
								<html:select property="state1" styleId="state1"  onchange="state1OnChange()">
									<html:optionsCollection property="listState"/>
								</html:select>
								<html:text property="state" styleId="state" />

							</td>
						</tr>
						<tr>
							<td class="oddfield" width="15%"><mtag:message key="WEB.Country"/><font class="warning">*</font>:</td>
							<td class="oddfield" width="25%">
								<html:select property="country" styleId="country" onchange="checkCountry(this.value);" >
									<html:optionsCollection property="listCountry"/>
								</html:select>
							</td>
							<td class="oddfield" width="15%" nowrap="nowrap"><mtag:message key="WEB.Postcode"/><font class="warning">*</font>:</td>
							<td class="oddfield" width="25%">
								<html:text property="zip" size="10" maxlength="6"  styleId="zip"  />
							</td>

						</tr>
						<tr>
							<td class="oddfield" width="15%"><mtag:message key="WEB.Phone"/><font class="warning">*</font>:</td>
							<td class="oddfield" width="25%">
								<html:text property="phone" styleId="phone" size="20" />
							</td>
							<td class="oddfield" width="15%"><mtag:message key="WEB.Fax"/>:</td>
							<td class="oddfield" width="25%">
								<html:text property="fax" size="20"    styleId="fax"  />
							</td>
						</tr>
						<tr>
							<td class="oddfield" width="15%"><mtag:message key="WEB.AttentionTo"/><font class="warning">*</font>:</td>
							<td class="oddfield" width="25%">
								<html:text property="attention1" size="15" styleId="attention1"/>
							</td>
							<td class="oddfield" width="15%"><mtag:message key="WEB.EMail"/><font class="warning">*</font>:</td>
							<td class="oddfield" width="25%">
								<html:text property="email" size="25"  styleId="email" />
							</td>
						</tr>
					</table>
					<br/>
						<!--show rma detail-->
						<table border="1"  style=" border-spacing: 0px; width: 900px; margin-right: auto; margin-left: auto;"  id="RMADetails"  >

							<tr bgcolor="E4E4E4" valign=middle>
								<td colspan=4 align=left><b><font face="Arial" size=2>&nbsp;Getac <mtag:message key="WEB.ProductInformation"/></font></b></td>
							</tr>
							<tr>
								<td width="25%" align=right ><font face="Arial" size=2 color=#FF0000>*</font><font face="Arial" size=2 >Getac <mtag:message key="WEB.SN"/>#:</font></td>
								<td width="25%" align=left > <font face="Arial" size=2>
									<html:text property="serialnumber" styleId="serialnumber"  size="20" maxlength="50" onchange="searchModelInfo(this.value)" /></font>
									<br/> <font face="Arial" size="2" color="red">Getac <mtag:message key="WEB.SN"/># <mtag:message key="WEB.MustFillIn"/>.</font>
								</td>
								<td width="25%" align=right ><font face=Arial size=2>&nbsp;<mtag:message key="WEB.InWarranty"/>?:</font></td>
								<td width="25%" align=left ><font face=Arial size=2>&nbsp;
									<label id="lbWarranty"></label>
									<html:hidden property="warranty" styleId="warranty" />
									<!--<SELECT size=1 name="warranty" tabindex=18 id="warranty">
										<option value="0" selected>Yes</option>
										<option value="1">NO</option>
									</SELECT>-->
								</font>
								</td>
							</tr>
							<tr>
								<td  align=right><font face="Arial" size=2 >Getac <mtag:message key="WEB.Model"/>:</font></td>
								<td align=left>  &nbsp;
									<label id="lbModel"></label>
									<html:hidden property="model" styleId="model" />
								</td>
								<td align=right><font face="Arial" size=2>Getac <mtag:message key="WEB.PN"/>#:</font></td>
								<td align=left> <font face="Arial" size=2>&nbsp;
									<label id="lbPN"></label>
									<html:hidden property="partnumber" styleId="partnumber" />
								</font></td>
							</tr>

							<tr>
								<td  align=right><font face="Arial" size=2 color=#FF0000>* </font><font face="Arial" size=2 ><mtag:message key="WEB.ProbDesc"/>:</font></td>
								<td align=left colspan="3"> <font face="Arial" size=2>
									<html:textarea property="description" styleId="description"  cols="70" rows="4" onkeydown="textCounter(this.form.description,500);"></html:textarea></font></td>
								</tr>
								<tr bgcolor="E4E4E4" valign=middle>
									<td width="100%" colspan=4 align=left><b><font face="Arial" size=2>&nbsp;<mtag:message key="WEB.Terms"/></font></b></td>
								</tr>
								<tr>
									<td colspan="4">
										<input type="checkbox" name="war_agree" onclick="checkWar_agree();"><font face="Arial" size=3><b><mtag:message key="WEB.Acknowledge"/>:</b></font>
											<br>
												&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
												<font face="Arial" size=3>
													<b><mtag:message key="WEB.M3353Tips1"/>
													</b>
												</font>
												<br>
													&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
													<font face="Arial" size=3>
														<b><mtag:message key="WEB.M3353Tips2"/>
														</b></font>
														<br>
														</td>
													</tr>

													<tr bgcolor="E4E4E4">
														<td width="100%" align=left colspan="4"><font face=Arial size=2 color=#FF0000>
															<mtag:message key="WEB.RMATip5"/>.</font>
														</td>
													</tr>
												</table>
												<br >
													<html:hidden property="shipto_sys_id" styleId="shipto_sys_id"  value=""/>
<center>

	 <input  type="button" size="20" class="buttonleg" value="<mtag:message key="WEB.Apply"/>" name="btnSubmit" onclick="doApply(this.form)"  disabled/>
	 </center>
 <html:hidden property="sub" styleId="sub" />
</html:form>

</body>
</html:html>
