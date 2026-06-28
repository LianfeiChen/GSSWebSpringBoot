<%@ include file="/Header/TagHeader.jsp"%>
<html >

<head>
<meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
<title></title>
</head>

<body>
Dear ${M1110ActionForm.customer_name}<br />
<br />
You have registered below serial numbers successfully.<br> <br/>

<table border="1"  style="border-collapse: collapse; border-spacing: 0px; line-height: 16px; outline: none; display: table;">
    <tr style="background-color:orange">
    <td>Serial Number</td>
    <td>Model</td>
    <td>OTS Tracking Number</td>
    </tr>


    <c:forEach items="${M1110ActionForm.registeredSNList}" var="item"  > 
        <tr>
        <td>${item.SERIAL_NUMBER}</td>
        <td>${item.MODEL}</td>
        <td>${item.OTS_TRACKING_NUMBER}</td>
        </tr>
    </c:forEach>
</table>


<br/>

Best Regards,
<br />
<br />
Getac Ltd

</body>
</html>


