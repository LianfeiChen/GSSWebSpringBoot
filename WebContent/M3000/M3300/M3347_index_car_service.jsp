<%@ include file="/Header/TagHeader.jsp"%>
<%
	/**
	 * <p>Title:M3347 Register RMA </p>
	 * <p>Description: M3347 Web RMA Apply</p>
	 * <p>Copyright: Copyright (c) 2004-9-21</p>
	 * <p>Company: </p>
	 *
	 * @author Kelvin
	 * @version 1.0
	 */
%>
 
<html:html>
<head>
<title>M3347 Register RMA</title>
<%@ include file="/Header/JQueryValidationHeader.jsp"%>
<%@ include file="/Header/StyleJSHeader.jsp"%>
<script type='text/javascript' src='${ctx}/dwr/interface/M3343MBDWRBean.js'></script>
<script type='text/javascript' src='${ctx}/dwr/engine.js'></script>
<script type='text/javascript' src='${ctx}/dwr/util.js'></script>
<style type="text/css">
#popupWinID li{
	text-align:left;
	list-style: square;
}
</style>
</head>
<body bgcolor="#FFFFFF"
	onload="getAddressInfo(document.all.shipping_address.value,false);
            getCategory();
            checkWar_agree();
            checkAddrBox('shipAddrBox',false);
            checkCountry(document.all.country.value);
            checkradio();
            groupChange();
            pickupServiceOnLoad()">

	<%@ include file="/Header/cssBodyHeader.inc"%>
	<html:form action="/M3347Action.do" styleId="M3347ActionForm" method="POST" onsubmit="return checkForm()" >

		<c:if test="${sessionScope.iSCARSERVICE_COUNTRY=='YES'}">
			<font size="+1"><b><mtag:message key="SELECT.EMEA_RMA_DELIVERY_OPTIONS.PAC" /></b></font>
			<br />
			<mtag:message key="WEB.CARRMA.HEADTIP" />
		</c:if>


		<table  class="normal" border="1">
			<tr bgcolor="E4E4E4" valign=middle>
				<td width="100%" colspan=4 align="left"><font face="Arial" size=2><mtag:message key="WEB.PICKUPADDRESS" />: </font> <mtag:message key="WEB.CHANGEPICKUPADDRESS" /> <input type="checkbox"
					name="pickupAddBox" id="pickupAddBox" onclick="checkAddrBox('pickupAddBox',true);"></td>
			</tr>
			<tr>
				<td class="label2" width="15%"><font face="Arial" size=2><mtag:message key="WEB.Location" />:</font></td>
				<td width="25%"> <html:select styleClass="fieldInput2" property="pickup_address" styleId="pickup_address"
							onchange="getAddressInfo(this.value,true);checkPickUpCountry(document.all.pCountry.value)">
							<html:optionsCollection property="shipaddressList" />
						</html:select>
						<td class="label2" width="15%"><mtag:message key="WEB.CustomerName" />:</td>
						<td class="label2" width="25%"><html:text styleClass="fieldInput2" property="pCompanyName" styleId="pCompanyName" /></td>
			</tr>
			<tr>
				<td class="label2" width="15%"><mtag:message key="WEB.AddressLine1" /><font class="warning">*</font>:</td>
				<td class="label2" width="25%"><html:text styleClass="validate[condRequired[pickupAddBox]] fieldInput2" property="pAddress" styleId="pAddress" size="28" /></td>
				<td class="label2" width="15%"><mtag:message key="WEB.AddressLine2" />:</td>
				<td class="label2" width="25%"><html:text styleClass="fieldInput2" property="pAddress2" styleId="pAddress2" size="28" /></td>
			</tr>
			<tr>
				<td class="label2" width="15%"><mtag:message key="WEB.City" /><font class="warning">*</font>:</td>
				<td class="label2" width="25%"><html:text styleClass="validate[condRequired[pickupAddBox]] fieldInput2" property="pCity" size="15" styleId="pCity" /></td>
				<td class="label2" width="15%"><mtag:message key="WEB.StateProvince" /><font class="warning">*</font>:</td>
				<td width="25%"><html:select property="pState1" styleId="pState1" onchange="state1OnChange()">
						<html:optionsCollection property="stateList" />
					</html:select> <html:text styleClass="fieldInput2" property="pState" styleId="pState" /></td>
			</tr>
			<tr>
				<td class="label2" width="15%"><mtag:message key="WEB.Country" /><font class="warning">*</font>:</td>
				<td class="label2" width="25%"><html:select styleClass="validate[condRequired[pickupAddBox]] fieldInput2" property="pCountry" styleId="pCountry" onchange="checkCountry(this.value);" disabled="true">
						<mtag:multiLangOptionsCollection property="countryList" keyPrefix="AREA" />
					</html:select></td>
				<td class="label2" width="15%"><mtag:message key="WEB.Zip" /><font class="warning">*</font>:</td>
				<td class="label2" width="25%"><html:text styleClass="validate[condRequired[pickupAddBox] maxSize[9]]  fieldInput2" property="pZip" size="10" maxlength="9" styleId="pZip" /></td>

			</tr>
			<tr>
				<td class="label2" width="15%"><mtag:message key="WEB.Phone" /><font class="warning">*</font>:</td>
				<td class="label2" width="25%"><html:text styleClass="validate[condRequired[pickupAddBox]] fieldInput2" property="pPhone" styleId="pPhone" size="20" /></td>
				<td class="label2" width="15%"><mtag:message key="WEB.Mobile" /><font class="warning">*</font>:</td>
				<td class="label2" width="25%"><html:text styleClass="validate[required,maxSize[15]] fieldInput2" property="pMobile" size="15" maxlength="15" styleId="pMobile" /></td>
			</tr>
			<tr>
				<td class="label2" width="15%"><mtag:message key="WEB.AttentionTo" /><font class="warning">*</font>:</td>
				<td class="label2" width="25%"><html:text styleClass="validate[condRequired[pickupAddBox]] fieldInput2" property="pAttention1" size="15" styleId="pAttention1" /></td>
				<td class="label2" width="15%"><mtag:message key="WEB.Email" /><font class="warning">*</font>:</td>
				<td class="label2" width="25%"><html:text styleClass="validate[condRequired[pickupAddBox]] fieldInput2" property="pEmail" size="25" styleId="pEmail" /></td>
			</tr>

		</table>


		<br>
		<table   class="normal" border="1">
			<tr bgcolor="E4E4E4" valign=middle>
				<td width="100%" colspan=4 align="left"><b><mtag:message key="WEB.ShippingAddress" />:</b>
				<mtag:message key="WEB.ChangeShiptoAddress" /> <input type="checkbox" name="shipAddrBox" id="shipAddrBox" onclick="checkAddrBox('shipAddrBox',false);"></td>
			</tr>
			<tr>
				<td class="label2" width="15%"><font face="Arial" size=2><mtag:message key="WEB.Location" />:</font></td>
				<td width="25%"><html:select styleClass="fieldInput2" property="shipping_address" styleId="shipping_address"
							onchange="getAddressInfo(this.value,false);checkCountry(document.all.country.value)">
							<html:optionsCollection property="shipaddressList" />
						</html:select>

						<td class="label2" width="15%"><mtag:message key="WEB.CustomerName" />:</td>
						<td class="label2" width="25%"><html:text styleClass="fieldInput2" property="companyName" styleId="companyName" /></td>
			</tr>
			<tr>
				<td class="label2" width="15%"><mtag:message key="WEB.AddressLine1" /><font class="warning">*</font>:</td>
				<td class="label2" width="25%"><html:text styleClass="validate[condRequired[shipAddrBox]] fieldInput2" property="address" styleId="address" size="28" /></td>
				<td class="label2" width="15%"><mtag:message key="WEB.AddressLine2" />:</td>
				<td class="label2" width="25%"><html:text styleClass="fieldInput2" property="address2" styleId="address2" size="28" /></td>
			</tr>
			<tr>
				<td class="label2" width="15%"><mtag:message key="WEB.City" /><font class="warning">*</font>:</td>
				<td class="label2" width="25%"><html:text styleClass="validate[condRequired[shipAddrBox]] fieldInput2" property="city" size="15" styleId="city" /></td>
				<td class="label2" width="15%"><mtag:message key="WEB.StateProvince" /><font class="warning">*</font>:</td>
				<td width="25%"><html:select property="state1" styleId="state1" onchange="state1OnChange()">
						<html:optionsCollection property="stateList" />
					</html:select> <html:text styleClass="fieldInput2" property="state" styleId="state" /></td>
			</tr>
			<tr>
				<td class="label2" width="15%"><mtag:message key="WEB.Country" /><font class="warning">*</font>:</td>
				<td class="label2" width="25%"><html:select styleClass="validate[condRequired[shipAddrBox]] fieldInput2" property="country" styleId="country" onchange="checkCountry(this.value);">
						<mtag:multiLangOptionsCollection property="countryList" keyPrefix="AREA" />
					</html:select></td>
				<td class="label2" width="15%"><mtag:message key="WEB.Zip" /><font class="warning">*</font>:</td>
				<td class="label2" width="25%"><html:text styleClass="validate[condRequired[shipAddrBox]] fieldInput2" property="zip" size="10" maxlength="9" styleId="zip" /></td>

			</tr>
			<tr>
				<td class="label2" width="15%"><mtag:message key="WEB.Phone" /><font class="warning">*</font>:</td>
				<td class="label2" width="25%"><html:text styleClass="validate[condRequired[shipAddrBox]] fieldInput2" property="phone" styleId="phone" size="20" /></td>
				<td class="label2" width="15%"><mtag:message key="WEB.Fax" />:</td>
				<td class="label2" width="25%"><html:text styleClass="fieldInput2" property="fax" size="20" styleId="fax" /></td>
			</tr>
			<tr>
				<td class="label2" width="15%"><mtag:message key="WEB.AttentionTo" /><font class="warning">*</font>:</td>
				<td class="label2" width="25%"><html:text styleClass="validate[condRequired[shipAddrBox]] fieldInput2" property="attention1" size="15" styleId="attention1" /></td>
				<td class="label2" width="15%"><mtag:message key="WEB.Email" /><font class="warning">*</font>:</td>
				<td class="label2" width="25%"><html:text styleClass="validate[condRequired[shipAddrBox]] fieldInput2" property="email" size="25" styleId="email" /></td>
			</tr>
		</table>
		<hr>
		<!--show rma detail-->
		<table border=1  id="RMADetails"  >
			<tr bgcolor="E4E4E4" valign=middle>
				<td width="50%" colspan=2 align=left><b><font color="red"><mtag:message key="WEB.StepOne" />:</font><font face="Arial" size=2>&nbsp;<mtag:message
								key="WEB.ReturnMaterialAuthorizationDetail" /></font></b></td>
				<td width="50%" colspan=2 align=right></td>
			</tr>
			<tr>
				<td height="20" align=left colspan="5"><font face="Arial" size=2><B><mtag:message key="WEB.IHave" /> 
					<html:select property="userCategory" styleId="userCategory"
								onchange='loadModelList(this.value);getCategory();'>
								<mtag:multiLangOptionsCollection property="buList" keyPrefix="SELECT.Product_Type" />
							</html:select> <font face="Arial" size=2 color=#FF0000>*</font>
						<mtag:message key="WEB.ToRepair" /> <html:select property="rma_group" styleId="rma_group" value="1"  onchange="getCategory();groupChange();getDockingModelList(this.value)">
								<mtag:multiLangOptionsCollection property="rmaGroupList" keyPrefix="SELECT.GENERAL_CATEGORY" />
							</html:select> <font face="Arial" size=2 color=#FF0000>*</font>
						<mtag:message key="WEB.IsA" /> <html:select property="category" styleId="category" onchange="categoryChange();getDockingModelList(this.value)">
								<mtag:multiLangOptionsCollection property="categoryList" keyPrefix="CATEGORY" />
							</html:select> <html:hidden property="isUrgent" styleId="isUrgent" value="">
							</html:hidden>  </B> </font></td>
			</tr>
			<tr bgcolor="E4E4E4" valign=middle>
				<td width="50%" colspan=4 align=left><b><font color="red"><mtag:message key="WEB.STEPTWO" />:</font><font face="Arial" size=2>&nbsp;Getac <mtag:message key="WEB.ProductInformation" /></font></b></td>
			</tr>
			<tr>
				<td width="15%" align=right><font face="Arial" size=2 color=#FF0000>*</font><font face="Arial" size=2>Getac <mtag:message key="WEB.SN" />#:
				</font></td>
				<td align=left><font face="Arial" size=2>
					 <html:text  property="serialnumber" styleId="serialnumber" styleClass="validate[required] fieldInput2 AUTO_UPPERCASE"  size="20" maxlength="50"
							onchange="searchModelInfo()" /></font> <label id="showCARWording"></label> <br /> 
							<font face="Arial" size="2" color="red"><mtag:message key="WEB.MustFillIn" /></font></td>
				<td align=right><font face=Arial size=2>&nbsp;<mtag:message key="WEB.InWarranty" />?:
				</font></td>
				<td align=left><font face=Arial size=2> <SELECT size=1 name="warranty" tabindex=18 id="warranty">
							<option value="0" selected><mtag:message key="WEB.YES" /></option>
							<option value="1"><mtag:message key="WEB.NO" /></option>
					</SELECT></font></td>
			</tr>
			<tr>
				<td width="15%" align=right><font face="Arial" size=2 color=#FF0000>* </font><font face="Arial" size=2>Getac <mtag:message key="WEB.Model" />:
				</font></td>
				<td align=left> <html:select property="model" styleId="model" styleClass="validate[required]" onchange="modelOrSymptomChange()">
							<html:optionsCollection property="modelList" />
						</html:select></td>
				<td width="15%" align=right><font face="Arial" size=2>Getac <mtag:message key="WEB.PN" />#:
				</font></td>
				<td align=left>
					<html:text styleClass="fieldInput2" property="partnumber" styleId="partnumber" size="20" maxlength="20" />
				</td>
			</tr>

			<tr>
				<td width="15%" align=right><font face="Arial" size=2>Getac <mtag:message key="WEB.Invoice" /> #: </font></td>
				<td align=left><font face="Arial" size=2> <html:text styleClass="fieldInput2" property="invoice" styleId="invoice" size="20" maxlength="50" /></font></td>
			</tr>
			<tr>
				<td width="15%" align=right><font face="Arial" size=2><mtag:message key="WEB.CustomerReferNo" /> #:</font></td>
				<td align=left><font face="Arial" size=2> <html:text styleClass="fieldInput2" property="tracking_number" styleId="tracking_number" size="20" maxlength="20" /></font></td>
				<td width="15%" align=right><font face="Arial" size=2><mtag:message key="WEB.CustomerSN" /> #:</font></td>
				<td align=left><font face="Arial" size=2> <html:text styleClass="fieldInput2" property="customerSN" styleId="customerSN" size="20" maxlength="20" /></font></td>
			</tr>
			
			<!-- Crom update add id="flag" -->
			<tr id="flag">
				<td width="15%" align=right><font face="Arial" size=2 color=#FF0000>* </font><font face="Arial" size=2><mtag:message key="WEB.Symptom" />:</font></td>
				<td align=left colspan="3"><font face="Arial" size=2> <html:select property="symptom" styleId="symptom" styleClass="validate[required]" onchange="modelOrSymptomChange()">
							<mtag:multiLangOptionsCollection property="symptomList" keyPrefix="SELECT.RMA_SYMPTOM" />
						</html:select>
				</font></td>
			</tr>
			
			<tr>
				<td width="15%" align=right colspan="2" id="reimageTd">
					<font face="Arial" size=2 color=#FF0000>* </font> 
					<font face="Arial" size=2>
					<b><mtag:message key="WEB.ReImage" /></b>
					</font> 
					<a href="javascript:void(0)" onclick="jQuery(document).find('#howtopopup, #shade').fadeIn('slow');">
					<img  src="${ctx}/images/QA.png" width="24" />
					</a>
			   </td>
					
				<td align=left colspan="2">
					<html:radio property="reImage" styleClass="validate[required] radio" value="1"> <mtag:message key="WEB.YES" /> </html:radio> 
					<html:radio property="reImage" styleClass="validate[required] radio" value="0"> <mtag:message key="WEB.NO" /></html:radio> 
				</td>
			</tr>
			
			<tr>
				<td width="15%" align=right><font face="Arial" size=2><mtag:message key="WEB.ProbDesc" />:</font></td>
				<td align=left colspan="3"><font face="Arial" size=2> <html:textarea property="description" styleId="description" cols="70" rows="4" onkeydown="textCounter(this.form.description,500);"></html:textarea></font></td>
			</tr>
			<tr>
				<td width="15%" align=right><font face="Arial" size=2><mtag:message key="WEB.WinLogin" />:</font></td>
				<td align=left><font face="Arial" size=2> <html:text styleClass="fieldInput2" property="windowsLoginId" styleId="windowsLoginId" value="" size="20" maxlength="50" />
				</font></td>
				<td width="15%" align=right><font face="Arial" size=2><mtag:message key="WEB.WinPassword" />:</font></td>
				<td align=left><font face="Arial" size=2> <html:password styleClass="fieldInput2" property="windowsLoginPw" styleId="windowsLoginPw" value="" size="20" maxlength="50" />
				</font></td>
			</tr>
			<tr>
				<td align=left colspan="4"><font face="Arial" size=2> <mtag:message key="WEB.RMATIP1" />
				</font></td>
			</tr>

			<!--config-->
			<tr>
				<td width="100%" align=left colspan="4" bgcolor=#CC6600><font face=Arial size=2 color=#FFFFFF><mtag:message key="WEB.RMASentBack" />:</font></td>
			</tr>
			<tr>
				<td width="100%" align=left colspan="4"><font face="Arial" size=2> <c:if test="${not empty M3347ActionForm.listAccessory}">
							<c:forEach items="${M3347ActionForm.listAccessory}" var="item" varStatus="itemIndex">
								<input type="checkbox" name="item" id="ITEM${itemIndex.index}" value="${item.SELECT_ID}" />${item.SELECT_NAME}
                            </c:forEach>
						</c:if>
				</font> <br> <font face="Arial" size=2><mtag:message key="WEB.OtherItems" />:<input type='text' id="itemOther" name="itemOther" size="60" maxlength="100"></font></td>
			</tr>

			<tr bgcolor="E4E4E4" valign=middle>
				<td width="100%" colspan=4 align=left><b><font color="red"><mtag:message key="WEB.Step3" />:</font><font face="Arial" size=2>&nbsp;<mtag:message key="WEB.Terms" /></font></b></td>
			</tr>
			<tr>
				<td colspan="4"><input type="checkbox" name="war_agree" id="war_agree" onclick="checkWar_agree();"><font face="Arial" size=3><b><mtag:message key="WEB.Acknowledge" />:</b></font> <br>
					&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<font face="Arial" size=3><b>1. <mtag:message key="WEB.RMATip2" />
					</b></font> <br> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<font face="Arial" size=3><b>2.<mtag:message key="WEB.RMATip3" />
					</b></font> <br> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<font face="Arial" size=3><b>3.<mtag:message key="WEB.RMATip6" />
					</b></font> <br></td>
			</tr>
			<tr>
				<td width="100%" align=left colspan="4"><font face=Arial size=2> <mtag:message key="WEB.RMATip4" /></font></td>
			</tr>
			<tr bgcolor="E4E4E4">
				<td width="100%" align=left colspan="4"><font face=Arial size=2 color=#FF0000> <mtag:message key="WEB.RMATip5" /></font></td>
			</tr>
		</table>
		<br>
		<div align="center">
			<b><font color="red"><mtag:message key="WEB.Step4" />:</font><font face="Arial" size=2>&nbsp;<mtag:message key="WEB.Submit" /></font></b> <br> <input type="hidden" name="sub" id="sub"
				value="APPLY" />
			<html:hidden property="rmaType" styleId="rmaType"  />
			<html:hidden property="shipto_sys_id" styleId="shipto_sys_id" value="" />
			<html:hidden property="pickup_address_sys_id" styleId="pickup_address_sys_id" value="" />
			<html:hidden property="isSelectedCarService" styleId="isSelectedCarService" value="YES" />
			<input type="submit" class="buttonleg" size="20" value="<mtag:message key='WEB.Apply'/>" name="submit2" id="submit2" disabled />
		</div>
		<Script type="text/javascript">
        jQuery(document).ready(function(){
			// binds form submission and fields to the validation engine
			jQuery("#M3347ActionForm").validationEngine();
			//add trigger when validation succeed: disable all buttons
			$("#M3347ActionForm").bind("jqv.form.result", function(event , errorFound){
				if(!errorFound) 
				{
					enableAllFormlets(); 
					disableAllButtons();
					if($('#symptomPic').is(":visible")){
						$('#M3347ActionForm').attr('enctype','multipart/form-data');
					}
					else{
						$('#symptomPic').remove();	
					}
				};
			});
			jQuery(document).find('#howtopopup, #shade').fadeIn('slow');
		});

        function groupChange() {


            //capable for firefox
            if (document.forms[0].rma_group.value == "1") {//System is chosen
                document.getElementById("ITEM" + 0).checked = true;
                document.getElementById("ITEM" + 3).checked = false;
            } else if (document.forms[0].rma_group.value == "3") {//Motherboard is chosen
                document.getElementById("ITEM" + 3).checked = true;
                document.getElementById("ITEM" + 0).checked = false;

            } else {//Key parts is chosen
                document.getElementById("ITEM" + 3).checked = false;
                document.getElementById("ITEM" + 0).checked = false;

            }

        }
        function categoryChange() {

            if (document.forms[0].category.value == "R00001") {//AC Adapter
                document.forms[0].item[2].checked = true;
                document.forms[0].item[4].checked = false;
                document.forms[0].item[3].checked = false;
                document.forms[0].item[0].checked = false;
            } else if (document.forms[0].category.value == "R00003") {//battery
                document.forms[0].item[4].checked = true;
                document.forms[0].item[3].checked = false;
                document.forms[0].item[2].checked = false;
                document.forms[0].item[0].checked = false;
            }
        }
        function checkWar_agree()
        {
        	document.forms[0].submit2.disabled = !document.forms[0].war_agree.checked;
        }


        function checkCountry(value) {

            if (value == "USA") {
                //		alert("test 1!" + document.forms[0].state1.value);
                document.getElementById("state").style.display = "none";
                document.getElementById("state1").style.display = "";
                document.forms[0].state.value = document.forms[0].state1.value;
            }
            else {
                document.getElementById("state1").style.display = "none";
                document.getElementById("state").style.display = "";
            }
        }
        function checkPickUpCountry(value) {

            if (value == "USA") {
                //		alert("test 1!" + document.forms[0].state1.value);
                document.getElementById("pState").style.display = "none";
                document.getElementById("pState1").style.display = "";
                document.forms[0].pState.value = document.forms[0].pState1.value;
            }
            else {
                //		alert("test 2 !");
                document.getElementById("pState1").style.display = "none";
                document.getElementById("pState").style.display = "";
            }
        }

        function state1OnChange() {
            document.forms[0].state.value = document.forms[0].state1.value;
        }

        function getCategory() {
            var sLang = '${TAG_LANG}';
			M3343MBDWRBean.getCategory(document.all.userCategory.value,
					document.all.rma_group.value, sLang, setCategoryList);
		}
		function setCategoryList(vResult) {
			var oTarget = document.all.category;
			for (var i = oTarget.options.length - 1; i >= 0; i--)
				oTarget.remove(i);
			if (vResult == null) {
				alert('<mtag:message key="WEB.CategoryFail"/>');
				return false;
			} else {
				var  iPtr=0;
				for (iPtr = 0; iPtr < vResult.length; iPtr++) {
					var newOption = document.createElement('option');
					newOption.value = vResult[iPtr].PM_PART_CATEGORY_SYS_ID;
					newOption.text = vResult[iPtr].PM_PART_CATEGORY_NAME;
					document.all.category.options[iPtr] = newOption;
				}
			}
		}

		function loadModelList(productType) {
			productType = new String(productType);
			productType = productType.toUpperCase();
			DWREngine.setAsync(false);
			M3343MBDWRBean.getModelList(productType, {
				callback : setModelList,
				async : false
			});
		}

		function getDockingModelList(productType) {
			if (productType == 'pc00000049')
				loadModelList(productType);
			else
				loadModelList(document.all.userCategory.value);
		}

		function removeAllOptions() {
			var oTarget = document.all.model;
			for (var i = oTarget.options.length - 1; i > 0; i--)
				oTarget.remove(i);
		}

		function setModelList(vResult) {
			removeAllOptions();
			if (vResult == null) {
				alert('<mtag:message key="WEB.ModelFail"/>');
				return false;
			} else {

				for (var i = 0; i < vResult.length; i++) {
					var newOption = document.createElement('option');
					newOption.value = vResult[i].COM_MODEL_ID;
					newOption.text = vResult[i].COM_MODEL_NAME;
					document.all.model.options[i + 1] = newOption;
				}
			}
		}

		function getAddressInfo(addressid, isPickup) {
			addressid = new String(addressid);
			addressid = addressid.toUpperCase();
			if (document.all.shipAddrBox.checked == false && !isPickup) {//ship address changed
				DWREngine.setAsync(true);
				M3343MBDWRBean.getAddress(addressid, callBackShipAddress);
			}
			else if (document.all.pickupAddBox.checked == false && isPickup) { //pickup address changed
				DWREngine.setAsync(true);
				M3343MBDWRBean.getAddress(addressid, callBackPickUpAddress);
			}

		}
		 
		function callBackPickUpAddress(vRet) {
			if (vRet != null) {
				updateAddress(vRet,"p");
				checkPickUpCountry(document.all.pCountry.value);
			}
		}
		function callBackShipAddress(vRet) {
			if (vRet != null) {
				updateAddress(vRet,"");

				checkCountry(document.all.country.value);
			}
		}
		
		function getAddressItemId(addrPrefix, addrId)
		{
			if(addrPrefix=='')
				return '#'+addrId;
			return '#'+addrPrefix+addrId.charAt(0).toUpperCase() + addrId.slice(1);
		}
		function updateAddress(vRet, addrPrefix)
		{
			//if addrPrefix='p' it means pickup address, else it is ship address
			$(getAddressItemId(addrPrefix,'companyName')).val( vRet.ORG_ENG_NAME);
			$(getAddressItemId(addrPrefix,'email')).val( vRet.E_MAIL);
			$(getAddressItemId(addrPrefix,'country')).val( vRet.COUNTRY);

			$(getAddressItemId(addrPrefix,'phone')).val( vRet.TELEPHONE);
			$(getAddressItemId(addrPrefix,'city')).val( vRet.CITY);
			$(getAddressItemId(addrPrefix,'state')).val( vRet.STATE);
			$(getAddressItemId(addrPrefix,'state1')).val( vRet.STATE);
			$(getAddressItemId(addrPrefix,'zip')).val( vRet.POSTCODE);
			$(getAddressItemId(addrPrefix,'fax')).val( vRet.FAX);
			$(getAddressItemId(addrPrefix,'address')).val( vRet.ADDRL1);
			$(getAddressItemId(addrPrefix,'address2')).val( vRet.ADDRL2);
			$(getAddressItemId(addrPrefix,'attention1')).val( vRet.CONTACT_FIRNAME);
			$(getAddressItemId(addrPrefix,'mobile')).val( vRet.CELL_PHONE);
			
		}

		function searchModelInfo( ) {
			var sn = $('#serialnumber').val().toUpperCase().trim();
			if (sn != "") {
				sn = new String(sn);
				sn = sn.toUpperCase();
				pickupCountry = $('#pCountry').val();
				DWREngine.setAsync(false);
				M3343MBDWRBean.getModelInfo(sn, callbackForModel);
				if ('${sessionScope.iSCARSERVICE_COUNTRY}' == 'YES') {
					M3343MBDWRBean.checkCarSevice(sn,pickupCountry, callbackForCarService);
				}
			}
			
			var checkIsAlreadyCarRMAParam = {
				sub : "checkIsAlreadyCarRMA",
				serialnumber : sn
			};
			callJQueryAjax("M3347Action.do", checkIsAlreadyCarRMAParam, callbackCheckIsAlreadyCarRMA);
			
		}
		
		function callbackCheckIsAlreadyCarRMA(result){
			if(!result.success){
				alert(result.msg);
			}
		}

		function callbackForCarService(strIsYes) {

			if (strIsYes != null && "YES" == strIsYes) {
				document.getElementById("isSelectedCarService").value = "YES";
				document.getElementById("showCARWording").innerHTML = "<b><font color='green'>CAR Service is confirmed for this SN.</font></b>";

			} else {
				document.getElementById("showCARWording").innerHTML = "<b><font color='red'>CAR Service is not confirmed for this SN.</font></b>";
				alert("CAR Service is not confirmed for this SN.");

			}

		}

		function callbackForModel(vRet) {
			if (vRet != null) {
				document.all.partnumber.value = vRet.COM_PART_ID;
				document.all.warranty.value = vRet.WARRANTY;
				if (vRet.COM_MODEL_ID != "") {
					document.all.model.value = vRet.COM_MODEL_ID;
				}
			}

		}
		function checkForm() {

			if (document.getElementById('shipAddrBox').checked == true) {
			} else {

				if (document.getElementById('shipto_sys_id').value == "") {
					alert('<mtag:message key="WEB.ChangeShipAddr"/>');

					document.forms[0].submit2.disabled = false;
					document.getElementById('shipAddrBox').checked = true;
					return false;
				}
			}

			//car service
			if (document.getElementById('pickupAddBox').checked == true) {
				
			} else {

				if (document.getElementById('pickup_address_sys_id').value == "") {
					alert('<mtag:message key="WEB.ChangeShipAddr"/>');

					document.getElementById('pickupAddBox').checked = true;
					return false;

				}

			}
			
			
			 
			if (document.getElementById('symptom').value == "SM100"
					&& document.getElementById('description').value == "") {
				alert('<mtag:message key="WEB.PleaseInput"/> '
						+ '<mtag:message key="WEB.ProbDesc"/>');
				return false;
			}
			

		}

		function enableAllFormlets()
		{
			//enable all text boxes if they are disabled
			var aTextBoxes = $('INPUT[type=text],SELECT');
			var iPtr;
			for(iPtr=0;iPtr<aTextBoxes.length;iPtr++)
			{
				aTextBoxes[iPtr].disabled = false;
			}	
		}
		
		function checkAddrBox(addrBoxId, isPickupAddr)
		{
			var addrPrefix = isPickupAddr?'p':'';
			var isChecked = $('#'+addrBoxId).prop('checked');
			if(!isChecked) $('#'+addrBoxId).val('');//clear checkbox value to disable conditional validation
			var isDisabled = !isChecked;//if checked, then enabled
			
			
			$(getAddressItemId(addrPrefix,'companyName')).prop('disabled',isDisabled);
			$(getAddressItemId(addrPrefix,'email')).prop('disabled',isDisabled);
			$(getAddressItemId(addrPrefix,'country')).prop('disabled',isDisabled);
			$(getAddressItemId(addrPrefix,'city')).prop('disabled',isDisabled);
			$(getAddressItemId(addrPrefix,'state')).prop('disabled',isDisabled);
			$(getAddressItemId(addrPrefix,'state1')).prop('disabled',isDisabled);
			$(getAddressItemId(addrPrefix,'zip')).prop('disabled',isDisabled);
			$(getAddressItemId(addrPrefix,'fax')).prop('disabled',isDisabled);
			$(getAddressItemId(addrPrefix,'phone')).prop('disabled',isDisabled);
			$(getAddressItemId(addrPrefix,'address')).prop('disabled',isDisabled);
			$(getAddressItemId(addrPrefix,'address2')).prop('disabled',isDisabled);
			$(getAddressItemId(addrPrefix,'attention1')).prop('disabled',isDisabled);
			
			if(addrPrefix=='')//ship address
			{
				$('#shipping_address').prop('disabled',!isDisabled);
				if(isDisabled)
					$('#shipto_sys_id').val($('#shipping_address').val());
				else
					$('#shipto_sys_id').val('');//clear address id
			}
			else
			{
				$('#pickup_address').prop('disabled',!isDisabled);
				if(isDisabled)
					$('#pickup_address_sys_id').val($('#pickup_address').val());
				else
					$('#pickup_address_sys_id').val('');//clear address id
			}
			
		}
		 
		function pickupServiceOnLoad() {
			if ('${sessionScope.iSCARSERVICE_COUNTRY}' == 'YES') {

				getAddressInfo(document.getElementById("pickup_address").value,true);
				checkAddrBox('pickupAddBox',true);
				checkCountry(document.getElementById("pCountry").value);
			}

		}
		
		function checkradio() {
			var radios = document.getElementsByName('reImage');
			for (var i = 0; i < radios.length; i++) {
				radios[i].checked = false;
			}
		}
		
		//crom 2017/10/25 09:40
		//Triggered when a model(EX80) or symptom(damage(scratch)/cracked(damage)) changes
		function modelOrSymptomChange(){
			if ($('select[name="model"]  option:selected').text() == "EX80"
						&& ($('select[name="symptom"]').val() == "SM024" || $(
								'select[name="symptom"]').val() == "SM104")) {
				//htmlContent = '<span style="color:red">Warranty service does not extend to cosmetic wear & tear or damage, such as scratches to the EX80’s</span>'
				//showPopup('newWindow',htmlContent);
				jQuery(document).find('#popupWinID, #shade').fadeIn('slow');
				//check uploadPicNode is exists
				if($('#uploadPicNode').length>0){
					console.log("Node already exists");
				}else{
					//<input type="file" name="symptomPic" id="symptomPic class="validate[required]">
					var symptomPicNode = $('<tr id="uploadPicNode"><td width="15%" align="right"><font face="Arial" size=2 color=#FF0000>* </font><font face="Arial" size=2>EX80 Cosmetic Picture:</font></td ali><td colspan="3"><input type="file" name="symptomPic" id="symptomPic" class="validate[required]"></td></tr>');
					$('#flag').after(symptomPicNode);
				}
			}else{
				//If the selected model is not EX80 or symptom is not (damage(scratch)/cracked(damage))
				//remove the node(uploadPicNode)
				$('#uploadPicNode').remove();
			}
		}
		
		</script>
	</html:form>
	<iframe name="selectInfo"  width="0" height="0"></iframe>
	
	<!--popup-->
	<div class="popup_shadow" id="shade" style="display: none;"></div>

	<div class="popup" id="howtopopup" style="display: none; ">
		<div class="need_account_text">
			<mtag:message key="WEB.ReImageTip" />
			<div>
				<br>
				<span class="warning"><mtag:message key="WEB.ReImageTip.Confirm" /></span>
				<button type="button" onclick="javascript:$('#howtopopup, #shade').fadeOut('fast');" class="minibuttonleg"><mtag:message key="WEB.OK" /></button>
			</div>
		</div>
	</div>

	<div class="popup" id="popupWinID" style="display: none;">
		<div >
			<div align="center">
				
				<div style="color: red">Warning:				 </div>
				<br>
				<ul style="text-align:left;list-style: square;">
					<li>Suggest customers to backup / delete device data before sending to Getac. 
						Please refer to the download link below to get erase tool and user guide: 
						<a href="http://en.getac.com/inc/filereader.aspx?fileid=108677&cateid=100211">http://en.getac.com/inc/filereader.aspx?fileid=108677&amp;cateid=100211</a>
					<li>Warranty does not apply to cosmetic wear; tear and damage, including but not limited to scratches.     
					<li>Battery Service Request: Getac service center will test your battery to see if it retains less than 50 percent (Getac utility detection) of its original capacity.
           				Getac service center will test your batteries. Batteries which retaining capacity is above 50 percent of original capacity will not be replaced and will cause related fee to users
				</ul>
				<br>
				<br>
				<button type="button" onclick="javascript:$('#popupWinID, #shade').fadeOut('fast');" class="minibuttonleg"><mtag:message key="WEB.OK" /></button>
			</div>
			
		</div>
	</div>

	<%@ include file="/Header/cssBodyFooter.inc"%>
</body>
</html:html>
