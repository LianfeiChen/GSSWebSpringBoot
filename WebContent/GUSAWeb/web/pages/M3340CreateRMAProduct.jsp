
<%@ include file="/Header/TagHeader.jsp"%>
<html>
<%@ include file="/GUSAWeb/web/header/WebHead.jsp"%>

<body class="fix-sidebar">
<%@ include file="/Header/JQueryValidationHeader.jsp"%>
<script type="text/javascript">
var upgradeDiscount=+'${m3340CreateRMAForm.discount}';
//init validator
jQuery(document).ready(function() {
	jQuery("#m3340CreateRMAForm").validationEngine();
	
	//init upgrade options
	if('${m3340CreateRMAForm.funcId}'=='M3341'){
		<c:if test="${not empty m3340CreateRMAForm.upgradeOption}">
			<c:forEach items="${m3340CreateRMAForm.upgradeOption}" var="item">
			addUpgradeOption('${item}');
			</c:forEach>
		</c:if>
		}
	});
	function searchSN(form) {
		$('#method').val('layoutProduct');
		//upper and trim the serial number
		var sSn = $('#sn').val();
		$('#sn').val(new String(sSn).trim().toUpperCase());
		$('#divUnitInfo').hide();
		$('#m3340CreateRMAForm').submit();
	}

	//add an upgrade Option
	function addUpgradeOption(upgradeItem) {
		//get selected upgrade Option
		//var upgradeItem = $('#selUpgradeOption').val();
		if (!upgradeItem)
			return;

		//check duplication
		var isDup = false;
		$('table[id="tblUpgrade"] tr[data-upgrade_row]').each(function() {
			if (upgradeItem == $(this).attr('data-upgrade_row')) {
				alert("This item was already added, can't add it again!");
				isDup = true;
				return;
			}
		});
		if (isDup)
			return;
		//add a row
		var aItem = new String(upgradeItem).split('-');
		$('#trDiscount').before(
			"<tr data-upgrade_row='"+upgradeItem+"'><td></td>" + "<td>" + aItem[0] + " - " + aItem[1]
				+ "<input type='button' class='btn   btn-getac' value='<mtag:message key='WEB.BUTTON_DELETE'/>' class='deleteBtn' " + " onclick='removeUpgradeOption(\""
				+ upgradeItem + "\")'/>"
				+ " <input type='hidden' value='"+upgradeItem+"' name='upgradeOption'></td></tr>");
		//$('#upgradeOption').val(upgradeItem); //SINGLE Upgrade
		refreshTotalPrice();
	}
	function refreshTotalPrice() {
		//get currency from currency
		var totalPrice = 0;
		$('input[name="upgradeOption"]').each(function() {
			var upgradeItem = new String($(this).val());
			totalPrice += new Number(upgradeItem.split('-')[1]);
		});
		//take away the discount
		var upgradeCount = $('input[name="upgradeOption"]').length;
		if(upgradeDiscount && upgradeCount>1)
			totalPrice -= upgradeDiscount*(upgradeCount-1);
		//show discount row
		totalPrice = Math.round(totalPrice * 100) / 100;
		$('#lbTotalPrice').text(totalPrice);
		
		//show discount if multiple options chosen
		if( upgradeDiscount){
			if(upgradeCount>1 ){
				$('#labelDiscount').text(-upgradeDiscount*(upgradeCount-1))
				$('#trDiscount').show();
			}
			else{
				$('#labelDiscount').text("0");
				$('#trDiscount').hide();
			}
		}
	}
	//remove an upgrade item
	function removeUpgradeOption(upgradeItem) {
		$("tr[data-upgrade_row='" + upgradeItem + "']").remove();
		refreshTotalPrice();
	}

	function gotoProblemPage() {
		//to IW and USA RMA, go direct to FTC web site
		if ("${org_country}" == "USA" && "${m3340CreateRMAForm.warrantyId}" == "0") {
			//check if this sn pilot run serial numbers
			if('${m3340CreateRMAForm.model}'!='EX80'){
				//only NON- EX80 model goes to FTC
				location.href = "https://service.getac.us";
				return;
			}
		}
		//upper and trim the serial number
		var sSn = $('#sn').val();
		$('#sn').val(new String(sSn).trim().toUpperCase());
		//check if at least one upgrade option
		if ($('#selUpgradeOption').length > 0 && $('input[name="upgradeOption"]').length <= 0) {
			alert("Please add at least one upgrade option!");
			return;
		}

		$('#method').val('layoutProblem');
		$('#m3340CreateRMAForm').submit();
	}
</script>
	<!-- Preloader -->
	<div class="preloader">
		<div class="cssload-speeding-wheel"></div>
	</div>
	<div id="wrapper">

		<%@ include file="/GUSAWeb/web/header/WebTop.jsp"%>
		<%@ include file="/GUSAWeb/web/header/WebLeftNav.jsp"%>
		<!-- page content -->
		<div id="page-wrapper">
			<div class="container-fluid">
				<div class="row bg-title">
					<div class="col-lg-3 col-md-4 col-sm-4 col-xs-12">
						<h4 class="page-title">  
							<c:if test="${m3340CreateRMAForm.funcId!='M3341'}">
									<mtag:message key="WEB.M1801SEARCHSN.CREATE_MRA" />
							</c:if>
							<c:if test="${m3340CreateRMAForm.funcId=='M3341'}">
								<mtag:message key="WEB.TOP.CREATE_UPGRADE" />
							</c:if>
						<%-- ${m3340CreateRMAForm.funcId!='M3341'?'RMA':'Upgrade'} --%></h4>
					</div>
					<div class="col-lg-9 col-sm-8 col-md-8 col-xs-12">
						<ol class="breadcrumb">
							<li><a href="../index.html"><!--  Home --> <mtag:message key="WEB.M1110ADDMODIFYBRANCH.HOME" /></a></li>
							<li class="active"> 
								<c:if test="${m3340CreateRMAForm.funcId!='M3341'}">
									<mtag:message key="WEB.M1801SEARCHSN.CREATE_MRA" />
								</c:if>
								<c:if test="${m3340CreateRMAForm.funcId=='M3341'}">
									<mtag:message key="WEB.TOP.CREATE_UPGRADE" />
								</c:if>
							<%-- ${m3340CreateRMAForm.funcId!='M3341'?'RMA':'Upgrade'} --%></li>
						</ol>
					</div>
					<!-- /.col-lg-12 -->
				</div>
				<!-- .row -->
				<div class="row">
					<div class="col-sm-12">
						<div class="white-box">
							<div id="exampleValidator" class="wizard">
								<%@ include file="/GUSAWeb/web/pages/M3340CreateRMAInc.jsp"%>

								<form:form action="${ctx}/m3340CreateRMAAction" id="m3340CreateRMAForm" class="form-horizontal form-inline" modelAttribute="m3340CreateRMAForm" method="post"  >
									<div class="wizard-content">
										<div class="wizard-pane active" role="tabpanel">
											<div class="form-group">
												<label for="sn" class="control-label"><!-- Serial Number --> <mtag:message key="WEB.M1801SEARCHSN.SERIAL_NUMBER" /></label>
												<div class="input-group m-t-10">
													<form:input id="sn" path="sn" onchange="$('#divUnitInfo').hide();$('#docking_sn').hide();"
														class="validate[required] form-control AUTO_UPPERCASE"/> 
													<span
														class="input-group-btn">
														<button type="button" onclick="searchSN(this.form)" class="btn waves-effect waves-light btn-danger btn-custom collapseble"><!--  Search --> <mtag:message key="WEB.M1801SEARCHSN.SEARCH" /></button>
													</span>

												</div>
												<c:if test="${not empty m3340CreateRMAForm.message}">
													<div class="errorMsgTxt">${m3340CreateRMAForm.message}</div>
												</c:if>
												<c:if test="${not empty m3340CreateRMAForm.aesWarningMessage}">
													<div>${m3340CreateRMAForm.aesWarningMessage}</div>
												</c:if>
												<p>
												<span class="help-block"><a href="#" data-toggle="modal" data-target="#responsive-modal"><!--  How do
															I find my product serial number? --> <mtag:message key="WEB.M1801SEARCHSN.HOW_NUMBER" /></a> <!--a href="#">| Auto detect the product serial number.</a--></span>
												</p>
												<%@ include file="/GUSAWeb/web/header/DivFindSN.jsp"%>
												<!-- /.row -->
												<c:if test="${m3340CreateRMAForm.funcId!='M3341'}">
												<!--p>
													<span class="help-block"><mtag:message key="WEB.M3340CREATERMAPRODUCT.GDA_INTRODUCE"/></span>
												</p-->
												</c:if>

											</div>
											<c:if test="${not empty m3340CreateRMAForm.pn and empty m3340CreateRMAForm.message}">
											<div class="m-t-15 collapseblebox" id="divUnitInfo">
												<div class="well nonborder">
												<div class="table-responsive">
									<table class="table " >
									<tbody>
										<c:if test="${not m3340CreateRMAForm.specialSerialNumber}">
											<tr>
												<td><label><!--   Model Number --> <mtag:message key="WEB.M3340CREATERMAPRODUCT.MODEL_NUMBER" /></label></td>
												<td>${m3340CreateRMAForm.model}</td>
											</tr>
											<c:if test="${m3340CreateRMAForm.funcId!='M3341'}">
											<tr>
												<td><label> <!--  Manufactures Part Number --> <mtag:message key="WEB.M3340CREATERMAPRODUCT.MANUFACTURES_PART_NUMBER" /></label></td>
												<td>${m3340CreateRMAForm.pn}</td>
											</tr>
											<tr>
												<td><label><!-- Warranty Expired On --><mtag:message key="WEB.M3340CREATERRMAPROBLEM.WARRANTY_EXPIRED" /> </label></td>
												<td><fmt:formatDate type="date" value="${m3340CreateRMAForm.warrantyExpiryDate}"/></td>
											</tr>
											<tr>
												<td><label> <!--  Warranty --> <mtag:message key="WEB.WEBTOP.WARRANTY" /></label></td>
												<td>${m3340CreateRMAForm.warranty}</td>
											</tr>
										
											<c:if test="${m3340CreateRMAForm.warrantyId=='1'}">
												<tr><td colspan="2">
													<!-- OOW repair disclaimer-->
													<!--h3 class="box-title m-b-0">Repair Disclaimer</h3-->
													<c:if test="${country_group!='EEA'}">
													<p class="text-muted m-b-30 font-13"> <mtag:message key="WEB.M3340CREATERRMAPROBLEM.YOUR_DISCRETION" /> <!-- Your Getac Product is out of warranty and will require a
														prepayment for repair. Based on the problem stated by you hereinafter, Getac will provide you with
														an estimated quote for reference, and you may select whether to process further at your
														discretion.  --></p>
													<h3 class="box-title m-b-0"><!--  EOL Disclaimer --> <mtag:message key="WEB.M3340CREATERMAPRODUCT.EOLDISCLAIMER" /></h3>
													<p class="text-muted m-b-30 font-13"><mtag:message key="WEB.M3340CREATERRMAPROBLEM.AS_MATERIALS_UNITS" />  <!-- As to the EOL (End of life) units, Getac will not guarantee 
														a timely repair due to lack of (or limited volume of) materials .
														 Please expect possible delay for returning  EOL units . --> </p>
													<p class="text-muted m-b-30 font-13"><!--  I hereby verify the information provided is correct. --> <mtag:message key="WEB.M3340CREATERMAPRODUCT.IHEREBY" /></p>
													</c:if>
													<c:if test="${country_group=='EEA'}">
													<p class="text-muted m-b-30 font-13"><mtag:message key="WEB.M3340CREATERRMAPROBLEM.PREPAYMENT_HEREINAFTER_DISCRETION" /><!--  -->  <!-- Your Getac Product is out of warranty and will require a prepayment for
														repair. If you have an existing credit account with Getac (UK) Ltd we a valid PO be uploaded in
														advance of the repair. Based on the problem stated by you hereinafter, Getac will provide you
														with an estimated quote for reference, and you may select whether to process further at your
														discretion.  --></p>
													<h3 class="box-title m-b-0"><!--  EOL Disclaimer --> <mtag:message key="WEB.M3340CREATERMAPRODUCT.EOLDISCLAIMER" /></h3>
													<p class="text-muted m-b-30 font-13"> <mtag:message key="WEB.M3340CREATERRMAPROBLEM.AS_MATERIALS_UNITS" />  <!-- As to the EOL (End of life) units, Getac will not guarantee a timely repair due to lack of (or limited volume of) materials . Please expect possible delay for returning  EOL units . --> </p>
													<p class="text-muted m-b-30 font-13"><!--  I hereby verify the information provided is correct. --> <mtag:message key="WEB.M3340CREATERMAPRODUCT.IHEREBY" /></p>
													</c:if>	 
													</td>
												</tr>
																	
											</c:if>
											<c:if test="${m3340CreateRMAForm.warrantyId=='0'}">
												<tr>
													<td colspan="2">
														<!-- IW repair disclaimer-->
														 
														<p class="text-muted m-b-30 font-13"><!-- I hereby verify the information provided is correct. --> <mtag:message key="WEB.M3340CREATERMAPRODUCT.IHEREBY" /></p>
													</td>
												</tr>
											</c:if>
											</c:if>

											<c:if test="${m3340CreateRMAForm.funcId=='M3341' }">
											<!-- upgrade options -->
											<tr>
												<td colspan="2">
													<br/>
													<label> <!--   Upgrade --> <mtag:message key="WEB.WEBTOP.UPGRADE" /></label>
													<table id="tblUpgrade" class="table " >
													
													<tr>
														<td ><label class="requiredLabel" for="selUpgradeOption" >  <!--  Upgrade Option --> <mtag:message key="WEB.M3340CREATEPACRMASUCCESS.UPGRADE_OPTION" /></label></td>
														<td class="field" >
															<form:select path="selUpgradeOption"  class="validate[required] form-control"
																 style="display:inline-block;width:200px;" id="selUpgradeOption" >
																 <form:options items="${m3340CreateRMAForm.upgradeOptionList}" itemValue="value" itemLabel="label" />
                                                             </form:select>


															<input type="button" id="btnAddUpgradeOption" class="btn btn-danger btn-custom form-control" value='<mtag:message key="WEB.BUTTON_ADD" />'
																onclick="addUpgradeOption($('#selUpgradeOption').val());"/>
														</td>
													</tr>
													<tr id="trDiscount" style="display:none;">	
														<td></td>
														<td class="field" nowrap="nowrap" > <!--  Multiple Upgrade Discount: --> <mtag:message key="WEB.M3340CREATERMAPRODUCT.MULTIPLE" /><label class="text-danger" id="labelDiscount"></label></td>
													</tr>
													<tr id="trTotal">	
														<td><label><!-- Total: --><mtag:message key="WEB.M3340CREATERRMAPROBLEM.TOTAL" /></label></td>
														<td class="field" nowrap="nowrap" >
														    <form:select path="currency" id="currency" onchange="searchSN(this.form)">
																<form:options items="${m3340CreateRMAForm.currencyList}" itemValue="value" itemLabel="label" />
                                                            </form:select>
                                                            <label class="text-danger" id="lbTotalPrice"></label></td>
													</tr>
													</table>
													
													<!-- upgrade repair disclaimer-->
												<h3 class="box-title m-b-0">  <!-- Repair Disclaimer --><mtag:message key="WEB.M3340CREATERRMAPROBLEM.REPAIR_DISCLAIMER" /> </h3>
												<p class="text-muted m-b-30 font-13"> <mtag:message key="WEB.M3340CREATERRMAPROBLEM.UPGRADE_PAYPAL" />  <!-- Upgrade of your Getac Product is considered an out of warranty service and
													 will require a prepayment to authorize upgrade. 
													 You will have the option to generate a quote for approval or pay upfront through PayPal --> <br>
													 <mtag:message key="WEB.M3340CREATERRMAPROBLEM.SHOULD_SUPPORT" /> <!-- Should you need to upgrade your device with 2 or more upgrade options, please call Getac support for a quote. --> </p>
												<h3 class="box-title m-b-0"><!-- EOL Disclaime --><!--  Create --> <mtag:message key="WEB.M3340CREATERMAPRODUCT.EOLDISCLAIMER" /><mtag:message key="WEB.M1110ADDMODIFYUSER.CREATE" /></h3>
												<p class="text-muted m-b-30 font-13"> <mtag:message key="WEB.M3340CREATERRMAPROBLEM.THE_TIMELY" /><!-- The EOL (End of life) units require additional time. 
													Getac cannot guarantee a timely repair. --> </p>
												</td>
											</tr>
											</c:if>
											<tr>
												<td></td>
												<td>
												<div style="margin: 10px 0 10px 0;" class="wizard-buttons">
												
												<a role="button"   class="wizard-next"  onclick="gotoProblemPage()" ><!-- Next --><!--  Create --> <mtag:message key="WEB.M3210CREATEPARTSORDERADDRESS.NEXT" /></a>
												</div>
												</td>
											</tr>
										</c:if>
									</tbody>
								</table>
								</div>
													 

													<!-- /.box-->
												</div>
											</div>
											</c:if>
											<c:if test="${m3340CreateRMAForm.specialSerialNumber}">
												<!-- IW repair disclaimer-->
												<p id="docking_sn" class="text-muted m-b-30 font-13">
													<mtag:message key="WEB.M3340.DOCK.SN.CREATE.REQUEST" />
													<span style="margin: 10px 0 10px 0;">
														<a role="button" style="margin-right: 5px; padding: 5px 10px; border: 1px solid #D74B00; background-color: #D74B00; color: #fff;" onclick="gotoProblemPage()" > <mtag:message key="WEB.M3210CREATEPARTSORDERADDRESS.NEXT" /></a>.
													</span>
														<mtag:message key="WEB.M3340.CONTACT.OUR" />.
													<span style="color: #D8000C;background-color: #FFBABA;"> <mtag:message key="WEB.M3340.PLEASE.CONTACT.GETAC.HELP.DEST" />. </span></p>
											</c:if>
										</div>



									</div>
									<form:hidden path="specialSerialNumber" id="specialSerialNumber" />
									<form:hidden path="funcId" id="funcId" />
									<form:hidden path="method" id="method" />
									<form:hidden path="formEncode" id="formEncode" />
								</form:form>
							</div>

						</div>
					</div>
				</div>
				<!-- /.row -->

			</div>
			<!-- /.container-fluid -->
			<footer class="footer text-center"> <!--  Copyright &copy; Getac Inc. All rights reserved. --> <mtag:message key="WEB.CONTACT-APAC.COPRIGHT_RESERVED" /></footer>
		</div>
	</div>
	<script type="text/javascript">
		$('#liCreate${m3340CreateRMAForm.funcId!="M3341"?"RMA":"Upgrade"}').addClass('active');
		$('#liEnterSNTab').addClass('active current');
	</script>
</body>
</html>