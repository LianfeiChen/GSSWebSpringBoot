<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/mitac-tag.tld" prefix="mtag"%>

<%
org.apache.struts.action.ActionMapping mapping=(org.apache.struts.action.ActionMapping)request.getAttribute("org.apache.struts.action.mapping.instance");
request.setAttribute("addressActionForm", request.getAttribute(mapping.getName()));
%>
<script type="text/javascript">
	function initAddressForm(formId, prefix){
		jQuery("#"+formId).validationEngine();
		//init input and select oldValue
		$("input[type='text'], select").each(function() {
			this.oldValue = this.value;//init old value 
		});
		var country = $('#'+prefix+'country').val();
		//if (country != 'USA' && country != 'CANADA')
		updateStateList(country, prefix);
		$('#'+prefix+'address1').attr('autocomplete', 'off');
		
        $('#'+prefix+'address1').geocomplete().bind("geocode:result", function(event, result){
			//$.log("Result: " + result.formatted_address);
	        var addrObj = new GeoAddressWidget().convertAddress(result);
	        //start to set address
	        var addrLine = addrObj.addressLine1;
	        //if(addrObj.streetNumber)
	        //	addrLine = addrObj.streetNumber +" "+ addrObj.addressLine1;
	        //if(addrLine)
	        $('#'+prefix+'address1').val(addrLine);
	        $('#'+prefix+'address2').val("");
	        $('#'+prefix+'city').val(addrObj.city);
	        if($('#'+prefix+'state').prop("tagName")=='SELECT')
	        	$('#'+prefix+'state').val(addrObj.stateCode);//for textbox
        	else
        		$('#'+prefix+'state').val(addrObj.state);//for textbox
	        //$('#'+prefix+'state  option[value="'+addrObj.stateCode+'"]').prop("selected", true);//for selectbox
	        $('#'+prefix+'province').val(addrObj.state);
	        $('#'+prefix+'postalcode').val(addrObj.postalCode);
	        if(addrObj.countryCode)
	        	$('#'+prefix+'country').val(addrObj.countryCode);
        });			
		//add trigger when validation succeed: disable all buttons
		$("#"+formId).bind("jqv.form.result", function(event, errorFound) {
			if (!errorFound) {
				disableAllButtons();
				//check if address changed
				var bChanged = false;
				$("input[type='text'], select").each(function() {
					if (this.oldValue != this.value)
						bChanged = true;
				});
				if (bChanged)
					$('#'+prefix+'shipAddressId').val('');//clear ship address id
			}
		});
		
	}
	//refresh statelist by country
	function updateStateList(country, prefix) {
		var param = {
			method : "getStateList",
			country : country
		};

		if (country != 'USA' && country != 'CANADA') {
			//show it as a textbox
			if ($('#'+prefix+'state').prop('tagName') != 'INPUT') {
				$('#'+prefix+'state').remove();
				$('#'+prefix+'divState').append(
					'<input type="text" name="state" maxlength="20"   id="state" class="form-control">');
			}
			$('#'+prefix+'lblState').text('<mtag:message key="WEB.M1110ADDMODIFYBRANCH.STATE/PROVINCE"/>');
		} else {
			//show it as a selectbox
			if ($('#'+prefix+'state').prop('tagName') != 'SELECT') {
				$('#'+prefix+'state').remove();
				$('#'+prefix+'divState').append(
					'<select name="state" id="state" class="validate[required] form-control"></select>');
			}
			$('#'+prefix+'lblState').text('<mtag:message key="WEB.M1110ADDMODIFYBRANCH.STATE/PROVINCE"/>');

			//callJQueryAjax("m3340CreateRMAAction.do", param, callBackAddress, "Fail to Validate Address Detail!" );
			jQuery.ajax({
				url : "m3340CreateRMAAction.do",
				type : "post",
				dataType : "json",
				data : param,
				timeout : 20000,
				error : function(data) {
					alert("Fail to get state/province list!");
					bRet = false;
				},
				success : function(data, status) {
					if (data.success) {
						//clear statelist
						var stateCtrl = $('#'+prefix+'state').empty();
						//add items
						var stateList = data.stateList;
						for (var iPtr = 0; iPtr < stateList.length; iPtr++) {
							stateCtrl.append("<option value='" + stateList[iPtr].value+ "'>"
								+ stateList[iPtr].label + "</option>");
						}
					}
				},
				async : false
			});
		}
	}	
</script>
 <br>
		<!-- page content -->
		<div class="container-fluid">

			<!-- .row -->
			<div class="row">
				<div class="col-sm-12">
					<div class="white-box">
						<div id="exampleValidator" class="wizard">

								<div class="wizard-content">

								 
									<div id="divMessage" class="text-danger"></div>
									<div class="col-sm-12 col-xs-12">
										<div class="form-group">
											<label class="col-sm-3"><mtag:message key="WEB.M3210CREATEPARTSORDERADDRESS.CONTACT_NAME" /></label>
											<div class="col-sm-9">
												<input type="text" name="${param.addressPrefix}contactName"  id="${param.addressPrefix}contactName" maxlength="30"
													class="validate[required] form-control" />
											</div>
										</div>
										<div class="form-group">
											<label class="col-sm-3"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.COMPANY_NAME" /></label>
											<div class="col-sm-9">
												<input type="text" name="${param.addressPrefix}companyName" id="${param.addressPrefix}companyName" maxlength="100"
													class="validate[required] form-control" />
											</div>
										</div>
										<div class="form-group">
											<label class="col-sm-3"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.COUNTRY" /></label>
											<div class="col-sm-9">
												<select name="${param.addressPrefix}country" class="validate[required] form-control" id="${param.addressPrefix}country"
													onchange="updateStateList(this.value,'${param.addressPrefix}');">
													<c:if test="${not empty addressActionForm and not empty addressActionForm.countryList}">
														<c:forEach var="item" items="${addressActionForm.countryList}">
															<option value="${item.value}">${item.label}</option>
														</c:forEach>
													</c:if>
												</select>
											</div>
										</div>
										<div class="form-group">
											<label class="col-sm-3"><mtag:message key="WEB.M3210CREATEPARTSORDERADDRESS.SHIPPING_ADDRESS_LINE_1" /></label>
											<div class="col-sm-9">
												<input type="text" name="${param.addressPrefix}address1" id="${param.addressPrefix}address1" maxlength="50"
													class="validate[required] form-control" />
											</div>
										</div>
										<div class="form-group">
											<label class="col-sm-3"><mtag:message key="WEB.M3210CREATEPARTSORDERADDRESS.SHIPPING_ADDRESS_LINE_2" /></label>
											<div class="col-sm-9">
												<input type="text" name="${param.addressPrefix}address2" id="${param.addressPrefix}address2" maxlength="50" class="form-control" />
											</div>
										</div>
										<div class="form-group">
											<label class="col-sm-3"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.CITY" /></label>
											<div class="col-sm-9">
												<input type="text" name="${param.addressPrefix}city" id="${param.addressPrefix}city" maxlength="30" class="validate[required] form-control" />
											</div>
										</div>


										<div class="form-group">
											<label id="lblState" class="col-sm-3"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.STATE/PROVINCE" /></label>
											<div id="divState" class="col-sm-9">
												<select   name="${param.addressPrefix}state" class="validate[required] form-control" id="state">
													<c:if test="${not empty addressActionForm and not empty addressActionForm.stateList}">
														<c:forEach var="item" items="${addressActionForm.stateList}">
															<option value="${item.value}">${item.label}</option>
														</c:forEach>
													</c:if>
												</select>
											</div>
										</div>
										<div class="form-group">
											<label class="col-sm-3"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.ZIP/POSTAL_CODE" /></label>
											<div class="col-sm-9">
												<input type="text" name="${param.addressPrefix}postalcode" id="${param.addressPrefix}postalcode" maxlength="10"
													class="validate[required] form-control" />
											</div>
										</div>
										<div class="form-group">
											<label class="col-sm-3"><mtag:message key="WEB.M3210CREATEPARTSORDERADDRESS.CONTACT_PHONE" /></label>
											<div class="col-sm-9">
												<input type="text" name="${param.addressPrefix}phone" id="${param.addressPrefix}phone" maxlength="14" class="validate[required] form-control" />
											</div>
										</div>
										<div class="form-group">
											<label class="col-sm-3"><mtag:message key="WEB.M3210CREATEPARTSORDERADDRESS.CONTACT_EMAIL" /></label>
											<div class="col-sm-9">
												<input type="text" name="${param.addressPrefix}email" id="${param.addressPrefix}email" maxlength="100" class="validate[required] form-control" />
											</div>
										</div>


									</div>



								</div>
						</div>

					</div>
				</div>
			</div>
			<!-- /.row -->

		</div>
		<!-- /.container-fluid -->
