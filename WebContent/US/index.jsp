<%@ include file="/Header/TagHeader.jsp"%>
<html>
<%@ include file="/GUSAWeb/web/header/WebHead.jsp"%>

<body onload="initCountrySelection()">
<script type="text/javascript">
function changeRMADiv(countryCode){
	if(countryCode=='US'){
		$('#divRMAInFedEx').show();
		$('#divCARMA').hide();
	}
	else{
		$('#divRMAInFedEx').hide();
		$('#divCARMA').show();
	}
}
//change cookie of gro and clear iframe
function changeCountry(countryCode)
{
	//change visitorCountry cookie
	removeCookie("visitorCountry");
	if($('#checkbox-saveLoc').prop('checked')){
		setCookie("visitorCountry",countryCode,365);//set cookie for visitorCountry
	}
	changeRMADiv(countryCode);
}

function initCountrySelection(){
	var country = getCookie('visitorCountry');
	if(country){
		$('#countryList').val(getCookie('visitorCountry'));
		$('#checkbox-saveLoc').prop('checked',true);
		
		changeRMADiv(country);
	}
}
function gotoUrl(url){
	//set visitor country
	setCookie("NACountry",$('#countryList').val(),365);
	location.href=url;
}
</script>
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
				<form class="form-horizontal form-material" id="loginform" >

					<div class="text-center">
						<img src="${ctx}/GUSAWeb/plugins/images/eliteadmin-text-dark.png"><br>
						<span   style="font-size: large;" >Service Center</span>
						<hr>
					</div>
					<div class="form-group">
						<div class="col-md-12">
							<h4 class="text-danger">Please select your location</h4>
							<select class="form-control" id="countryList" tabindex="1" onchange="changeCountry(this.value)">
								<option value="US">United States</option>
								<option value="CA">Canda</option>
							</select>
						</div>
						<div class="col-md-12">
							<h4>Please select a service</h4>
							<div class="form-group text-center m-t-20">
								<div class="col-xs-12 m-b-20">
									<a href="${ctx}/m1801SearchSNAction.do?method=init"><button
											class="btn btn-danger btn-lg btn-block waves-effect waves-light" 
											onclick="gotoUrl('${ctx}/m1801SearchSNAction.do?method=init')" type="button">Warranty Check</button></a>
								</div>
								<div id="divRMAInFedEx" class="col-xs-12">
									<a href="https://service.getac.us/"><button
											class="btn btn-info btn-lg btn-block waves-effect waves-light" 
											onclick="gotoUrl('https://service.getac.us/')" type="button">Service Request</button></a>
								</div>
								<div id="divCARMA" class="col-xs-12" style="display:none">
									<a href="${ctx}/m3340CreateRMAAction.do?method=layoutProduct&funcId=M3340"><button
											class="btn btn-info btn-lg btn-block waves-effect waves-light" 
											onclick="gotoUrl('${ctx}/m3340CreateRMAAction.do?method=layoutProduct&funcId=M3340')" type="button">Create Service Request</button></a>
								</div>
							</div>


							<div class="form-group">
								<div class="col-md-12">
									<div class="checkbox checkbox-info pull-left p-t-0" >
										<input id="checkbox-saveLoc" type="checkbox" onclick="changeCountry($('#countryList').val())"> <label for="checkbox-signup">Save my current
											location</label>
									</div>
								</div>
							</div>
						</div>
					</div>
					<!---------------login in - begin--------------->

					<!--<div class="form-group m-t-20">
          <div class="col-xs-12">
            <input class="form-control" type="text" required="" placeholder="Username">
          </div>
        </div>
        <div class="form-group">
          <div class="col-xs-12">
            <input class="form-control" type="password" required="" placeholder="Password">
          </div>
        </div> 
        
       
        <div class="form-group">
          <div class="col-md-12">
            <div class="checkbox checkbox-info pull-left p-t-0">
              <input id="checkbox-signup" type="checkbox">
              <label for="checkbox-signup"> Remember me </label>
            </div>
            <a href="" id="to-recover" class="text-dark pull-right"><i class="fa fa-lock m-r-5"></i> Forgot pwd?</a> </div>
        </div>
        <div class="form-group text-center m-t-20">
          <div class="col-xs-12">
            <button class="btn btn-danger btn-lg btn-block text-uppercase waves-effect waves-light" type="submit">Log In</button>
          </div>
        </div>
        <div class="row">
          
        </div>
        <div class="form-group m-b-0">
          <div class="col-sm-12 text-center">
            <p>Don't have an account? <a href="register.html" class="text-danger m-l-5" onClick="return (false);"><b>Sign Up</b></a></p>
          </div>
        </div>
        --->
				</form>

				<!-------------login in -----end------------>

			</div>
		</div>
	</section>
</body>
</html>