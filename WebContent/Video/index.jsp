
<%@ include file="/Header/TagHeader.jsp"%>
<html>
<%@ include file="/GUSAWeb/web/header/WebHead.jsp"%>

<body  >

	<!-- Preloader -->
	<div class="preloader">
		<div class="cssload-speeding-wheel"></div>
	</div>
	<section id="wrapper" class="login-register">

		<div class="preloader">
			<div class="cssload-speeding-wheel"></div>
		</div>

		<div class="login-box">
			<div class="white-box">
				<form class="form-horizontal form-material" id="loginform"  method="post">
					<input type="hidden" name="sub" value="videoLogin">
					<input type="hidden" name="strTimeZone" id="strTimeZone" value="" /> 
					<div class="text-center">
						<img src="${ctx}/GUSAWeb/plugins/images/eliteadmin-text-dark.png"><br> <span style="font-size: large;">Video Service Center</span>
						<hr>
					</div>

					<!---------------login in - begin--------------->

					<div class="form-group m-t-20">
						<div class="col-xs-12">
							rma.getac.com has been shutdown while we undergo a transition to a new system. We apologize for the incovenience.<br><br>
							To initiate an RMA (Return Merchandise Authorization), please contact our Support team via email at Support@getacvideo.com or by phone at (833) 820-5172, selecting Option 2.
						</div>
					</div>

				</form>

				<!-------------login in -----end------------>

			</div>
		</div>
	</section>
</body>
</html>