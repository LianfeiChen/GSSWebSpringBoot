<!-----------------------------------------------
/**
 * <p>Copyright: 2004年8月27日</p>
 * <p>Company: Mitac</p>
 * @author ：Ivan.xie
 * <p>Description: Successful page</p>
 * @version 1.0
 **/
------------------------------------------------->
<%@ page contentType="text/html; charset=UTF-8" %>
<%@taglib uri="/WEB-INF/mitac-tag.tld" prefix="mtag"%>
<html>
<head>
<title>M3750 RMA <mtag:message key="WEB.Repair.ShipAddModify"/></title>
<%@ include file="/Header.jsp"%>
</head>
<body>
<form action="/MSS/M3000/M3700/M3750.jsp" method="post">

<p>
<table style="border: 0px; border-spacing: 0px; width: 760px; margin-right: auto; margin-left: auto;" class='normal'>
  <tr>
        <td align="center" ><mtag:message key="WEB.AddrModify.Successful"/></td>
  </tr>
 </table>
</form>
</body>
</html>
