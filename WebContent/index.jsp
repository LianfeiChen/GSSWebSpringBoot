<%@ include file="/Header/TagHeader.jsp"%>
<%@ page contentType="text/html; charset=UTF-8" %>
<html>
	<!--css -->
	<%@ include file="/Header/StyleJSHeader.jsp"%>

	<%
	response.setHeader("Cache-Control", "no-cache"); //HTTP 1.1
	response.setHeader("Pragma", "no-cache"); //HTTP 1.0
	response.setDateHeader("Expires", 0); //prevents caching at the proxy server

	String lang="en";
	if (request.getParameter("lang_code") != null){
		lang = request.getParameter("lang_code");
		if(null==lang || lang.equals("")){
			lang="en";
		}
		session.setAttribute("TAG_LANG", lang);
	}
	%>
    <head>
		<meta charset="utf-8">
		<meta http-equiv="Content-Type" content="text/html; charset=utf-8">
        <title>Getac Online Service Center</title>
        <meta name="keywords" content="getac mitac rma service customer tech faq online driver software hardware" />
        <meta name="description" content="Getac Online Service Center assists customers with  their service orders, return material authorizations, etc. A registered customer can browse their account and view all invoices and product serial numbers.  Customers can request RMA (Return Merchandize Authorization) numbers online; check shipping or repair status and manage product service history."/>
        <style type="text/css">
            html, body {
                width: 100%;
                height: 100%;
                margin: 0;
                padding: 0;
                overflow: hidden;
            }
            .page-shell {
                height: 100%;
                display: flex;
                flex-direction: column;
            }
            .top-area {
                height: 80px;
                flex: 0 0 80px;
            }
            .content-area {
                flex: 1 1 auto;
                min-height: 0;
            }
            .frame {
                width: 100%;
                height: 100%;
                border: 0;
                display: block;
            }
        </style>
		<script src="/MSS/scripts/detect_timezone.js" type="text/javascript"></script>
		<script type="text/javascript">
			function language_change()
			{
				document.forms[0].action = "${ctx}/index.jsp";
				document.forms[0].submit();
			}

			function newuser()
			{
				document.forms[0].action = "${ctx}/M1110action.do?method=init";
				document.forms[0].target = "_self";
				document.forms[0].submit();
			}

			//show or hide label
			function showLabel(strLabelID) {
				document.getElementById(strLabelID).style.visibility = 'visible';
			}
			function hideLabel(strLabelID) {
				document.getElementById(strLabelID).style.visibility = 'hidden';
			}

			//check if this page is launched by another site
			function updateFormTarget()
			{
				var hostName=location.hostname;
				if(document.referrer.indexOf(hostName)<0 &&document.referrer!="")
				{
					//change target of the form
					document.forms[0].target = "_blank";
				}
				//set timezone
				document.getElementById("strTimeZone").value=calculate_time_zone();
			}
		</script>
    </head>
    <body onload="document.forms[0].username.focus();updateFormTarget();">

        <div class="page-shell">

            <div class="content-area">
				<!-- add header  -->
				<!--body container-->
				<div class="content_center">

					<form  target="_top" action="${ctx}/loginAction" method="POST" >
						<div><mtag:message key="WEB.top.lang"/>:
							<select name="lang_code" onchange="language_change()">
								<option value="en">English</option>
								<option value="cn">简体中文</option>
								<option value="tw">正體中文</option>
								<option value="de">Deutsch</option>
								<option value="it">Italiano</option>
								<option value="fr">français</option>
								<option value="ru">русский</option>
								<option value="es">Español</option>
							</select>
						</div>
						<div class="login_block" >
							<h2><mtag:message key="WEB.home.C.WEBRMA"/></h2>
							<table style="border: 0px">
								<tr><td>
									<DIV class="username-input" id="username-field" >
										<input id="username" type="text" name="username" class="login_input_usid" onblur="if (this.value==''){ showLabel('username-label');}" onfocus="hideLabel('username-label');" />
										<LABEL id="username-label" for="username"><mtag:message key="WEB.home.C.USERID"/></LABEL>
									</DIV>
								</td></tr>
								<tr><td nowrap>
									<DIV class="password-input" id="password-field">
										<input id="password" type="password" name="password" class="login_input_password"  onblur="if (this.value==''){ showLabel('password-label');}" onfocus="hideLabel('password-label');" />
										<LABEL id="password-label" for="password"><mtag:message key="WEB.home.C.PASSWORD"/></LABEL>
									</DIV>
									<input type="submit" class="login_btn" value="<mtag:message key="WEB.home.Login"/>" />
								</td>
								</tr>
								<tr><td>

									<div class="clear mb10"></div>
									<c:if test="${not empty param.loginFail}" >
										<div class="warning font16"> <mtag:message key="WEB.home.LoginFailure"/> </div>
									</c:if>
									<a href="javascript:newuser()"  class="info"><mtag:message key="WEB.home.newUser"/></a>
									<span class="info_line">|</span><a href="${ctx}/M1112action.do?method=show" class="info"><mtag:message key="WEB.M1112.Desc1"/></a>
									<span class="info_line">|</span><a href="javascript:void(0)" onclick="jQuery(document).find('#howtopopup, #shade').fadeIn('slow');" class="info"><mtag:message key="WEB.homt.newIdTip"/></a>
								</td></tr>
							</table>
						</div>
						<input type="hidden" name="strTimeZone" id="strTimeZone" value="" />
						<input type="hidden" name="sub" id="sub" value="doLogin" />
					</form>

				</div>
				<!--popup-->
				<div class="popup_shadow" id="shade" style="display:none;"></div>

				<div class="popup" id="howtopopup" style="display:none;">
					<a href="javascript:void(0)" onclick="javascript:$('#howtopopup, #shade').fadeOut('fast');" class="btn_close">x</a>

					<div class="need_account_text">
						<mtag:message key="WEB.content.1"/>
						<mtag:message key="WEB.content.2"/>
						<mtag:message key="WEB.content.3"/>
					</div>


				</div>
            </div>
        </div>
		<c:if test="${not empty TAG_LANG}">
			<script type="text/javascript">
				if (document.forms[0].lang_code != null)
					document.forms[0].lang_code.value = "${TAG_LANG}";
			</script>
		</c:if>

	</body>
</html>
