<%
String szPage = "https://service.getac.us";
response.sendRedirect(szPage);


	
%>
<%@ include file="/Header/TagHeader.jsp"%>
<html>
<%@ include file="/GUSAWeb/web/header/WebHead.jsp"%>

<body>
<script type="text/javascript">
function gotoUrl(isVideo, url){
	//set option
	//setCookie("NACountry",$('#countryList').val(),365);
	if(isVideo){
		$('#isVideo').val('1');
	}
	else{
		$('#isVideo').val('0');
	}
	$('#loginform').submit();
	return;
	//location.href=url;
}
</script>
	<!-- Preloader -->
	<div class="preloader">
		<div class="cssload-speeding-wheel"></div>
	</div>
	<section id="wrapper"  >

		<div class="preloader">
			<div class="cssload-speeding-wheel"></div>
		</div>

		<div class="login-box">
			<div class="white-box">
				<form class="form-horizontal form-material" id="loginform" method="post">
					<input type="hidden" id="isVideo" name="isVideo" />
	
					<div class="text-center"> 
						<span   style="font-size: large;" >Service Center</span>
						<hr>
					</div>
					<div class="form-group">
						 
						<div class="col-md-12">
							<h4>Please select a service</h4>
							<div class="form-group text-center m-t-20">
								<div class="col-xs-12 m-b-20">
									<button class="btn btn-danger btn-lg btn-block waves-effect waves-light" 
											onclick="gotoUrl(false, '${ctx}/GUSAWeb/web/pages/GUSAMenuInstruction.jsp')" type="button">Getac Rugged Device</button>
								</div>
								<div id="divRMAInFedEx" class="col-xs-12">
									<button class="btn btn-info btn-lg btn-block waves-effect waves-light" 
											onclick="gotoUrl(true, '${ctx}/Video/VideoMenuInstruction.jsp')" type="button">Getac Video Solution</button>
								</div>
								 
							</div>


							 
						</div>
					</div>
					 
				</form>


			</div>
		</div>
	</section>
</body>
</html>