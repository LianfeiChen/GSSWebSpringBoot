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
<html>
<head>
<title>M3347 Register RMA</title>
<%@ include file="/Header/JQueryValidationHeader.jsp"%>
<%@ include file="/Header/StyleJSHeader.jsp"%>
<%@ include file="/Header/CalendarHeader.jsp"%>
<script type='text/javascript'
	src='${ctx}/dwr/interface/M3343MBDWRBean.js'></script>
<script type='text/javascript' src='${ctx}/dwr/engine.js'></script>
<script type='text/javascript' src='${ctx}/dwr/util.js'></script>
<style type="text/css">
#popupWinID li {
	text-align: left;
	list-style: square;
}
</style>
</head>
<body bgcolor="#FFFFFF"
	onload="getAddressInfo(document.all.shipping_address.value);getCategory(); shipAddressCheckBoxChanged(); checkradio(); checkCountry(document.all.country.value); groupChange();checkAddrBox('pickupAddBox',true);">
	<!-- page header -->
	<%@ include file="/Header/cssBodyHeader.inc"%>
	<!-- Crom update add enctype="multipart/form-data" -->
	<html:form styleId="M3347ActionForm" action="/M3347Action.do"
		method="POST">
		<table style="width: 100%;" class="normal" border="1">
			<c:if test="${M3347ActionForm.rmaType=='AES'}">
				<caption>
					<strong> <mtag:message key="WEB.MenuItem.AESLUSRMA_TITLE" />
					</strong>
				</caption>
			</c:if>
			<tr bgcolor="E4E4E4" valign=middle>
				<td width="100%" colspan=4 align="left"><b><mtag:message
							key="WEB.ShippingAddress" />:</b> <mtag:message
						key="WEB.ChangeShiptoAddress" /> <input type="checkbox"
					name="shipAddressCheckBox" id="shipAddressCheckBox"
					onclick="shipAddressCheckBoxChanged()"></td>
			</tr>
			<tbody id="shipAddressTable">
				<tr>
					<td class="label2" width="15%"><mtag:message
							key="WEB.Location" />:</td>
					<td width="25%"><html:select styleClass="fieldinput2"
							property="shipping_address" styleId="shipping_address"
							onchange="getAddressInfo(this.value);checkCountry(document.all.country.value)">
							<html:optionsCollection property="shipaddressList" />
						</html:select></td>
					<td class="label2" width="15%"><mtag:message
							key="WEB.CustomerName" />:</td>
					<td class="label2" width="25%"><html:text
							styleClass="fieldinput2" property="companyName"
							styleId="companyName" /></td>
				</tr>
				<tr>
					<td class="label2" width="15%"><mtag:message
							key="WEB.AddressLine1" /><span class="warning">*</span>:</td>
					<td class="label2" width="25%"><html:text
							styleClass="  fieldinput2" property="address" styleId="address"
							size="28" /></td>
					<td class="label2" width="15%"><mtag:message
							key="WEB.AddressLine2" />:</td>
					<td class="label2" width="25%"><html:text
							styleClass="fieldinput2" property="address2" styleId="address2"
							size="28" /></td>
				</tr>
				<tr>
					<td class="label2" width="15%"><mtag:message key="WEB.City" /><span
						class="warning">*</span>:</td>
					<td class="label2" width="25%"><html:text
							styleClass=" fieldinput2" property="city" size="15"
							styleId="city" /></td>
					<td class="label2" width="15%"><mtag:message
							key="WEB.StateProvince" />:</td>
					<td width="25%"><html:select property="state1"
							styleId="state1" onchange="state1OnChange()">
							<html:optionsCollection property="stateList" />
						</html:select> <html:text styleClass=" fieldinput2" property="state"
							styleId="state" /></td>
				</tr>
				<tr>
					<td class="label2" width="15%"><mtag:message key="WEB.Country" /><span
						class="warning">*</span>:</td>
					<td class="label2" width="25%"><html:select
							styleClass=" fieldinput2" property="country" styleId="country"
							onchange="checkCountry(this.value);">
							<mtag:multiLangOptionsCollection property="countryList"
								keyPrefix="AREA" />
						</html:select></td>
					<td class="label2" width="15%"><mtag:message key="WEB.Zip" /><span
						class="warning">*</span>:</td>
					<td class="label2" width="25%"><html:text
							styleClass=" fieldinput2" property="zip" size="10" maxlength="9"
							styleId="zip" /></td>

				</tr>
				<tr>
					<td class="label2" width="15%"><mtag:message key="WEB.Phone" /><span
						class="warning">*</span>:</td>
					<td class="label2" width="25%"><html:text
							styleClass=" fieldinput2" property="phone" styleId="phone"
							size="20" /></td>
					<%-- <td class="label2" width="15%"><mtag:message key="WEB.Fax" />:</td>
					<td class="label2" width="25%"><html:text styleClass="fieldinput2" property="fax" size="20" styleId="fax" /></td> --%>
					<td class="label2" width="15%"><mtag:message
							key="WEB.AttentionTo" /><span class="warning">*</span>:</td>
					<td class="label2" width="25%"><html:text
							styleClass=" fieldinput2" property="attention1" size="15"
							styleId="attention1" /></td>
				</tr>
				<tr>
					<td class="label2" width="15%"><mtag:message key="WEB.Email" /><span
						class="warning">*</span>:</td>
					<td colspan="3" class="label2" width="25%"><html:text
							styleClass=" fieldinput2" property="email" size="25"
							styleId="email" /></td>
				</tr>
			</tbody>
		</table>
		<hr>

		<!--show rma detail-->
		<table border="1"
			style="border-spacing: 0px; width: 100%; margin-right: auto; margin-left: auto;"
			id="RMADetails">
			<tr bgcolor="E4E4E4" valign=middle>
				<td width="50%" colspan=2 align=left><b><span
						class="warning"><mtag:message key="WEB.StepOne" />:</span>&nbsp;<mtag:message
							key="WEB.ReturnMaterialAuthorizationDetail" /></b></td>
				<td width="50%" colspan=2 align=right></td>
			</tr>
			<tr>
				<td height="20" align=left colspan="4"><B><mtag:message
							key="WEB.IHave" /> <html:select property="userCategory"
							styleId="userCategory"
							onchange='loadModelList(this.value);getCategory();'>
							<mtag:multiLangOptionsCollection property="buList"
								keyPrefix="SELECT.Product_Type" />
						</html:select> <span class="warning">*</span> <mtag:message key="WEB.ToRepair" />
						<html:select property="rma_group" styleId="rma_group" value="1"
							onchange="getCategory();groupChange();getDockingModelList(this.value)">
							<mtag:multiLangOptionsCollection property="rmaGroupList"
								keyPrefix="SELECT.GENERAL_CATEGORY" />
						</html:select> <span class="warning">*</span> <mtag:message key="WEB.IsA" /> <html:select
							property="category" styleId="category"
							onchange="categoryChange();getDockingModelList(this.value)">
							<mtag:multiLangOptionsCollection property="categoryList"
								keyPrefix="CATEGORY" />
						</html:select> <html:hidden property="isUrgent" styleId="isUrgent" value="" />
						<c:if test="${sessionScope.com_sys_id=='com0022193'}">Is Urgent? <input
								type="checkbox" name="isUrgent_c" id="isUrgent_c">
						</c:if> </B></td>
			</tr>
			<tr bgcolor="E4E4E4" valign=middle>
				<td width="50%" colspan=4 align=left><b><span
						class="warning"><mtag:message key="WEB.STEPTWO" />:</span>
						&nbsp;Getac <mtag:message key="WEB.ProductInformation" /> </b></td>
			</tr>
			<tr>
				<td width="15%" align=right><span class="warning">*</span>
					Getac <mtag:message key="WEB.SN" />#:</td>
				<td align=left><html:text
						styleClass="validate[required],fieldinput2 AUTO_UPPERCASE"
						property="serialnumber" styleId="serialnumber" size="20"
						maxlength="50" onchange="searchModelInfo()" /><br />
				<label id="showCARWording"></label> <label id="showAESWording"></label>
					<br /> <span class="warning"><mtag:message
							key="WEB.MustFillIn" /></span></td>
				<td align=right>&nbsp;<mtag:message key="WEB.InWarranty" />?:
				</td>
				<td align=left><SELECT size=1 name="warranty" tabindex=18
					id="warranty">
						<option value="0" selected><mtag:message key="WEB.YES" /></option>
						<option value="1"><mtag:message key="WEB.NO" /></option>
				</SELECT></td>
			</tr>
		</table>
		<table border="1"
			style="border-spacing: 0px; width: 100%; margin-right: auto; margin-left: auto;">
			<!-- Crom.lai add 2018/1/24 10:51 -->
			<thead id="pickupAddBoxTr" style="display: none;">
				<tr bgcolor="E4E4E4" valign=middle>
					<td colspan="4" align="left" width="100%"><font face="Arial" size="2"><mtag:message
								key="WEB.PICKUPADDRESS" />: </font> <mtag:message
							key="WEB.CHANGEPICKUPADDRESS" /> <input type="checkbox"
						name="pickupAddBox" id="pickupAddBox"
						onclick="checkAddrBox('pickupAddBox',true);"></td>
				</tr>
			</thead>
			<tbody id="pickupAddTr" style="display: none;">
				<tr>
					<%-- <td class="label2" width="15%"><font face="Arial" size=2><mtag:message key="WEB.Location" />:</font></td>
						<td width="25%"><html:select styleClass="fieldInput2" property="pickup_address" styleId="pickup_address"
							onchange="getpAddressInfo(this.value,true);checkPickUpCountry(document.all.pCountry.value)">
							<html:optionsCollection property="shipaddressList" />
							</html:select> --%>
					<td class="label2" width="25%"><mtag:message key="WEB.CustomerName" />:</td>
					<td class="label2" width="25%"><html:text styleClass="fieldInput2"
							property="pCompanyName" styleId="pCompanyName" /></td>
					<td class="label2" width="25%"><mtag:message key="WEB.AttentionTo" /><font
						class="warning">*</font>:</td>
					<td class="label2" width="25%"><html:text
							styleClass="validate[condRequired[pickupAddBox]] fieldInput2"
							property="pAttention1" size="15" styleId="pAttention1" /></td>
				</tr>
				<tr>
					<td class="label2"><mtag:message key="WEB.AddressLine1" /><font
						class="warning">*</font>:</td>
					<td class="label2"><html:text
							styleClass="validate[condRequired[pickupAddBox]] fieldInput2"
							property="pAddress" styleId="pAddress" size="28" /></td>
					<td class="label2"><mtag:message key="WEB.AddressLine2" />:</td>
					<td class="label2"><html:text styleClass="fieldInput2"
							property="pAddress2" styleId="pAddress2" size="28" /></td>
				</tr>
				<tr>
					<td class="label2"><mtag:message key="WEB.City" /><font
						class="warning">*</font>:</td>
					<td class="label2"><html:text
							styleClass="validate[condRequired[pickupAddBox]] fieldInput2"
							property="pCity" size="15" styleId="pCity" /></td>
					<td class="label2"><mtag:message key="WEB.StateProvince" />:</td>
					<td class="label2"><html:text styleClass="fieldInput2"
							property="pState" styleId="pState" /></td>
				</tr>
				<tr>
					<td class="label2"><mtag:message key="WEB.Country" /><font
						class="warning">*</font>:</td>
					<td class="label2"><html:select
							styleClass="validate[condRequired[pickupAddBox]] fieldInput2"
							property="pCountry" styleId="pCountry"
							onchange="checkCountry(this.value);" disabled="true">
							<mtag:multiLangOptionsCollection property="countryList"
								keyPrefix="AREA" />
						</html:select></td>
					<td class="label2"><mtag:message key="WEB.Zip" /><font
						class="warning">*</font>:</td>
					<td class="label2"><html:text
							styleClass="validate[condRequired[pickupAddBox] maxSize[9]]  fieldInput2"
							property="pZip" size="10" maxlength="9" styleId="pZip" /></td>
	
				</tr>
				<tr>
					<td class="label2"><mtag:message key="WEB.Phone" /><font
						class="warning">*</font>:</td>
					<td class="label2"><html:text
							styleClass="validate[condRequired[pickupAddBox]] fieldInput2"
							property="pPhone" styleId="pPhone" size="20" /></td>
					<%-- <td class="label2"><mtag:message key="WEB.Mobile" /><font class="warning">*</font>:</td>
						<td class="label2"><html:text styleClass="validate[required,maxSize[15]] fieldInput2" property="pMobile" size="15" maxlength="15" styleId="pMobile" /></td> --%>
					<td class="label2"><mtag:message key="WEB.Email" /><font
						class="warning">*</font>:</td>
					<td class="label2"><html:text
							styleClass="validate[condRequired[pickupAddBox]] fieldInput2"
							property="pEmail" size="25" styleId="pEmail" /></td>
				</tr>
			</tbody>
			</table>
			<!-- end -->
			<table border="1"
			style="border-spacing: 0px; width: 100%; margin-right: auto; margin-left: auto;">
			<tr>
				<td width="15%" align=right><span class="warning">* </span>
					Getac <mtag:message key="WEB.Model" />:</td>
				<td align=left><html:select property="model" styleId="model"
						styleClass="validate[required]" onchange="modelOrSymptomChange()">
						<html:optionsCollection property="modelList" />
					</html:select></td>
				<td width="15%" align=right>Getac <mtag:message key="WEB.PN" />#:
				</td>
				<td align=left><html:text styleClass="fieldinput2"
						property="partnumber" styleId="partnumber" size="20"
						maxlength="20" /></td>
			</tr>
			<tr>
				<td width="15%" align=right>Getac <mtag:message
						key="WEB.Invoice" /> #:
				</td>
				<td align=left><html:text styleClass="fieldinput2"
						property="invoice" styleId="invoice" size="20" maxlength="50" /></td>
				<c:if test="${M3347ActionForm.rmaType=='AES'}">
					<td width="15%" align=right><span class="warning">* </span>
					<mtag:message key="WEB.SwapDeliveryTimeSlot" /> :</td>

					<td align=left><html:text property="appointedLeg1DeliveryDate"
							styleClass="validate[required] fieldinput2"
							style="width: 100px!important;"
							styleId="appointedLeg1DeliveryDate" size="10" maxlength="10"
							readonly="true" /> <a href="#"
						onclick="showCalendar('appointedLeg1DeliveryDate', '%d-%m-%Y', null, true);  return false;"><img
							width="19" height="19" border="0" src="${ctx}/images/date.gif"></a>
						<html:select property="appointedLeg1DeliveryTime"
							styleId="appointedLeg1DeliveryTime">
							<html:optionsCollection property="appointedDeliveryTimeList" />
						</html:select></td>
				</c:if>
			</tr>
			<tr>
				<td width="15%" align=right><mtag:message
						key="WEB.CustomerReferNo" /> #:</td>
				<td align=left><html:text styleClass="fieldinput2"
						property="tracking_number" styleId="tracking_number" size="20"
						maxlength="20" /></td>
				<td width="15%" align=right><mtag:message key="WEB.CustomerSN" />
					#:</td>
				<td align=left><html:text styleClass="fieldinput2"
						property="customerSN" styleId="customerSN" size="20"
						maxlength="20" /></td>
			</tr>
			<tr>
				<td width="15%" align=right><span class="warning">* </span> <mtag:message
						key="WEB.Symptom" />:</td>
				<td align=left colspan="3"><html:select property="symptom"
						styleId="symptom" styleClass="validate[required]"
						onchange="modelOrSymptomChange()">
						<mtag:multiLangOptionsCollection property="symptomList"
							keyPrefix="SELECT.RMA_SYMPTOM" />
					</html:select></td>
			</tr>

			<!-- Crom update add id="flag" -->
			<tr id="flag">
				<td width="15%" align=right><mtag:message key="WEB.ProbDesc" />:</td>
				<td align=left colspan="3"><html:textarea 
						property="description" styleId="description" cols="70" rows="4"
						styleClass="validate[maxSize[500]]" ></html:textarea></td>
			</tr>
			<tr>
				<td width="15%" align=right colspan="2" id="reimageTd"><span
					class="warning">* </span> <b><mtag:message key="WEB.ReImage" /></b>
					<a href="javascript:void(0);"
					onclick="jQuery(document).find('#howtopopup, #shade').fadeIn('slow');">
						<img src="${ctx}/images/QA.png" width="24" />
				</a></td>

				<td align=left colspan="2"><html:radio property="reImage"
						value="1" styleClass="validate[required]">
						<mtag:message key="WEB.YES" />
					</html:radio> <html:radio property="reImage" value="0"
						styleClass="validate[required]">
						<mtag:message key="WEB.NO" />
					</html:radio></td>
			</tr>
			<tr>
				<td width="15%" align=right><mtag:message key="WEB.WinLogin" />:</td>
				<td align=left><html:text styleClass="fieldinput2"
						property="windowsLoginId" styleId="windowsLoginId" value=""
						size="20" maxlength="50" /></td>
				<td width="15%" align=right><mtag:message key="WEB.WinPassword" />:</td>
				<td align=left><html:password styleClass="fieldinput2"
						property="windowsLoginPw" styleId="windowsLoginPw" value=""
						size="20" maxlength="50" /></td>
			</tr>
			<tr>
				<td align=left colspan="4"><mtag:message key="WEB.RMATIP1" />
				</td>
			</tr>

			<!--config-->
			<tr>
				<td width="100%" align=left colspan="4" bgcolor=#CC6600><font
					color=#FFFFFF><mtag:message key="WEB.RMASentBack" />:</font></td>
			</tr>
			<tr>
				<td width="100%" align=left colspan="4"><c:if
						test="${not empty M3347ActionForm.listAccessory}">
						<c:forEach items="${M3347ActionForm.listAccessory}" var="item"
							varStatus="itemIndex">
							<input type="checkbox" name="item" id="ITEM${itemIndex.index}"
								value="${item.SELECT_ID}" />
									${item.SELECT_NAME}
							</c:forEach>
					</c:if> <br> <mtag:message key="WEB.OtherItems" />:<input
					type='text' id="itemOther" name="itemOther" size="60"
					maxlength="100"></td>
			</tr>

			<tr bgcolor="E4E4E4" valign=middle>
				<td width="100%" colspan=4 align=left><b><span
						class="warning"><mtag:message key="WEB.Step3" />:</span>&nbsp;<mtag:message
							key="WEB.Terms" /></b></td>
			</tr>
			<tr>
				<td colspan="4"><input type="checkbox" name="war_agree"
					id="war_agree" onclick="checkWar_agree(this.checked);"><font
					size=3><b><mtag:message key="WEB.Acknowledge" />:</b></font> <br>
					&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<font size=3><b>1. <mtag:message
								key="WEB.RMATip2" />
					</b></font> <br> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<font size=3><b>2.<mtag:message
								key="WEB.RMATip3" />
					</b></font> <br></td>
			</tr>
			<tr>
				<td width="100%" align=left colspan="4"><mtag:message
						key="WEB.RMATip4" /></td>
			</tr>
			<tr bgcolor="E4E4E4">
				<td width="100%" align=left colspan="4"><span class="warning">
						<mtag:message key="WEB.RMATip5" />
				</span></td>
			</tr>
		</table>
		<br>
		<div align="center">
			<b><span class="warning"><mtag:message key="WEB.Step4" />:</span>&nbsp;<mtag:message
					key="WEB.Submit" /></b> <br> <input type="hidden" name="sub"
				id="sub" value="APPLY" /> <input type="hidden"
				name="isAESConfirmed" id="isAESConfirmed" />
			<html:hidden property="rmaType" styleId="rmaType" />
			<html:hidden property="shipto_sys_id" styleId="shipto_sys_id"
				value="" />
			<!-- Crom.lai add -->
			<html:hidden property="pickup_address_sys_id"
				styleId="pickup_address_sys_id" value="" />
			<html:hidden property="isSelectedCarService"
				styleId="isSelectedCarService" value="" />
			<html:hidden property="pickupFlag" styleId="pickupFlag" />
			<input class="buttonleg" type="submit" size="20"
				value="<mtag:message key='WEB.Apply'/>" name="btnApplyRMA"
				id="btnApplyRMA" disabled />
		</div>
		<script type="text/javascript">
			jQuery(document).ready(
					function() {
						$('#description').prop('maxlength',500);
						// binds form submission and fields to the validation engine
						jQuery("#M3347ActionForm").validationEngine();
						//add trigger when validation succeed: disable all buttons
						$("#M3347ActionForm").bind(
								"jqv.form.result",
								function(event, errorFound) {
									if (!errorFound) {
										if ($('#isUrgent_c').prop('checked'))
											$('#isUrgent').val("1");
										else
											$('#isUrgent').val("");
										enableAllFormlets();
										disableAllButtons();
										if ($('#symptomPic').is(":visible")) {
											$('#M3347ActionForm').attr(
													'enctype',
													'multipart/form-data');
										} else {
											$('#symptomPic').remove();
										}
									}
									;
								});

						jQuery(document).find('#howtopopup, #shade').fadeIn(
								'slow');
					});
			//triggered when RMA Group Selectbox is changed (System,MB,KC)
			function groupChange() {
				//capable for firefox
				if (document.forms[0].rma_group.value == "1") {
					//system
					document.getElementById("ITEM" + 0).checked = true;
					document.getElementById("ITEM" + 3).checked = false;
				} else if (document.forms[0].rma_group.value == "3") {
					//MB
					document.getElementById("ITEM" + 3).checked = true;
					document.getElementById("ITEM" + 0).checked = false;

				} else {
					//other
					document.getElementById("ITEM" + 3).checked = false;
					document.getElementById("ITEM" + 0).checked = false;

				}

			}
			//trigged when category selectbox changed
			function categoryChange() {

				if (document.forms[0].category.value == "R00001") {
					//enable ac adapter
					$('input[name="item"]').prop('checked', false);
					$('input[name="item"][value="ada"]').prop('checked', true);
				} else if (document.forms[0].category.value == "R00003") {
					//enable battery
					$('input[name="item"]').prop('checked', false);
					$('input[name="item"][value="battery"]').prop('checked',
							true);
				}
			}
			//trigged when Acknowledge checkbox is changed
			function checkWar_agree(isChecked) {
				if (($('#isAESConfirmed').val() == "YES" || $('#rmaType').val() != "AES")
						&& isChecked == true)
					$('#btnApplyRMA').prop('disabled', false);
				else
					$('#btnApplyRMA').prop('disabled', true);
			}

			//trigged when country select box is changed
			function checkCountry(value) {

				if (value == "USA") {
					//		alert("test 1!" + document.forms[0].state1.value);
					document.getElementById("state").style.display = "none";
					document.getElementById("state1").style.display = "";
					document.forms[0].state.value = document.forms[0].state1.value;
				} else {
					//		alert("test 2 !");
					document.getElementById("state1").style.display = "none";
					document.getElementById("state").style.display = "";
				}
			}

			function state1OnChange() {
				document.forms[0].state.value = document.forms[0].state1.value;
			}

			//trigged when RMA Group is changed, or onload
			function getCategory() {
				var sLang = '${TAG_LANG}';
				var param = {
					method : "getCategoryList",
					buSite : document.all.userCategory.value,
					rmaGroup : document.all.rma_group.value,
					lang : sLang
				};
				callJQueryAjax("commonAjaxAction.do", param, setCategoryList,
						"Fail to Get Category!");

			}
			function setCategoryList(vResult) {
				if (!vResult.success)
					return;
				vResult = vResult.data;

				var oTarget = document.all.category;
				var iPtr;
				for (iPtr = oTarget.options.length - 1; iPtr >= 0; iPtr--)
					oTarget.remove(iPtr);
				if (vResult == null) {
					alert('<mtag:message key="WEB.CategoryFail"/>');
					return false;
				} else {
					for (iPtr = 0; iPtr < vResult.length; iPtr++) {
						var newOption = document.createElement('option');
						newOption.value = vResult[iPtr].PM_PART_CATEGORY_SYS_ID;
						newOption.text = vResult[iPtr].PM_PART_CATEGORY_NAME;
						document.all.category.options[iPtr] = newOption;
					}
				}
			}

			//trigged when product type is changed (Rugged or commercial)
			function loadModelList(productType) {
				productType = new String(productType);
				productType = productType.toUpperCase();

				var param = {
					method : "getModelList",
					categoryId : productType
				};
				callJQueryAjax("commonAjaxAction.do", param, setModelList,
						"Fail to Get Model List!");
			}

			function getDockingModelList(productType) {
				if (productType == 'pc00000049')
					loadModelList(productType);
				else
					loadModelList(document.all.userCategory.value);
			}

			function setModelList(vResult) {
				if (!vResult.success)
					return;
				vResult = vResult.data;
				$('#model').empty();
				if (!vResult) {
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
			//when address selectbox is changed, show address detail by ajax
			function getAddressInfo(shippaddressid) {
				if ($('#shipAddressCheckBox').prop('checked') == false) {
					shippaddressid = new String(shippaddressid).toUpperCase();
					var param = {
						method : "getAddress",
						addressId : shippaddressid
					};
					callJQueryAjax("commonAjaxAction.do", param,
							callBackAddress, "Fail to Get Address Detail!");
				}
			}

			function callBackAddress(vRet) {
				if (!vRet.success)
					return;
				vRet = vRet.data;
				if (vRet) {
					document.all.companyName.value = vRet.ORG_ENG_NAME;
					document.all.email.value = vRet.E_MAIL;
					document.all.country.value = vRet.COUNTRY;

					document.all.phone.value = vRet.TELEPHONE;
					document.all.city.value = vRet.CITY;
					document.all.state.value = vRet.STATE;
					document.all.state1.value = vRet.STATE;
					document.all.zip.value = vRet.POSTCODE;
					//document.all.fax.value = vRet.FAX;
					document.all.address.value = vRet.ADDRL1;
					document.all.address2.value = vRet.ADDRL2;
					document.all.attention1.value = vRet.CONTACT_FIRNAME;

					checkCountry(document.all.country.value);
				}
			}

			function searchModelInfo() {
				var sn = $('#serialnumber').val().toUpperCase().trim();
				if (sn != "") {

					sn = new String(sn).toUpperCase();
					var param = {
						method : "getUnitInfoBySn",
						sn : sn
					};
					callJQueryAjax("commonAjaxAction.do", param,
							callbackModelInfo, "Fail to Get Unit Info by Sn!");

					if ($('#rmaType').val() == 'AES') {
						//check AES 
						param = {
							method : "checkAdvancedExchangeSevice",
							sn : sn
						};
						callJQueryAjax("commonAjaxAction.do", param,
								callbackAESService,
								"Fail to check Advance Exchange Warranty!");
					}

				} else {
					//clear AES flag
					$('#isAESConfirmed').val("NO");
					$('#showAESWording').html("");//clear wording
					//refresh btnApplyRMA button
					checkWar_agree($('#war_agree').prop('checked'));
				}
				//Crom.lai add 2018/1/24
				pickupCountry = $('#country').val();
				param = {
					sub : "checkCAR",
					country : pickupCountry,
					serialnumber : sn
				};
				callJQueryAjax("M3347Action.do", param, callbackForCarService);
				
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

			//Crom.lai add 2018/1/24 09:25
			function callbackForCarService(strIsYes) {

				if (strIsYes.success) {
					document.getElementById("isSelectedCarService").value = "YES";
					document.getElementById("showCARWording").innerHTML = "<b><font color='green'>CAR Service is confirmed for this SN.</font></b>";
					$("#pickupAddBoxTr").show();//.attr("style", "display:block;");
					$("#pickupAddTr").show();//.attr("style", "display:none;");
					$("#pickupAddBox").prop('checked',false);
					$('#pCompanyName').val($('#companyName').val());
					$('#pAttention1').val($('#attention1').val());
					$('#pAddress').val($('#address').val());
					$('#pAddress2').val($('#address2').val());
					$('#pCity').val($('#city').val());
					$('#pState').val($('#state').val());
					$('#pCountry').val($('#country').val());
					$('#pZip').val($('#zip').val());
					$('#pPhone').val($('#phone').val());
					$('#pEmail').val($('#email').val());
					$('#pickup_address_sys_id').val($('#shipping_address').val());
				} else {
					$('#showCARWording').empty();
					//alert("CAR Service is not confirmed for this SN.");
					$("#pickupAddBoxTr").hide();//.attr("style", "display:none;");
					document.getElementById("isSelectedCarService").value = "";
					$("#pickupAddTr").hide();//.attr("style", "display:none;");
				}

			}
			
			//Crom.lai add 2018/1/26 09:40
			/*function hidePickAddress(){
				$("#pickupAddBoxTr").attr("style", "display:none;");
				$("#pickupAddTr").attr("style", "display:none;");
				$("#pickupAddBox").each(function(){
					if(this.checked){
						this.checked=false;
					}
				});
			}
			*/

			function callbackModelInfo(vRet) {
				if (!vRet.success)
					return;
				vRet = vRet.data;
				if (vRet != null) {
					document.all.partnumber.value = vRet.COM_PART_ID;
					document.all.warranty.value = vRet.WARRANTY;
					if (vRet.COM_MODEL_ID != "") {
						document.all.model.value = vRet.COM_MODEL_ID;
					}
				}
			}
			function callbackAESService(vRet) {
				if (!vRet.success)
					return;
				var strIsYes = vRet.data;

				if (strIsYes != null && "AES" == strIsYes) {
					$('#isAESConfirmed').val("YES");
					$('#showAESWording')
							.html(
									"<b><font color='green'>Advance Exchange Service is confirmed for this SN.</font></b>");

				} else if (strIsYes != null && "LUS" == strIsYes) {
					$('#isAESConfirmed').val("YES");
					$('#showAESWording')
							.html(
									"<b><font color='green'>Loan Unit Swap Service is confirmed for this SN.</font></b>");

				} else {
					$('#isAESConfirmed').val("NO");
					$('#showAESWording')
							.html(
									"<b><span class='warning'>Neither Advance Exchange Service nor Loan Unit Swap Service is confirmed for this SN.</span></b>");
					alert("AES Service is not confirmed for this SN.");
				}
				//refresh btnApplyRMA button
				checkWar_agree($('#war_agree').prop('checked'));
			}

			//when shipping address checkbox is changed
			function shipAddressCheckBoxChanged() {
				var compulsoryAddressIds = "#address,#country,#city,#zip,#phone,#attention1,#email";
				if (document.all.shipAddressCheckBox.checked == false) {
					//disable all textboxes with table shipAddressTable
					$('#shipAddressTable input').prop('disabled', true);
					//disable selectbox country
					$('#country').prop('disabled', true);
					//enable shipping address selectbox
					$('#shipping_address').prop('disabled', false);
					document.all.shipto_sys_id.value = document.all.shipping_address.value;

					//remove validation of address fields
					$(compulsoryAddressIds).removeClass("validate[required]");
					$('#M3347ActionForm').validationEngine('hide');
				} else {

					document.all.shipto_sys_id.value = "";
					//enable all textboxes with table shipAddressTable
					$('#shipAddressTable input').prop('disabled', false);
					//enable selectbox country
					$('#country').prop('disabled', false);
					//disable shipping address selectbox
					$('#shipping_address').prop('disabled', true);
					//add validation of address fields
					$(compulsoryAddressIds).addClass("validate[required]");
				}
			}

			function checkradio() {
				$('input[name="reImage"]').prop('checked', false);
			}

			function enableAllFormlets() {
				//enable all text boxes if they are disabled
				var aTextBoxes = $('INPUT[type=text],SELECT');
				var iPtr;
				for (iPtr = 0; iPtr < aTextBoxes.length; iPtr++) {
					aTextBoxes[iPtr].disabled = false;
				}
			}

			//crom 2017/10/25 09:40
			//Triggered when a model(EX80) or symptom(damage(scratch)/cracked(damage)) changes
			function modelOrSymptomChange() {
				if ($('select[name="model"]  option:selected').text() == "EX80"
						&& ($('select[name="symptom"]').val() == "SM024" || $(
								'select[name="symptom"]').val() == "SM104")) {
					//htmlContent = '<span style="color:red">Warranty service does not extend to cosmetic wear & tear or damage, such as scratches to the EX80’s</span>'
					//showPopup('newWindow',htmlContent);
					jQuery(document).find('#popupWinID, #shade').fadeIn('slow');
					//check uploadPicNode is exists
					if ($('#uploadPicNode').length > 0) {
						console.log("Node already exists");
					} else {
						//<input type="file" name="symptomPic" id="symptomPic class="validate[required]">
						var symptomPicNode = $('<tr id="uploadPicNode"><td width="15%" align="right"><font face="Arial" size=2 color=#FF0000>* </font><font face="Arial" size=2>EX80 Cosmetic Picture:</font></td ali><td colspan="3"><input type="file" name="symptomPic" id="symptomPic" class="validate[required]"></td></tr>');
						$('#flag').after(symptomPicNode);
					}
				} else {
					//If the selected model is not EX80 or symptom is not (damage(scratch)/cracked(damage))
					//remove the node(uploadPicNode)
					$('#uploadPicNode').remove();
				}
			}

			//Crom add 2018/1/24 10:40 
			function checkAddrBox(addrBoxId, isPickupAddr) {
				var addrPrefix = isPickupAddr ? 'p' : '';
				var isChecked = $('#' + addrBoxId).prop('checked');
				if (!isChecked)
					$('#' + addrBoxId).val('');//clear checkbox value to disable conditional validation
				var isDisabled = !isChecked;//if checked, then enabled

		 
				if (addrPrefix != '') {
					//enable/disable pickup address textbox and selectbox
					$('#pickupAddTr input').prop('disabled', isDisabled);
					$('#pickupAddTr select').prop('disabled', isDisabled);
					
					$('#pickup_address').prop('disabled', !isDisabled);
					if (isDisabled) {
						$('#pickup_address_sys_id').val($('#shipping_address').val());
						//$("#pickupAddTr").attr("style", "display:none;");
						$("#pickupFlag").val("");
					} else {
						$('#pickup_address_sys_id').val("");//clear address id
						//$("#pickupAddTr").attr("style", "display:block;");
						$("#pickupFlag").val("Y");
					}

				}else{
					//enable/disable ship address textbox and selectbox
					$('#shipAddressTable input').prop('disabled', isDisabled);
					$('#shipAddressTable select').prop('disabled', isDisabled);
					
				}

			}
			
			//Crom add 2018/1/25 09:48 Start
			/*function getAddressItemId(addrPrefix, addrId) {
				if (addrPrefix == '')
					return '#' + addrId;
				return '#' + addrPrefix + addrId.charAt(0).toUpperCase()
						+ addrId.slice(1);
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
			
			function getpAddressInfo(addressid, isPickup) {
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

			} */
			//Crom add end
			//end lhy
		</script>
	</html:form>

	<!--popup-->
	<div class="popup_shadow" id="shade" style="display: none;"></div>

	<div class="popup" id="howtopopup" style="display: none;">
		<div class="need_account_text">
			<mtag:message key="WEB.ReImageTip" />
			<div>
				<br> <span class="warning"><mtag:message
						key="WEB.ReImageTip.Confirm" /></span>
				<button type="button"
					onclick="javascript:$('#howtopopup, #shade').fadeOut('fast');"
					class="minibuttonleg">
					<mtag:message key="WEB.OK" />
				</button>
			</div>
		</div>
	</div>

	<div class="popup" id="popupWinID" style="display: none;">
		<div>
			<div align="center">
				<br>
				<div style="color: red">Warning:</div>
				<br>
				<ul style="text-align: left; list-style: square;">
					<li>Suggest customers to backup / delete device data before
						sending to Getac. Please refer to the download link below to get
						erase tool and user guide: <a
						href="http://en.getac.com/inc/filereader.aspx?fileid=108677&cateid=100211">http://en.getac.com/inc/filereader.aspx?fileid=108677&amp;cateid=100211</a>
					<li>Warranty does not apply to cosmetic wear; tear and damage,
						including but not limited to scratches.
					<li>Battery Service Request: Getac service center will test
						your battery to see if it retains less than 50 percent (Getac
						utility detection) of its original capacity. Getac service center
						will test your batteries. Batteries which retaining capacity is
						above 50 percent of original capacity will not be replaced and
						will cause related fee to users
				</ul>
				<br> <br>
				<button type="button"
					onclick="javascript:$('#popupWinID, #shade').fadeOut('fast');"
					class="minibuttonleg">
					<mtag:message key="WEB.OK" />
				</button>
			</div>
		</div>
	</div>

	<%@ include file="/Header/cssBodyFooter.inc"%>



</body>
</html>
