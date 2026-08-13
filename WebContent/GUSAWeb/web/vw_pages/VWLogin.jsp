<%@ include file="/Header/TagHeader.jsp"%>
<%@ page contentType="text/html; charset=UTF-8" %>

<%@ page import="com.mitac.struts.MSSAction" %>

<%@ page import="com.mitac.utils.ConfigSet" %>
<%@ page import="com.mitac.db.*" %>
<%@ page import="com.getac.gss.service.login.LoginBean"%>
<%@ page import="java.util.*"%>
<html><HEAD><TITLE>GETAC &amp; VW</TITLE>
<!--css -->
<%@ include file="/Header/BootstrapHeader.jsp"%>
<%@ include file="/Header/StyleJSHeader.jsp"%>


<script src="/MSS/scripts/detect_timezone.js" type="text/javascript"></script>        
<%
	response.setHeader("Cache-Control","no-cache"); //HTTP 1.1
	response.setHeader("Pragma","no-cache"); //HTTP 1.0
	response.setDateHeader ("Expires", 0); //prevents caching at the proxy server
	
	MSSAction.getLang(request, session);
 

    String pid = request.getParameter("username");
    String pwd = request.getParameter("password");
    String moduleUrl = request.getContextPath() ;
    String szPage =null;
    
    if (pid !=null && !pid.isEmpty() && "POST".equalsIgnoreCase(request.getMethod()))
    {//there is a login account
        DBBean db = DBBean.createInstance();
        db.getConnection();
        LoginBean loginBean=new LoginBean();
        Map<String,Object> hash=loginBean.checkLogin(db, pid, pwd);
        
        if (hash != null)
        {
        	szPage =moduleUrl+"/GUSAWeb/web/vw_pages/VWMenuInstruction.jsp";

            // check USA/Canada login
            Object country = hash.get("COUNTRY_SYS_ID");
            if("CANADA".equals(country)||"USA".equals(country)){
                //redirect to usrma.getac.com, and don't login
                String empSysId = (String) hash.get("EMP_SYS_ID");
                szPage = loginBean.getUSRedirectURL(db, empSysId);
            }
            else {
                //login GSS 2.0 user , set session
                String empSysId = (String) hash.get("EMP_SYS_ID");
                loginBean.loginUser(db, empSysId, session);
                session.setAttribute("isGSS2", true);
                session.setAttribute("gro_service_contact", "+44 1952 207228 / vwservice@getac.com");

                //set timezone
                String timeZone = request.getParameter("strTimeZone");
                session.setAttribute("TIME_ZONE", timeZone);
                session.setAttribute("isVWLogin", true);
            }
        }
        else{
        	request.setAttribute("loginFail", true);
        }
         

        db.closeConnection();
        if(null!=szPage){
       		response.sendRedirect(szPage);
			return;
        }
    }
%>

<script type="text/javascript">
//get SSO lang by GSS lang
	function getLang(){
		var lang = '${TAG_LANG}';
		if(lang=='cn')
			lang='zh-cn';
		else if(lang=='tw')
			lang='zh-tw';
		else if(lang=='en')
			lang='en-ie';
		return lang;
	}
    //language changed
    function language_change()
    {
        document.forms[0].action = "${ctx}/GUSAWeb/web/vw_pages/VWLogin.jsp";

        document.forms[0].submit();
    }
	//goto new user page
	function newuser() 
	{
		document.forms[0].action = "${ctx}/M1110action.do?method=init";
		document.forms[0].target = "_self";
		document.forms[0].submit();
		//window.open("${SUPPORT_SITE_URL}/Portal/Index?code="+getLang()+"&type=register");
	}
	//go to forget password page
	function forgetPwd(){
		location.href="${ctx}/M1112action.do?method=show";
		//window.open("${SUPPORT_SITE_URL}/Portal/Index?code="+getLang()+"&type=forget");	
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
	function init(){
	    if('${TAG_LANG}'){
             if (document.forms[0].lang_code != null)
                document.forms[0].lang_code.value = "${TAG_LANG}";
	    }
	}
</script>



</HEAD>
<BODY onload="document.forms[0].username.focus();updateFormTarget();init();">

<!-- add header  -->
<!--body container-->        
	<div class="content_center">
        <form  target="_top" action="${ctx}/GUSAWeb/web/vw_pages/VWLogin.jsp" method="POST" >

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

		<div class="rows">
			<div class="col-md-6">
				<img src="${ctx}/images/logos/Getac.png" height="52">
			</div>
			<div class="col-md-5">
				<img class="pull-right" src="${ctx}/images/vw/VAS_LOGO.png" width="102" height="52">
			</div>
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
      <c:if test="${not empty loginFail}" >
      	<div class="warning"><font color="red" size="+1"><mtag:message key="WEB.home.LoginFailure"/></font></div>
      </c:if>
      <a href="javascript:newuser()"  class="info"><mtag:message key="WEB.home.newUser"/></a>
      <span class="info_line">|</span><a href="javascript:forgetPwd()" class="info"><mtag:message key="WEB.M1112.Desc1"/></a>
      <span class="info_line">|</span><a href="javascript:void(0)" onclick="jQuery(document).find('#howtopopup, #shade').fadeIn('slow');" class="info"><mtag:message key="WEB.homt.newIdTip"/></a>
	</td></tr>
	</table>
  </div> 
	<input type="hidden" name="strTimeZone" id="strTimeZone" value="" />
</form>

</div>
<!--div class="content_center">
<p></p>
	<div class="top_menu"><mtag:message  key="WEB.UPGRADE_NOTICE"/></div>
</div-->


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

    
</BODY></html>
