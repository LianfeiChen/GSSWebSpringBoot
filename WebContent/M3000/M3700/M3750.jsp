<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic" %>
<html:html>
<head>
<%@ include file="/Header.jsp"%>
<title>RMA Shipping Address Modify</title>
</head>
<script type="text/javascript">
    function doSearch(){
      if (alltrim(document.all.rmano.value) == "" ) {
          alert ('Please input RMA No!');
      } else{
          document.forms[0].submit();
      }
    }
    function showRmaDetail(value){
      window.open("/MSS/M8000/M8120/M8120_rmadetail.jsp?rma_line_sys_id="+value);
    }
    function doModify(value,form){
		form.rmano.value=value;
		form.sub.value = "LAYOUT_ADDRESS_FORM";
		form.submit();
    }
</script>

<body onload="document.forms[0].rmano.focus();">
<html:form action="m3750Action" method="post">
<center>

<p>
<table BORDER='1' style="border-spacing: 0px; width: 760px; margin-right: auto; margin-left: auto;"   class="normal">
  <tr>
     <td width="25%" class="label">RMA No.</td>
	 <td width="25%" class="field">
	 <input type="text" class="fieldinput" name="rmano" value="">
	 </td>
  </tr>
</table>
<p align="center">
<input type="button" class="buttonleg" value="Search" onClick = "doSearch()"/>
<input type="hidden" name="sub" value="SERACH_RMA"/>
</p>
<table BORDER='1' style="border-spacing: 0px; width: 760px; margin-right: auto; margin-left: auto;"  class="normal">
  <tr class="subheading">
	 <td width="100" nowrap>RMA No.</td>
	 <td width="100" nowrap>WO No.</td>
	 <td width="160" nowrap>Customer Model</td>
	 <td width="160" nowrap>S/N</td>
	 <td width="135" nowrap>RMA Approved Date</td>
	 <td width="70" nowrap>&nbsp;</td>
  </tr>
  <c:if test="${not empty m3750ActionForm.rmaList}">
  <c:forEach items="m3750ActionForm.rmaList" var="hashM3750" >
	  <tr>
     <td><a href="#" onclick="showRmaDetail('${hashM3750.RMA_LINE_SYS_ID}');return false;">
		 ${hashM3750.RMA_LINE_SYS_ID}</a></td>
     <td>${hashM3750.CUSTOMER_DEF_RMA}</td>
     <td>${hashM3750.CUSTOMER_MODEL}</td>
     <td>${hashM3750.CUSTOMER_SN}</td>
     <td>${hashM3750.APPROVE_DATE}</td>
     <td><input type="button" value="Modify" class="buttonleg" onClick="doModify('${hashM3750.RMA_LINE_SYS_ID}',this.form);"></td>
	 </tr>
  </c:forEach>
  </c:if>

</table>
</center>
</html:form>
</body>
</html:html>
