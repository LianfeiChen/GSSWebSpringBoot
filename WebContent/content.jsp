<%@ include file="/Header/TagHeader.jsp"%>
<%@ page import="com.mitac.struts.MSSAction" %>
<HTML><HEAD><TITLE>GETAC</TITLE>
    <!--css -->
    <%@ include file="/Header/StyleJSHeader.jsp"%>


    <script src="/MSS/scripts/detect_timezone.js" type="text/javascript"></script>
    <%
    response.setHeader("Cache-Control","no-cache"); //HTTP 1.1
    response.setHeader("Pragma","no-cache"); //HTTP 1.0
    response.setDateHeader ("Expires", 0); //prevents caching at the proxy server

    MSSAction.getLang(request, session);
    %>
    <script type="text/javascript">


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


    <!-- js -->
    <script type="text/javascript" src="${ctx}/scripts/jquery.js"></script>

</HEAD>
<BODY onload="document.forms[0].username.focus();updateFormTarget();">

<!-- add header  -->
<!--body container-->
<div class="content_center">

    <form  target="_top" action="${ctx}/index.jsp" method="POST" >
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


</BODY></HTML>
