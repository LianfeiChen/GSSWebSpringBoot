<%@ include file="/Header/TagHeader.jsp"%>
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
 
<html:html>
<head>
  <script type='text/javascript' src='${ctx}/dwr/interface/M3342DWRBean.js'></script>
  <script type='text/javascript' src='${ctx}/dwr/engine.js'></script>
  <script type='text/javascript' src='${ctx}/dwr/util.js'></script>
  <script type="text/javascript">
  function searchSerialNumber(sn) {

    if (sn != "") {
      sn = new String(sn);
      sn = sn.toUpperCase();
      DWREngine.setAsync(false);
      M3342DWRBean.getSNInfo(sn, callback);
    }
    else
    {
      document.getElementById("modelDesc").innerHTML = "";
      document.getElementById("partNumber").innerHTML = "";
    }
  }

  function callback(vRet) {
    if(vRet==null)
    {
      alert("Can not find part number.\n Please check your Serial Number!");
      document.getElementById("modelDesc").innerHTML = "";
      document.getElementById("partNumber").innerHTML = "";
      return false;
    }
    DWRUtil.setValue('partNumber', vRet.PART_NO);
    document.all.partNo.value = vRet.PART_NO;
    var pn = vRet.PART_NO;
    if (pn == null) {
      return false;
    }
    M3342DWRBean.getModelInfo(pn, callmodel);
  }

  function callmodel(vRet) {
    if(vRet==null)
    {
      document.getElementById("modelDesc").innerHTML = "";
      return false;
    }
    DWRUtil.setValue('modelDesc', vRet.COM_PART_DESC);
    document.all.model.value = vRet.COM_MODEL_ID;
    DWREngine.setAsync(true);
  }
   </script>
<title>M3342 Web RMA Apply</title>
<!--css -->
<%@ include file="/Header/StyleJSHeader.jsp"%>
         
<script type="text/javascript">
  function selectContact(Form, ORG_ID) {
    Form.sub.value = "CONTACT";
    Form.orgid.value = ORG_ID;
    Form.submit();
  }

  function submitApplication(Form) {
    if (alltrim(Form.serialNumber.value)=="" || alltrim(Form.symptomDesc.value)=="") {
      alert("Please input serialNumber and symptomDesc!");
      return false;
    }
    Form.sub.value = "SUBMIT";
    Form.submit();
  }
</script>
</head>
<body bgcolor="#ffffff">
<!-- page header -->            
 <%@ include file="/Header/cssBodyHeader.inc"%>
<html:form action="M3342Action" method="post">

    <html:errors/>

<table border="1" style=" border-spacing: 0px; width: 760px; margin-right: auto; margin-left: auto;"  class="normal">
  <caption class="subheading">Ship To Information<font color="red">*</font></caption>
  <tr>
    <td class="label2" width="30%" align="right">Contact Person:</td>
    <td><html:select property="contact" onchange="selectContact(this.form, this.value)">
    <html:options property="contactListValues" labelProperty="contactListLabels"/></html:select></td>
    <html:hidden  name="M3342ActionForm" property="addrSysId"/>
  </tr>
  <tr>
    <td class="label2" width="30%" align="right">Address Line 1:</td>
    <td width="40%" align="left">${M3342ActionForm.addressLine1}</td>
  </tr>
  <tr>
    <td class="label2" width="30%" align="right">Line 2:</td>
    <td width="40%" align="left">${M3342ActionForm.addressLine2}</td>
  </tr>
  <tr>
    <td class="label2" width="30%" align="right">District:</td>
    <td width="40%" align="left">${M3342ActionForm.district}</td>
  </tr>
  <tr>
    <td class="label2" width="30%" align="right">City/Zip:</td>
    <td width="40%" align="left">${M3342ActionForm.cityZip}</td>
  </tr>
  <tr>
    <td class="label2" width="30%" align="right">State/Province:</td>
    <td width="40%" align="left">${M3342ActionForm.stateProvince}</td>
  </tr>
  <tr>
    <td class="label2" width="30%" align="right">county/Country:</td>
    <td width="40%" align="left">${M3342ActionForm.countyCountry}</td>
  </tr>
</table>
<p></p>
<table border="1" style="border-spacing: 0px; width: 760px; margin-right: auto; margin-left: auto;"   class="normal">
  <caption class="subheading">Return Material Authorization Detail: <html:hidden property="nbRadio" value="rugged"/></caption>
  <tr>
    <td class="label2" width="30%" align="right"><font color="red">*</font>Getac Serial Number:</td>
    <td width="40%" align="left"><html:text property="serialNumber" style="BACKGROUND-COLOR:yellow" maxlength="50" onchange="searchSerialNumber(this.value)"></html:text></td>
  </tr>
  <tr>
    <td class="label2" width="30%" align="right">Customer Ref Number:</td>
    <td width="40%" align="left"><html:text property="trackingNumber" maxlength="20"></html:text></td>
  </tr>
  <tr>
    <td class="label2" width="30%" align="right">Getac Part Number:</td>
    <td class="field2" width="40%" id="partNumber"></td>
  </tr>
  <tr>
    <td class="label2" width="30%" align="right">Getac Model:</td>
    <td class="field2" width="40%" id="modelDesc"></td>
  </tr>
  <tr>
    <td class="label2" width="30%" align="right"><font color="red">*</font>Symptom Description:<br>
    <font color="red" size="-1">(Length &lt;=200)</font></td>
    <td width="40%" align="left"><html:textarea property="symptomDesc"></html:textarea></td>
  </tr>
  <tr>
    <td class="label2" width="30%" align="right">Remark:<br>
    <font color="red" size="-1">(Length &lt;=400)</font></td>
    <td width="40%" align="left"><html:textarea property="remark"></html:textarea></td>
  </tr>
</table>
<p></p>
<table border="1" style="border-spacing: 0px; width: 760px; margin-right: auto; margin-left: auto;"   class="normal">
	<caption class="subheading">Accessory:</caption>
  
  <tr>
    <td><html:checkbox property="acc" value="cpu">CPU</html:checkbox>&nbsp;
    <html:checkbox property="acc" value="pcmcia">PCMCIA</html:checkbox>&nbsp;
    <html:checkbox property="acc" value="ddr">DDR</html:checkbox>&nbsp;
  	<html:checkbox property="acc" value="hard">Hard Drive</html:checkbox>&nbsp;
	<html:checkbox property="acc" value="os">OS</html:checkbox>&nbsp;
	<html:checkbox property="acc" value="odd">ODD</html:checkbox>&nbsp;
	<html:checkbox property="acc" value="ada">ADA</html:checkbox>&nbsp;
	<html:checkbox property="acc" value="battery">Battery</html:checkbox><br>
	
	<font color="red"><b>Do not send in accessory kit or peripheral devices. Getac will not be held responsible for such items.</b></font><br>
	<html:checkbox property="other" onclick="document.all.textOther.disabled=!this.checked; ">Other:</html:checkbox>
	<html:text property="textOther" size="40" disabled="true">
</html:text></td>
  </tr>
</table>
<br>
<div style="text-align:center">
  <input type="button" name="btnSubmitApplication" value="Submit Application" class="buttonleg" onclick="submitApplication(this.form)" />
  </div>
<br>
  <html:hidden property="sub" value=""/>
  <html:hidden property="orgid" />
  <html:hidden property="model" value=""/>
  <html:hidden property="partNo" value=""/>
</html:form>
 <%@ include file="/Header/cssBodyFooter.inc"%>

</body>
</html:html>
