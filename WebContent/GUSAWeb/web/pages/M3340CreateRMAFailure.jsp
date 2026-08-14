
<%@ include file="/Header/TagHeader.jsp"%>
<html>
<%@ include file="/GUSAWeb/web/header/WebHead.jsp"%>

<body class="fix-sidebar">
	<%@ include file="/Header/JQueryValidationHeader.jsp"%>
	<script type="text/javascript">
	function gotoPrevPage(){
		 
		$('#method').val('layoutConfirmation');
		$('#m3340CreateRMAForm')[0].submit();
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
						</h4>
					</div>
					<div class="col-lg-9 col-sm-8 col-md-8 col-xs-12">
						<ol class="breadcrumb">
							<li><a href="../index.html"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.HOME"/><!-- Home--></a></li>
							<li class="active">
								<c:if test="${m3340CreateRMAForm.funcId!='M3341'}">
										<mtag:message key="WEB.M1801SEARCHSN.CREATE_MRA" />
								</c:if>
								<c:if test="${m3340CreateRMAForm.funcId=='M3341'}">
									<mtag:message key="WEB.TOP.CREATE_UPGRADE" />
								</c:if>							
							</li>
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

								<form:form action="${ctx}/m3340CreateRMAAction" id="m3340CreateRMAForm" cssClass="form-horizontal" method="post" modelAttribute="m3340CreateRMAForm">
									<div class="wizard-content" >
										<div class="wizard-pane active" role="tabpanel">
											<div class="text-center font_orange">
												<h3>Your RMA is failed to created!</h3>
											</div>
											<div>${m3340CreateRMAForm.message}</div>

											<div class="wizard-buttons">
												<a class="wizard-back" href="javascript:return;" role="button" onclick="gotoPrevPage()"><mtag:message key="WEB.M3340CREATERMAPROBLEM.BACK"/><!--Back--></a> 
											</div>
										</div>
									</div>
									<form:hidden path="funcId" id="funcId" />
									<form:hidden path="method" id="method" value="layoutConfirmation" />
									<form:hidden path="formEncode" id="formEncode"   />
								</form:form>
							</div>

						</div>
					</div>
				</div>
				<!-- /.row -->

			</div>
			<!-- /.container-fluid -->
			<footer class="footer text-center"><mtag:message key="WEB.M3340CREATERMAADDRESS.COPYRIGHT"/> <!--Copyright--> &copy; <mtag:message key="WEB.M3340CREATERMACONFIRMATION.GETAC_INC"/><!--Getac Inc. All rights reserved.--> </footer>
		</div>
	</div>
	<script type="text/javascript">
		$('#liCreate${m3340CreateRMAForm.funcId!="M3341"?"RMA":"Upgrade"}').addClass('active');
		$('#liEnterSNTab').addClass('done');
		$('#liProblemTab').addClass('done');
		$('#liAddressTab').addClass('done');
		$('#liShipTab').addClass('done');
		$('#liConfirmTab').addClass('done');
		$('#liPrintTab').addClass('current');
	</script>
</body>
</html>