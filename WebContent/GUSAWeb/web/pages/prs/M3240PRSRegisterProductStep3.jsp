
<%@ include file="/Header/TagHeader.jsp"%>
<html>
<%@ include file="/GUSAWeb/web/header/PRSWebHead.jsp"%>


<body class="fix-sidebar">
<script type="text/javascript">
if(typeof(nobootstrap)=="undefined" || nobootstrap==false){
	document.write('<script type="text/javascript" src="/WEB/scripts/jquery.js"><\/script><script type="text/javascript" src="/WEB/scripts/jquery-migrate.js"><\/script>');
	document.write('<link rel="stylesheet" href="/WEB/css/bootstrap.css">');
	document.write('<link rel="stylesheet" href="/WEB/css/bootstrap-theme.css">');
	document.write('<link rel="stylesheet" href="/WEB/css/bootstrap-getac.css">');
	document.write('<script type="text/javascript" src="/WEB/scripts/bootstrap.js"><\/script>');
}
</script> 
<style type="text/css">
table.table{
	max-width:600px;
}
.main .fullsize_part{
	padding-top: 1px;
	padding-bottom:1px;
}
</style> 
  

	<!--Middle Container-->
	<div class="content_group">
		<div class="content_center">

			<div class="middle_container">
				<div class="main" style="min-height: 646px;">

					<div class="fullsize_part">
						<h3 class="big_title"><mtag:message key="WEB.PRS.PRODUCT_REGISTRATION" /></h3>

					</div> 

					<div class="block_with_border">
							<div class="fullsize_part ml20">
								<h3 class="big_title title_line">
									<img class="irc_mi"
										src="${ctx}/images/prs/ok_check_yes_tick_accept_success.png" width="50"
										height="50" style="margin-top: 0px;"><mtag:message key="WEB.PRS.SUCESSFUL_REGISTRATION_TITLE"/>
								</h3>
								<p class="great">
								<mtag:message key="WEB.PRS.SUCCESSFUL_REGISTRATION_NOTES"/>
									 <!--a href="http://www.getac.com" target="_blank">www.getac.com</a-->
								</p> 
								
							</div>
							<br/>
							<div  class="fullsize_part ml20">

							<table class="table table-bordered">
								<tr>
									<td valign="top"><mtag:message key="WEB.M3240PRSREGISTERPRODUCTSTEP3.EUROPE"/><!-- Europe --></td>
									<td valign="top"><a href="mailto:GetacService_EU@getac.com">GetacService_EU@getac.com</a> <br>
									<BR> +44 1952 207 200</td>
								</tr>
								<tr>
									<td valign="top"><mtag:message key="WEB.M3240PRSREGISTERPRODUCTSTEP3.APAC"/><!-- APAC --></td>
									<td valign="top"><a href="mailto:GetacSupport_Global@getac.com">GetacSupport_Global@getac.com</a></td>
								</tr>
								<tr>
									<td valign="top"><mtag:message key="WEB.M3240PRSREGISTERPRODUCTSTEP3.LATAM"/><!-- LATAM --></td>
									<td valign="top"><a href="mailto:GetacSupport_LATAM@getac.com"> GetacSupport_LATAM@getac.com</a></td>
								</tr>
								<tr>
									<td valign="top"><mtag:message key="WEB.M3240PRSREGISTERPRODUCTSTEP3.CHINA"/><!-- China --></td>
									<td valign="top"><a href="mailto:GetacSupport_CN@getac.com"> GetacSupport_CN@getac.com</a></td>
								</tr>
								<tr>
									<td valign="top"><mtag:message key="WEB.M3240PRSREGISTERPRODUCTSTEP3.TAIWAN"/><!-- Taiwan --></td>
									<td valign="top"><a href="mailto:GetacSupport_TW@getac.com"> GetacSupport_TW@getac.com</a></td>
								</tr>
								<tr>
									<td valign="top"><mtag:message key="WEB.M3240PRSREGISTERPRODUCTSTEP3.GLOBAL"/><!-- Global --></td>
									<td valign="top"><a href="mailto:GetacSupport_Global@getac.com">GetacSupport_Global@getac.com</a></td>
								</tr>
							</table>

							<!-- p class="great">
								<a class="btn orange mt20" href="${ctx}/m3240PRSRegisterProductAction.do?method=init"><mtag:message
										key="WEB.BACK2HOME" /></a>
							</p -->
						</div>
		
					</div>
					
					

				</div>
			</div>
		</div>
	</div>



</body>
</html>