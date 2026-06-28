<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>

<%
/**
 * <p>Title:M3342 Submit RMA </p>
 * <p>Description: M3343 Web RMA Apply</p>
 * <p>Copyright: Copyright (c) 2010</p>
 * <p>Company: </p>
 * @author willy
 * @version 1.0
 */
%>
<%
String title = "M3342 Web RMA Apply";
%>
<html:html locale="true">
<head>
<title><%=title%></title>
<%@ include file="/Header.jsp"%>
<script type="text/javascript">
function checkForm(Form) {
  if (alltrim(Form.customerid.value)=="" && alltrim(Form.customername.value)=="") {
    alert("Please input customer id or customer name!");
    return false;
  }
  Form.sub.value = "SEARCH";
  Form.submit();
}

function customerSelect(Form, ORG_ID) {
  Form.sub.value = "SELECT";
  Form.orgid.value = ORG_ID;
  Form.submit();
}
</script>
</head>
<body bgcolor="#ffffff">

<html:form action="/M3342Action.do" method="post">
 
  <br>
    <html:errors/>

<table style="border:1px; border-spacing: 0px;width:400px;margin-right: auto; margin-left:auto;"    border="1"  class="normal">
  <tr>
    <td nowrap>Customer ID:</td>
    <td><html:text property="customerid" value=""/>
    </td>
  </tr>
  <tr>
    <td nowrap>Customer Name:</td>
    <td><html:text property="customername" value=""/>
    </td>
  </tr>
  <tr>
    <td colspan="2">
      <p align="center">
    <input type="button" name="search" class="buttonleg" value="Search" onclick="checkForm(this.form)"></p></td>
  </tr>
</table>
<br>
  <logic:notEmpty property="customerList" name="M3342ActionForm">
<table style="border:1px; border-spacing: 0px;width:400px"  border="1"  class="normal">
  <tr class="header">
    <td bgcolor="#FFFF00">Customer Name</td>
    <td bgcolor="#FFFF00">Customer ID</td>
    <td bgcolor="#FFFF00">&nbsp;</td>
  </tr>

    <logic:iterate id="item" property="customerList" name="M3342ActionForm">
      <tr>
        <td align="left"><bean:write name="item" property="ORG_ENG_NAME"/></td>
        <td align="left"><bean:write name="item" property="ORG_REG_ID"/></td>
        <td align="center"><input type="button" name="btnSelect" value="Select" onclick="customerSelect(this.form,'<bean:write name="item" property="ORG_ID"/>')"/></td>
        </tr>
      </logic:iterate>
      </table>
  </logic:notEmpty>

<html:hidden property="sub" value=""/>
<html:hidden property="orgid" value=""/>
</html:form>
</body>
</html:html>
