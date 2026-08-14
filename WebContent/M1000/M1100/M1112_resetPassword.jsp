<%@ include file="/Header/TagHeader.jsp"%>
<%@ page import="com.mitac.struts.MSSAction"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<html>
<head>
<title>WebRMA Help: Retrieve password</title>
<%
MSSAction.getLang(request,session);
%>
<%@ include file="/Header/JQueryValidationHeader.jsp"%>
<%@ include file="/Header/StyleJSHeader.jsp"%>
<SCRIPT type="text/javascript">
jQuery(document).ready(function(){
        // binds form submission and fields to the validation engine
        jQuery("#M1112ActionForm").validationEngine();
        //add trigger when validation succeed: disable all buttons
        $("#M1112ActionForm").bind("jqv.form.result", function(event , errorFound){
                if(!errorFound) { disableAllButtons();};
        });
});</SCRIPT>
<style>
td {
        padding: 5px;
}
</style>
</head>
<body>
        <%@ include file="/Header/cssBodyHeader.inc"%>
        <form:form method="POST" action="${ctx}/M1112action" id="M1112ActionForm" modelAttribute="M1112ActionForm">
                <table style="border: 0; border-spacing: 0; width:800px;">
                        <tr>
                                <td colspan="2"><b><mtag:message key="WEB.Reset" /> <mtag:message key="WEB.Password" /></b></td>
                        </tr>
                        <tr>
                                <td><mtag:message key="WEB.USERID" />: </td>
                                <td>${M1112ActionForm.userId} </td>
                        </tr>
                        <tr>
                                <td><mtag:message key="WEB.Password" />: </td>
                                <td> <form:password path="password" id="password"
                                                        cssClass="validate[required,minSize[8]]" maxlength="20" />  </td>
                        </tr>
                        <tr>
                                <td width="30%" nowrap="nowrap"><mtag:message key="WEB.RepeatPassword" />:</td>
                                <td width="80%" colspan="3" nowrap>
                                        <input type="password" name="cfmpwd" id="cfmpwd" class="validate[required,equals[password]]" maxlength="20"   />
                                </td>
                        </tr>
                        <tr>
                                <td colspan="2" align="center"><input type="submit" class="buttonleg" value="<mtag:message key='WEB.Reset'/>"
                                        name="btnReset"></td>
                        </tr>
                </table>
                <form:hidden path="empSysId" />
                <form:hidden path="resetCode" />
                <input type="hidden"  name="method" value="resetPassword" />
        </form:form>
</body>
</html>
