
<%@ include file="/Header/TagHeader.jsp"%>
<html>
<c:if test="${is_KA=='Y'}">
<%@ include file="/GUSAWeb/web/kasp_header/kasp_WebHead.jsp"%>
</c:if>
<c:if test="${is_KA!='Y'}">
<%@ include file="/GUSAWeb/web/header/WebHead.jsp"%>
</c:if>

<body class="fix-sidebar">
	<%@ include file="/Header/JQueryValidationHeader.jsp"%>
	<script type="text/javascript">
		//init validator
		jQuery(document).ready(
				function() {
					jQuery("#m3210CreatePartsOrderForm").validationEngine();
					$('#method').val("finishRMA");

					$("#m3210CreatePartsOrderForm").bind("jqv.form.result",
							function(event, errorFound) {
								if (!errorFound) {
									disableAllButtons();
								}
							});

				});
		function submitAction(actionMethod) {
			$('#method').val(actionMethod);
			$('form')[0].submit();
		}
		function updateButtonStatus(isChecked) {
			$('#btnFinish').prop('disabled', !isChecked);
		}
	</script>
	<!-- Preloader -->
	<div class="preloader">
		<div class="cssload-speeding-wheel"></div>
	</div>
	<div id="wrapper">

<c:if test="${is_KA=='Y'}">
      	<%@ include file="/GUSAWeb/web/kasp_header/kasp_WebTop.jsp"%>
		<%@ include file="/GUSAWeb/web/kasp_header/kasp_WebLeftNav.jsp"%>
</c:if>
<c:if test="${is_KA!='Y'}">
		<%@ include file="/GUSAWeb/web/header/WebTop.jsp"%>
		<%@ include file="/GUSAWeb/web/header/WebLeftNav.jsp"%>
</c:if>

		<!-- page content -->
		<div id="page-wrapper">
			<div class="container-fluid">
				<div class="row bg-title">
					<div class="col-lg-3 col-md-4 col-sm-4 col-xs-12">
						<h4 class="page-title"><mtag:message key="${not isVWLogin?'WEB.M1801SEARCHSN.ORDER_PARTS':'WEB.M3342CREATEVWRMA.SELF_MAINTENANCE'}" /></h4>
					</div>
					<div class="col-lg-9 col-sm-8 col-md-8 col-xs-12">
						<ol class="breadcrumb">
							<li><a href="../index.html"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.HOME"/><!-- Home--></a></li>
							<li class="active"><mtag:message key="${not isVWLogin?'WEB.M1801SEARCHSN.ORDER_PARTS':'WEB.M3342CREATEVWRMA.SELF_MAINTENANCE'}" /></li>
						</ol>
					</div>
					<!-- /.col-lg-12 -->
				</div>
				<!-- /.row -->
				<form:form action="${ctx}/m3210CreatePartsOrderAction" id="m3210CreatePartsOrderForm"
					cssClass="form-horizontal " method="post" modelAttribute="m3210CreatePartsOrderForm">
					<!-- /row -->
					<div class="row">
						<div class="col-md-12 col-xs-12">
							<div class="white-box">
								<h3 class="box-title"><mtag:message key="WEB.M3210CREATEPARTSORDERCONFIRMATION.REQUEST_SUMMARY"/><!--Request Summary--></h3>
								<div class="table-responsive">
									<table class="table table-bordered">
										<thead>
											<tr>
												<th><mtag:message key="WEB.M3210CREATEPARTSORDERCONFIRMATION.NO"/><!--NO.--></th>
												<th><mtag:message key="WEB.M4340RECORDSMPARTSUSAGE.PHOTO"/><!--Photo--></th>
												<th><mtag:message key="WEB.M3210CREATEPARTSCART.FOR_SN"/><!--For SN--></th>
												<th><mtag:message key="WEB.M3210CREATEPARTSCART.MODEL"/><!--Model--></th>
												<th><mtag:message key="WEB.M3210CREATEPARTSORDERCONFIRMATION.PART_DESCRIPTION"/><!--Part Description--></th>
											</tr>
										</thead>

										<c:forEach items="${m3210CreatePartsOrderForm.orderedItemList}" var="item" varStatus="itemStatus">
											<tr class="oddfield">
												<td>${itemStatus.count}</td>
												<td><img src="${item.IMG_URL}" width="80"></td>
												<td>${item.SN}</td>
												<td>${item.MODEL}</td>
												<td>${item.PART_SPEC} ${item.CATEGORY}</td>
											</tr>
										</c:forEach>
									</table>
								</div>
								<hr>
								<h3 class="box-title"><mtag:message key="WEB.M3210CREATEPARTSORDERADDRESS.SHIPPING_ADDRESS"/><!--Shipping Address--></h3>
								<div class="table-responsive">
									<table class="table table-bordered">
										<tbody>
											<tr>
												<td><mtag:message key="WEB.M3210CREATEPARTSORDERCONFIRMATION.CONTACT_NAME"/><!--Contact Name--></td>
												<td>${m3210CreatePartsOrderForm.contactName}</td>
											</tr>
											<tr>
												<td><mtag:message key="WEB.M3210CREATEPARTSORDERCONFIRMATION.CONTACT_PHONE"/><!--Contact Phone--></td>
												<td>${m3210CreatePartsOrderForm.phone}</td>
											</tr>
											<tr>
												<td><mtag:message key="WEB.M3210CREATEPARTSORDERCONFIRMATION.CONTACT_EMAIL"/><!--Contact Email--></td>
												<td>${m3210CreatePartsOrderForm.email}</td>
											</tr>
											<tr>
												<td><mtag:message key="WEB.M1190GUSAUSERADDRESS.COMPANY_NAME"/><!--Company Name--></td>
												<td>${m3210CreatePartsOrderForm.companyName}</td>
											</tr>
											<tr>
												<td><mtag:message key="WEB.M1190GUSAUSERADDRESS.COUNTRY"/><!--Country--></td>
												<td>${m3210CreatePartsOrderForm.country}</td>
											</tr>
											<tr>
												<td><mtag:message key="WEB.M1190GUSAUSERADDRESS.ADDRESS_1"/><!--Address1--></td>
												<td>${m3210CreatePartsOrderForm.address1}</td>
											</tr>
											<tr>
												<td><mtag:message key="WEB.M1110ADDMODIFYBRANCH.ADDRESS_2"/><!--Address2--></td>
												<td>${m3210CreatePartsOrderForm.address2}</td>
											</tr>
											<tr>
												<td><mtag:message key="WEB.M1190GUSAUSERADDRESS.CITY"/><!--City--></td>
												<td>${m3210CreatePartsOrderForm.city}</td>
											</tr>
											<tr>
												<td><mtag:message key="WEB.M1110ADDMODIFYBRANCH.STATE/PROVINCE"/><!-- State/Province --></td>
												<td>${m3210CreatePartsOrderForm.stateName}</td>
											</tr>
											<tr>
												<td><mtag:message key="WEB.M3210CREATEPARTSORDERCONFIRMATION.POSTAL_CODE"/><!--Postal code--></td>
												<td>${m3210CreatePartsOrderForm.postalcode}</td>
											</tr>
										</tbody>
									</table>
								</div>

								<hr>
								<h3 class="box-title m-b-0"><mtag:message key="WEB.M3210CREATEPARTSORDERCONFIRMATION.TERMS_CONDITIONS"/><!--Terms and Conditions--></h3>
								<p class="text-muted m-b-30 font-13"><mtag:message key="WEB.M3210CREATEPARTSORDERCONFIRMATION.DEVICES_BELOW_PROGRAM"/>
									<!--Participation in the Getac Self
									Maintenance Program is voluntary and is only eligible on In Warranty devices. Participant acknowledges and
									accepts the terms and conditions set forth below.
									The following must be provided prior to acceptance into theSelf-Maintenance Program:-->
								<ol>
									<li><mtag:message key="WEB.M3210CREATEPARTSORDERCONFIRMATION.SERIAL_CUSTOMER_MAINTENANCE"/><!--Serial Numbers of all Getac devices the customer would like to provide self maintenance--></li>
									<li><mtag:message key="WEB.M3210CREATEPARTSORDERCONFIRMATION.COMPANY_NUMBER_EMAIL_ADSRESS"/><!--Company Information. Information may include: Company Name, Contact Name of Authorized person,
										Address, Business Phone Number, email address--></li>
								</ol>
								<c:if test="${empty isVWLogin}">
								<mtag:message key="WEB.M3210CREATEPARTSORDERCONFIRMATION.FOLLOWING_PROVIDED_MAINTENANCE"/>
									<!--The following information must be provided for each Self Maintenance part used:-->
								<ol>
									<li><mtag:message key="WEB.M3210CREATEPARTSORDERCONFIRMATION.SERIAL_THE_DEVICE"/><!--Serial Number of the device--></li>
									<li><mtag:message key="WEB.M3210CREATEPARTSORDERCONFIRMATION.PROBLEM_COMPONENT"/><!--Reported Problem of the device and component--></li>
									<li><mtag:message key="WEB.M3210CREATEPARTSORDERCONFIRMATION.SERIAL_PART/COMPONENT"/><!--Serial Number of the part/component (if applicable)--></li>
									<li><mtag:message key="WEB.M3210CREATEPARTSORDERCONFIRMATION.PART_UDED"/><!--Part used--></li>
								</ol>
								<mtag:message key="WEB.M3210CREATEPARTSORDERCONFIRMATION.DEVICE_DOCUMENT_INDEFINITELY"/><!--
								Participants of the Self-Maintenance Program acknowledge any damage or failure which is the direct result of the
								workman ship or negligence of the participant may void the warranty for the device. Participant will document,
								to the best of their ability, the required information required to use a part and return any defective part
								requested by Getac. Failure to document the information may result in replenishment parts to not be sent,
								requirement of Participant to return any forward stocked parts, or access to the program to be suspended
								indefinitely. Getac may stop the program at any time and without notice.-->
								</c:if>
								</p>
								<div class="checkbox checkbox-info">
									<input id="checkbox6" type="checkbox" onclick="updateButtonStatus(this.checked)"> <label
										for="checkbox6"><mtag:message key="WEB.M3210CREATEPARTSORDERCONFIRMATION.HAVE_SERVICE"/><!--I have read and accept the Getac Terms and Conditions of Service.--></label>
								</div>
								<div class="col-lg-12 pull-left">

									<div class="pull-right m-t-20">
										<a href="#">
											<button type="button" onclick="submitAction('layoutAddress');"
												class="btn btn-inverse waves-effect waves-light">
												<span><mtag:message key="WEB.M3340CREATERMAPROBLEM.BACK"/><!--Back--></span> <i class="fa fa-laptop m-l-5"></i>
											</button>
										</a> <a href="#">
											<button name="btnFinish" id="btnFinish" class="btn btn-danger waves-effect waves-light" disabled="disabled">
												<span><mtag:message key="WEB.M3210CREATEPARTSORDERCONFIRMATION.CREATE_ORDER"/><!--Create Order--></span> <i class="fa fa-credit-card m-l-5"></i>
											</button>
										</a>
									</div>
								</div>
								<hr>



							</div>
						</div>
					</div>
					<form:hidden path="method" id="method" value="finishRMA" />
					<form:hidden path="formEncode" id="formEncode" />
				</form:form>
			</div>
		</div>
	</div>
	<script type="text/javascript">
		$('#liOrderParts').addClass('active');
	</script>
</body>
</html>
