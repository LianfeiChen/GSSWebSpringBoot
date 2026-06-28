<%@ page contentType="text/html; charset=UTF-8" %>
<html>
<head>
<title>
M3347_error
</title>
</head>
<body bgcolor="#ffffff">
<h1>
 <%
    String err_type = request.getAttribute("err_type")==null ? "" : (String)request.getAttribute("err_type");
    String shipping_address_id=request.getAttribute("shipping_address_id")==null ? "" :(String)request.getAttribute("shipping_address_id");
    String type=request.getParameter("type");
    String new_city = request.getAttribute("new_city")==null ? "" : (String)request.getAttribute("new_city");
    String zip_from = request.getAttribute("zip_from")==null ? "" : (String)request.getAttribute("zip_from");
    String zip_to = request.getAttribute("zip_to")==null ? "" : (String)request.getAttribute("zip_to");
   session.setAttribute("new_city",new_city);
   session.setAttribute("zip_from",zip_from);
   String errcolorcity = "";
   String errcolorzip = "";
   String action_name = request.getAttribute("action_name")==null ? "" : (String)request.getAttribute("action_name");


    %>
 <SCRIPT type="text/javascript">

    <%if("".equals(err_type)){
      if(type.equals("2")){
    %>
  alert("Database operation successful,but send mail failed.");
   history.back();
   <%
      }else{
    %>
  alert("Database operation failure,please contact administator or try again.");
   <%
      if(type.equals("1")){
    %>
   history.back();
   <%
      }else{
   %>
   window.location.href="M3000/M3300/M3343_shipmodify.jsp?shipping_add_id=<%=shipping_address_id%>&status=1";
   <%
      }
      }}else{
   %>
   <%
      if("cityerr".equals(err_type)){
      errcolorcity = "red";
      %>
     <%if(!"".equals(new_city)){%>
      alert("city_name is wrong,is this city?<%=new_city%>");
      <%}else{%>
       alert("city_name is wrong!");
      <%}%>

<%}
     if("ziperr".equals(err_type)){
     errcolorzip = "red";
     if((!"".equals(zip_from))&&(!"".equals(zip_to))){%>
     alert("zip is wrong,is zip from <%=zip_from%> to <%=zip_to%>");
     <%}else{%>
     alert("zip is wrong!");
     <%}%>

     <%}%>
   <%if("M3343shipAction".equals(action_name)){%>
     window.location.href="M3000/M3300/M3343_shipmodify.jsp?shipping_add_id=<%=shipping_address_id%>&new_city=<%=new_city%>&zip_from=<%=zip_from%>&errcolorcity=<%=errcolorcity%>&errcolorzip=<%=errcolorzip%>&status=1";
 <%}%>



 <%}%>

</SCRIPT>
</h1>
</body>
</html>
