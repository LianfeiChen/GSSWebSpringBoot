<%@ include file="/Header/TagHeader.jsp"%>
<html>
<head>
<title></title>
<%@ include file="/Header/StyleJSHeader.jsp"%>
<%--
    Document   : M7476
    Created on : 07-Aug-2011, 10:48:59
    Author     : Jaty
--%>
 

<script type="text/javascript">

function doReturn(){
      document.all.sub.value = "doSearchByPn";
   document.forms[0].target="_parent";
   document.forms[0].submit();
}
 

</script>

</head>
<body >

<html:form target="quoteFrame" action = "/m7476Action" method = "post">

<center>
<br>
   <table style="border-spacing: 0px; width: 660px; margin-right: auto; margin-left: auto;"  >
    <tr>
      <td ><b><font size="+2"> Quote Completed </font></b> <br ><br >
    <b>Thank you for your order: ${m7476ActionForm.sp_sale_order_id}</b><br >
    ${m7476ActionForm.strMessage}

</td>
    </tr>

</table>
    <br>
  <input type="button" name="return" value="Return" class="buttonleg" onclick="doReturn()">
    <br>
</center>
    <html:hidden property="sub" value="" />

</html:form>
</body>
</html>
