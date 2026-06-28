<%@ include file="/Header/TagHeader.jsp"%>
<%--
    Document   : M7478
    Created on : 07-Aug-2009, 10:48:59
    Author     : Jaty
--%>

 


<html>
<head>
<script type="text/javascript">

function doReturn(){
      document.all.sub.value = "Web";
	  document.forms[0].target="_self";
	  document.forms[0].action = "${ctx}/m7478Action.do";
	  document.forms[0].submit();
}

</script>
<title>M7478 SP Sale Ship</title>
<%@ include file = "/Header.jsp"%>
</head>
<body >

<html:form action = "/m7478Action" method = "post">

<center>
<html:hidden property="sp_sale_order_id"/>
<html:hidden property="depotName"/>

   <table style="border-spacing: 0px; width: 760px; margin-right: auto; margin-left: auto;"   >
    <tr>
      <td ><b><font size="+2"> Quote Authorized </font></b> <br ><br >
		  <b>Thank you for your order</b><br >
		  <bean:write property="strMessage" name="m7478ActionForm" filter="false"/>

</td>
    </tr>

</table>
    <br>
		<input type="button" name="return" value="Return" class="buttonleg" onclick="doReturn()" >
<html:hidden property="sub" value=""/>
    <br>
</center>


</html:form>
</body>
</html>
