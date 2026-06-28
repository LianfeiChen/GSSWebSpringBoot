<%@ include file="/Header/TagHeader.jsp"%>
<%
	/**
	 * <p>Title:m3350 Register RMA </p>
	 * <p>Description: m3350 Web RMA Apply</p>
	 * <p>Copyright: Copyright (c) 2004-9-21</p>
	 * <p>Company: </p>
	 *
	 * @author Kelvin
	 * @version 1.0
	 */
%>
<html>
<head>
<title>m3350 Register RMA</title>
<%@ include file="/Header/StyleJSHeader.jsp"%>
<%@ include file="/Header/CalendarHeader.jsp"%>
<%@ include file="/Header/JQueryValidationHeader.jsp"%>

</head>
<body bgcolor="#FFFFFF"
	onload="getAddressInfo(document.all.shipping_address.value); shipAddressCheckBoxChanged(); checkCountry(document.all.country.value); ">
	<!-- page header -->
	<%@ include file="/Header/cssBodyHeader.inc"%>
	<html:form styleId="m3350ActionForm" action="/M3350Action.do"  
		method="POST" enctype="multipart/form-data">
		<table style="width: 100%;" class="normal" border="1">
			<c:if test="${M3350ActionForm.rmaType=='AES'}">
				<caption>
					<strong> <mtag:message key="WEB.MenuItem.AESLUSRMA_TITLE" />
					</strong>
				</caption>
			</c:if>
			<tr bgcolor="E4E4E4" valign=middle>
				<td width="100%" colspan=4 align="left"><b><mtag:message key="WEB.ShippingAddress" />:</b> 
				<mtag:message key="WEB.ChangeShiptoAddress" /> 
				<input type="checkbox" name="shipAddressCheckBox" id="shipAddressCheckBox" onclick="shipAddressCheckBoxChanged()"></td>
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
							styleClass="  fieldinput2" property="address" styleId="address" size="28" /></td>
					<td class="label2" width="15%"><mtag:message
							key="WEB.AddressLine2" />:</td>
					<td class="label2" width="25%"><html:text
							styleClass="fieldinput2" property="address2" styleId="address2" size="28" /></td>
				</tr>
				<tr>
					<td class="label2" width="15%"><mtag:message key="WEB.City" /><span
						class="warning">*</span>:</td>
					<td class="label2" width="25%"><html:text
							styleClass=" fieldinput2" property="city" size="15" styleId="city" /></td>
					<td class="label2" width="15%"><mtag:message
							key="WEB.StateProvince" />:</td>
					<td width="25%"><html:select property="state1"
							styleId="state1" onchange="state1OnChange()">
							<html:optionsCollection property="stateList" />
						</html:select>
						<html:text styleClass=" fieldinput2" property="state" styleId="state" /></td>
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
					<td class="label2" width="15%"><mtag:message key="WEB.Fax" />:</td>
					<td class="label2" width="25%"><html:text
							styleClass="fieldinput2" property="fax" size="20" styleId="fax" /></td>
				</tr>
				<tr>
					<td class="label2" width="15%"><mtag:message
							key="WEB.AttentionTo" /><span class="warning">*</span>:</td>
					<td class="label2" width="25%"><html:text
							styleClass=" fieldinput2" property="attention1" size="15"
							styleId="attention1" /></td>
					<td class="label2" width="15%"><mtag:message key="WEB.Email" /><span
						class="warning">*</span>:</td>
					<td class="label2" width="25%"><html:text
							styleClass=" fieldinput2" property="email" size="25"
							styleId="email" /></td>
				</tr>
			</tbody>
		</table>
		<br>
		<tr>
			<td width="20%"><mtag:message key="WEB.RegisterRMAbyExcel" /><font
				color="red">*</font>:</td>
			<td width="80%"><html:file property="fileExcel" styleClass="validate[required]" /></td>
			<td width="20%"><input type="button"
				value="<mtag:message key="WEB.DownloadExample"/>" class="buttonleg"
				name="buttonleg" onclick="download()"></td>

		</tr>
		<hr>
		<!--show rma detail-->
		<table border="1"
			style="border-spacing: 0px; width: 100%; margin-right: auto; margin-left: auto;"
			id="RMADetails">
			<tr bgcolor="E4E4E4" valign=middle>
				<td width="100%" colspan=4 align=left>&nbsp;<mtag:message
						key="WEB.Terms" /></td>
			</tr>
			<tr>
				<td colspan="4"><input type="checkbox" name="war_agree"
					id="war_agree" onclick="checkWar_agree(this.checked);"><font
					size=3><b><mtag:message key="WEB.Acknowledge" />:</b></font> <br>
					&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<font size=3><b>1. <mtag:message
								key="WEB.RMATip2" />
					</b></font> <br> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<font size=3><b>2.<mtag:message
								key="WEB.RMATip7" />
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
			<br> <input type="hidden" name="sub" id="sub" value="APPLY" />
			<input type="hidden" name="isAESConfirmed" id="isAESConfirmed" />
			<html:hidden property="rmaType" styleId="rmaType" />

			<html:hidden property="shipto_sys_id" styleId="shipto_sys_id"
				value="" />
			<input class="buttonleg" type="submit" size="20" 
				value="<mtag:message key='WEB.Apply'/>" name="btnApplyRMA"
				id="btnApplyRMA" disabled />
		</div>
		<script type="text/javascript">
			jQuery(document).ready(
					function() {
						// binds form submission and fields to the validation engine
						jQuery("#m3350ActionForm").validationEngine();
						//add trigger when validation succeed: disable all buttons
						$("#m3350ActionForm").bind("jqv.form.result",
								function(event, errorFound) {
									if (!errorFound) {
										document.forms[0].action = "${ctx}/M3350Action.do";										
										enableAllFormlets();
										disableAllButtons();
									}
									;
								});

						jQuery(document).find('#howtopopup, #shade').fadeIn(
								'slow');
					});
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
					document.all.fax.value = vRet.FAX;
					document.all.address.value = vRet.ADDRL1;
					document.all.address2.value = vRet.ADDRL2;
					document.all.attention1.value = vRet.CONTACT_FIRNAME;

					checkCountry(document.all.country.value);
				}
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
					$('#m3350ActionForm').validationEngine('hide');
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

			function enableAllFormlets() {
				//enable all text boxes if they are disabled
				var aTextBoxes = $('INPUT[type=text],SELECT');
				var iPtr;
				for (iPtr = 0; iPtr < aTextBoxes.length; iPtr++) {
					aTextBoxes[iPtr].disabled = false;
				}
			}

			//end lhy

 
			function download() {
				document.forms[0].action = "/MSS/downloadFileAction.do?REFERENCE_ID=M3350_WEB_TEMPLATE";
				document.forms[0].submit();
				return true;
			}
		</script>
	</html:form>
	<div id='thatDiv' style="Display: none" align='center'>
		<table class="normal normalTable">
			<tr>
				<td class="label" id="wait_desc"><font size='2' color='red'>Please
						wait,report is generating</font></td>
			</tr>
		</table>
	</div>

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

	<%@ include file="/Header/cssBodyFooter.inc"%>



</body>
</html>
