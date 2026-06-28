<%@ include file="/Header/TagHeader.jsp"%>
<%
	/**
	 * <p>Title:M3347 Register DOA/Upgrade</p>
	 * <p>Description: M3347 Register DOA/Upgrade</p>
	 * <p>Copyright: Copyright (c) 2015-11-26</p>
	 * <p>Company: Getac </p>
	 *
	 * @author Lianfei
	 * @version 1.0
	 */
%>
<html>
<head>
<title>M3347 Register DOA/Upgrade</title>
<%@ include file="/Header/StyleJSHeader.jsp"%>
<%@ include file="/Header/CalendarHeader.jsp"%>
<%@ include file="/Header/JQueryValidationHeader.jsp"%>
<style type="text/css">
td {
    vertical-align: middle;
}
</style>

<script type="text/javascript">
	jQuery(document).ready(
			function() {
				// binds form submission and fields to the validation engine
				jQuery("#M3347ActionForm").validationEngine();
				//add trigger when validation succeed: disable all buttons
				$("#M3347ActionForm").bind("jqv.form.result",
						function(event, errorFound) {
							if (!errorFound) {
								enableAllFormlets();
								disableAllButtons();
							}
							;
						});
			});
	//trigged when Acknowledge checkbox is changed
	function checkWar_agree(isChecked) {
		$('#btnApplyRMA').prop('disabled', !isChecked);
	}




	function getAddressInfo(shippaddressid) {
		if ($('#shipAddressCheckBox').prop('checked') == false) {
			shippaddressid = new String(shippaddressid).toUpperCase();	
			var param = {
					method : "getAddress",
					addressId: shippaddressid
				};		
			callJQueryAjax("commonAjaxAction.do", param, callBackAddress, "Fail to Get Address Detail!" );
			
		}

	}

	function callBackAddress(vRet) {
		if (vRet.success) {
			$('#companyName').val( vRet.data.ORG_ENG_NAME);
			$('#email').val( vRet.data.E_MAIL);
			$('#country').val( vRet.data.COUNTRY);

			$('#phone').val( vRet.data.TELEPHONE);
			$('#city').val( vRet.data.CITY);
			$('#state').val( vRet.data.STATE);
			$('#zip').val( vRet.data.POSTCODE);
			$('#fax').val( vRet.data.FAX);
			$('#address').val( vRet.data.ADDRL1);
			$('#address2').val( vRet.data.ADDRL2);
			$('#attention1').val( vRet.data.CONTACT_FIRNAME);
		}
	}

	function searchModelInfo(sn) {
		if (sn) {
			sn = new String(sn).toUpperCase();
			var param = {
					method : "getUnitInfoBySn",
					sn: sn
				};		
			callJQueryAjax("commonAjaxAction.do", param, callbackModelInfo, "Fail to Get Unit Info by Sn!" );

		} else {
			//refresh btnApplyRMA button
			checkWar_agree($('#war_agree').prop('checked'));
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

	function callbackModelInfo(vRet) {
		if (vRet.success) {
			$('#partnumber').val( vRet.data.COM_PART_ID);
			if (vRet.data.COM_MODEL_ID != "") {
				$('#model').val( vRet.data.COM_MODEL_ID);
			}
		}
	}

	//when shipping address checkbox is changed
	function shipAddressCheckBoxChanged() {
		var compulsoryAddressIds = "#address,#country,#city,#zip,#phone,#attention1,#email";
		if ($('#shipAddressCheckBox').prop('checked')  == false) {
			//disable all textboxes with table shipAddressTable
			$('#shipAddressTable input').prop('disabled', true);
			//disable selectbox country
			$('#country').prop('disabled', true);
			//enable shipping address selectbox
			$('#shipping_address').prop('disabled', false);
			$('#shipto_sys_id').val( $('#shipping_address').val());

			//remove validation of address fields
			$(compulsoryAddressIds).removeClass("validate[required]");
			$('#M3347ActionForm').validationEngine('hide');
		} else {

			$('#shipto_sys_id').val( "");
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

	function enableAllFormlets() {
		//enable all text boxes if they are disabled
		var aTextBoxes = $('INPUT[type=text],SELECT');
		var iPtr;
		for (iPtr = 0; iPtr < aTextBoxes.length; iPtr++) {
			aTextBoxes[iPtr].disabled = false;
		}
	}

</Script>

</head>
<body bgcolor="#FFFFFF" onload="getAddressInfo($('#shipping_address').val());shipAddressCheckBoxChanged();">
	<!-- page header -->
	<%@ include file="/Header/cssBodyHeader.inc"%>
	<html:form styleId="M3347ActionForm" action="/M3347Action.do" method="POST">
		<table style="width: 100%;" class="normal" border="1">
			<caption>
				<strong> <mtag:message key="WEB.RegisterDOAUpgrade" /> </strong>
			</caption>
			<tr bgcolor="E4E4E4" valign=middle>
				<td width="100%" colspan=4 align="left"><b><mtag:message key="WEB.ShippingAddress" />:</b> <mtag:message key="WEB.ChangeShiptoAddress" /> <input type="checkbox" name="shipAddressCheckBox"
					id="shipAddressCheckBox" onclick="shipAddressCheckBoxChanged()"></td>
			</tr>
			<tbody id="shipAddressTable">
				<tr>
					<td class="label2" width="15%"><mtag:message key="WEB.Location" />:</td>
					<td width="25%"> <html:select styleClass="fieldinput2" property="shipping_address" styleId="shipping_address"
								onchange="getAddressInfo(this.value);">
								<html:optionsCollection property="shipaddressList" />
							</html:select> </td>
					<td class="label2" width="15%"><mtag:message key="WEB.CustomerName" />:</td>
					<td class="label2" width="25%"><html:text styleClass="fieldinput2" property="companyName" styleId="companyName" /></td>
				</tr>
				<tr>
					<td class="label2" width="15%"><mtag:message key="WEB.AddressLine1" /><span class="warning">*</span>:</td>
					<td class="label2" width="25%"><html:text styleClass="  fieldinput2" property="address" styleId="address" size="28" /></td>
					<td class="label2" width="15%"><mtag:message key="WEB.AddressLine2" />:</td>
					<td class="label2" width="25%"><html:text styleClass="fieldinput2" property="address2" styleId="address2" size="28" /></td>
				</tr>
				<tr>
					<td class="label2" width="15%"><mtag:message key="WEB.City" /><span class="warning">*</span>:</td>
					<td class="label2" width="25%"><html:text styleClass=" fieldinput2" property="city" size="15" styleId="city" /></td>
					<td class="label2" width="15%"><mtag:message key="WEB.StateProvince" />:</td>
					<td width="25%">  <html:text styleClass=" fieldinput2" property="state" styleId="state" /></td>
				</tr>
				<tr>
					<td class="label2" width="15%"><mtag:message key="WEB.Country" /><span class="warning">*</span>:</td>
					<td class="label2" width="25%"><html:select styleClass=" fieldinput2" property="country" styleId="country" >
							<mtag:multiLangOptionsCollection property="countryList" keyPrefix="AREA" />
						</html:select></td>
					<td class="label2" width="15%"><mtag:message key="WEB.Zip" /><span class="warning">*</span>:</td>
					<td class="label2" width="25%"><html:text styleClass=" fieldinput2" property="zip" size="10" maxlength="9" styleId="zip" /></td>

				</tr>
				<tr>
					<td class="label2" width="15%"><mtag:message key="WEB.Phone" /><span class="warning">*</span>:</td>
					<td class="label2" width="25%"><html:text styleClass=" fieldinput2" property="phone" styleId="phone" size="20" /></td>
					<td class="label2" width="15%"><mtag:message key="WEB.Fax" />:</td>
					<td class="label2" width="25%"><html:text styleClass="fieldinput2" property="fax" size="20" styleId="fax" /></td>
				</tr>
				<tr>
					<td class="label2" width="15%"><mtag:message key="WEB.AttentionTo" /><span class="warning">*</span>:</td>
					<td class="label2" width="25%"><html:text styleClass=" fieldinput2" property="attention1" size="15" styleId="attention1" /></td>
					<td class="label2" width="15%"><mtag:message key="WEB.Email" /><span class="warning">*</span>:</td>
					<td class="label2" width="25%"><html:text styleClass=" fieldinput2" property="email" size="25" styleId="email" /></td>
				</tr>
			</tbody>
		</table>
		<hr>
		<!--show rma detail-->
		<table border="1" style="border-spacing: 0px; width: 100%; margin-right: auto; margin-left: auto;" id="RMADetails">
			 
			<tr bgcolor="E4E4E4" valign=middle>
				<td width="50%" colspan=4 align=left><b>  Getac <mtag:message	key="WEB.ProductInformation" />					</b></td>
			</tr>
			<tr>
				<td width="15%" align=right><span class="warning">*</span> Getac <mtag:message key="WEB.SN" />#: </td>
				<td align=left>  <html:text styleClass="validate[required],fieldinput2" property="serialnumber" styleId="serialnumber" size="20" maxlength="50"
							onchange="searchModelInfo(this.value)" />
				  <label id="showAESWording"></label> <br /> <span class="warning"><mtag:message key="WEB.MustFillIn" /></span></td>
				<td align=right> <span class="warning">*</span>DOA/Upgrade?: </td>
				<td align=left>
						<html:radio property="warranty" styleId="warranty0" styleClass="validate[required] radio" value="0"> DOA </html:radio> 
						<html:radio property="warranty" styleId="warranty1" styleClass="validate[required] radio" value="1"> Upgrade</html:radio>     
				</td>
			</tr>
			<tr>
				<td width="15%" align=right><span class="warning">* </span> Getac <mtag:message key="WEB.Model" />:
				 </td>
				<td align=left>  <html:select property="model" styleId="model" styleClass="validate[required]">
							<html:optionsCollection property="modelList" />
						</html:select> </td>
				<td width="15%" align=right>Getac <mtag:message key="WEB.PN" />#:
				</td>
				<td align=left>  <html:text styleClass="fieldinput2" property="partnumber" styleId="partnumber" size="20" maxlength="20" />
				 </td>
			</tr>

			<tr>
				<td width="15%" align=right>Getac <mtag:message key="WEB.Invoice" /> #:</td>
				<td align=left> <html:text styleClass="fieldinput2" property="invoice" styleId="invoice" size="20" maxlength="50" /></td>
				<td width="15%" align=right><mtag:message key="WEB.CustomerReferNo" /> #:</td>
				<td align=left> <html:text styleClass="fieldinput2" property="tracking_number" styleId="tracking_number" size="20" maxlength="20" /></td>
			</tr>
			<tr>
				<td width="15%" align=right><span class="warning">*</span>Request Description:</td>
				<td align=left colspan="3"> <html:textarea styleClass="validate[required]" property="description" styleId="description" style="width:700px;" rows="4" onkeydown="textCounter(this.form.description,500);"></html:textarea></td>
			</tr>
			 
			<tr>
				<td width="15%" align=right><mtag:message key="WEB.WinLogin" />:</td>
				<td align=left> <html:text styleClass="fieldinput2" property="windowsLoginId" styleId="windowsLoginId" value="" size="20" maxlength="50" />
				</td>
				<td width="15%" align=right><mtag:message key="WEB.WinPassword" />:</td>
				<td align=left> <html:password styleClass="fieldinput2" property="windowsLoginPw" styleId="windowsLoginPw" value="" size="20" maxlength="50" />
				</td>
			</tr>
			<tr>
				<td align=left colspan="4"> <mtag:message key="WEB.RMATIP1" /> </td>
			</tr>

			<!--config-->
			<tr>
				<td width="100%" align=left colspan="4" bgcolor=#CC6600><font  color=#FFFFFF><mtag:message key="WEB.RMASentBack" />:</font></td>
			</tr>
			<tr>
				<td width="100%" align=left colspan="4">  
					<c:if test="${not empty M3347ActionForm.listAccessory}">
						<c:forEach items="${M3347ActionForm.listAccessory}" var="item" varStatus="itemIndex">
							<input type="checkbox" name="item" id="ITEM${itemIndex.index}" value="${item.SELECT_ID}" ${itemIndex.index==0?"checked='checked'":""}/>${item.SELECT_NAME}
						</c:forEach>
					</c:if>
				  <br/> <mtag:message key="WEB.OtherItems" />:<input type='text' id="itemOther" name="itemOther" size="60" maxlength="100"></td>
			</tr>

			<tr bgcolor="E4E4E4" valign=middle>
				<td width="100%" colspan=4 align=left><b><mtag:message key="WEB.Terms" /></b></td>
			</tr>
			<tr>
				<td colspan="4"><input type="checkbox" name="war_agree" id="war_agree" onclick="checkWar_agree(this.checked);">
				<b style="font-weight: bold;">I acknowledge below terms:</b>
					<ol><li><b style="font-weight: bold;">Getac may charge customer if reported DOA is not DOA after check.</b>
						<li><b style="font-weight: bold;">Serial number of any upgraded unit will not be changed, and it will also have the same warranty type and period as before.</b>
					</ol>
				</td>
			</tr>
			<tr>
				<td width="100%" align=left colspan="4"> <mtag:message key="WEB.RMATip4" /> </td>
			</tr>
			 
		</table>
		<br>
		<div align="center">
			<input type="hidden" name="sub" id="sub" value="APPLY" />
			<html:hidden property="rmaType" styleId="rmaType"  />
			<html:hidden property="shipto_sys_id" styleId="shipto_sys_id" value="" />
			<input class="buttonleg" type="submit" size="20" value="<mtag:message key='WEB.Apply'/>" name="btnApplyRMA" id="btnApplyRMA" disabled />
		</div>

	</html:form>


	<%@ include file="/Header/cssBodyFooter.inc"%>



</body>
</html>
