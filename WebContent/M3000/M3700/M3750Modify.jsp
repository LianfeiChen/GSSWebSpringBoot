<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic" %>
<%@taglib uri="/WEB-INF/mitac-tag.tld" prefix="mtag"%>
<html:html>
<head>
<%@ include file="/Header.jsp"%>
<!--css -->
<%@ include file="/Header/StyleJSHeader.jsp"%>

<title>RMA Shipping Address Modify</title>
</head>
<script  type="text/javascript">
	function checkForm(Form)
	{
		if(alltrim(Form.addr1.value)=="")
		{
			alert("Please input address line 1!");
			Form.addr1.focus();
			return false;
		}
		else if(alltrim(Form.city.value)=="")
		{
			alert("Please input city!");
			Form.city.focus();
			return false;
		}
		else if(alltrim(Form.firstname.value)=="")
		{
			alert("Please input first name!");
			Form.firstname.focus();
			return false;
		}
		else if(alltrim(Form.tel.value)=="")
		{
			alert("Please input tel!");
			Form.tel.focus();
			return false;
		}
		else if(alltrim(Form.zip.value)=="")
		{
			alert("Please input Postcode/Zip!");
			Form.zip.focus();
			return false;
		}
		return true;
	}
</script>

<body>
<!-- add header  -->
<%@ include file="/Header/cssBodyHeader.inc"%>
<div class="search_form_block">
<html:form action="m3750Action" method="post" onsubmit="return checkForm(this)">
	<bean:define id="shipAddr" name="m3750ActionForm" property="shipAddr"/>
<center>

<table style="border: 0px; border-spacing: 0px; width: 760px; margin-right: auto; margin-left: auto;"    class="normal">
  <tr>
    <td width="25%" class="label"><mtag:message key="WEB.CustomerName"/>:</td>
	<td width="25%" class="field"><bean:write name="shipAddr" property="ORG_ENG_NAME"/>
         <input class="fieldInput" type="hidden" name="custSysId" value="<bean:write name="shipAddr" property="ORG_ID"/>">
         <input class="fieldInput" type="hidden" name="rmano" value="<bean:write name="shipAddr" property="RMA_LINE_SYS_ID" />">
	</td>
	<td width="25%" class="label"><mtag:message key="WEB.AddrModify.ShipComName"/>:</td>
	<td width="25%" class="field">
	<input class="fieldInput" type="text" name="companyName" value="<bean:write name="shipAddr" property="COMPANY_NAME"/>">
	</td>
  </tr>
  <tr>
	<td width="25%" class="label"><font color="red">*</font><mtag:message key="WEB.AddressLine1"/>:</td>
	<td width="25%" class="field">
	<input class="fieldInput" type="text" name="addr1" value="<bean:write name="shipAddr" property="ADDRL1"/>">
	</td>
    <td width="25%" class="label"><mtag:message key="WEB.AddressLine2"/>:</td>
	<td width="25%" class="field">
	<input class="fieldInput" type="text" name="addr2" value="<bean:write name="shipAddr" property="ADDRL2"/>">
	</td>
  </tr>
  <tr>
	<td width="25%" class="label"><font color="red">*</font><mtag:message key="WEB.City"/>:</td>
	<td width="25%" class="field">
	<input class="fieldInput" type="text" name="city" value="<bean:write name="shipAddr" property="CITY"/>">
	</td>
	<td width="25%" class="label"><mtag:message key="WEB.County"/>:</td>
	<td width="25%" class="field">
	<input class="fieldInput" type="text" name="county" value="<bean:write name="shipAddr" property="COUNTY"/>">
	</td>
        
  </tr>
  <tr>
	<td width="25%" class="label"><mtag:message key="WEB.StateProvince"/>:</td>
	<td width="25%" class="field">
	<input class="fieldInput" type="text" name="state" value="<bean:write name="shipAddr" property="STATE"/>">
	</td>
	<td width="25%" class="label"><font color="red">*</font><mtag:message key="WEB.Postcode"/>:</td>
	<td width="25%" class="field">
	<input class="fieldInput" type="text" name="zip" value="<bean:write name="shipAddr" property="POSTCODE"/>">
	</td>
  </tr>
  <tr>
    <td width="25%" class="label"><font color="red">*</font><mtag:message key="WEB.Country"/>:</td>
	<td width="25%" class="field">
		<html:select property="country"  styleClass="fieldInput">
			<html:options  property="countryList" labelProperty="countryList" />
		</html:select>
	</td>
  </tr>
  <tr>
    <td width="25%" class="label"><font color="red">*</font><mtag:message key="WEB.AddrModify.ConFirName"/>:</td>
	<td width="25%" class="field">
	<input class="fieldInput" type="text" name="firstname" value="<bean:write name="shipAddr" property="CONTACT_FIRNAME"/>">
	</td>
	<td width="25%" class="label"><mtag:message key="WEB.AddrModify.ConSurName"/>:</td>
	<td width="25%" class="field">
	<input class="fieldInput" type="text" name="surname" value="<bean:write name="shipAddr" property="CONTACT_SURNAME"/>">
	</td>
  </tr>
  <tr>
    <td width="25%" class="label"><font color="red">*</font><mtag:message key="WEB.AddrModify.ConTel"/>:</td>
	<td width="25%" class="field">
	<input class="fieldInput" type="text" name="tel" value="<bean:write name="shipAddr" property="TELEPHONE"/>">
	</td>
	<td width="25%" class="label"><mtag:message key="WEB.Fax"/>:</td>
	<td width="25%" class="field">
	<input class="fieldInput" type="text" name="fax" value="<bean:write name="shipAddr" property="FAX"/>">
	</td>
  </tr>
  <tr>
    <td width="25%" class="label"><mtag:message key="WEB.Email"/>:</td>
	<td width="25%" class="field">
	<input class="fieldInput" type="text" name="email" value="<bean:write name="shipAddr" property="E_MAIL"/>">
	</td>
  </tr>
 
</table>
<p align="center"><br/>
	<input  type="hidden" name="sub" value="UPDATE_SHIP_ADDRESS"/>
<input  type="submit" class="buttonleg" value="Submit" >&nbsp;
</p>
</center>
</html:form>
</div>
<!-- add footer -->
 <%@ include file="/Header/cssBodyFooter.inc"%>       
</body>
</html:html>
