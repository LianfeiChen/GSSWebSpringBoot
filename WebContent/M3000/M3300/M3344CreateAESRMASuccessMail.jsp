<%@ include file="/Header/TagHeader.jsp"%> 
<html>
<head>
<title>M3344 Create Getac Video AES RMA</title>  
<link rel="stylesheet" href="http://rma.getac.com/WEB/css/bootstrap.css">

<!-- Optional theme -->
<link rel="stylesheet" href="http://rma.getac.com/WEB/css/bootstrap-theme.css">

<link rel="stylesheet" href="http://rma.getac.com/WEB/css/bootstrap-getac.css"> 

<style type="text/css">
table {
	width: 600px !important;
}
td.labelColumn
{
	white-space: nowrap;
}
.table-bordered {
	border: 1px solid #dd0000;
}

.table-bordered>thead>tr>th, .table-bordered>tbody>tr>th,
.table-bordered>tfoot>tr>th, .table-bordered>thead>tr>td,
.table-bordered>tbody>tr>td, .table-bordered>tfoot>tr>td 
{
	border-width: 0px;
}

.mytext
{
	line-height: 27px;
}

</style>


</head>
<body>

	<div class="container">
		<div>
			<img src="http://rma.getac.com/WEB/images/logos/Getac.png" />
		</div>
		<div class="mytext">
			Getac Product Service Request<br>
			
            <c:if test="${m3344CreateAESRMAForm.isApprove}">


                <c:if test="${m3344CreateAESRMAForm.rmaType=='2'}">
                    <!-- swap RMA -->
                    Your RMA Requested has been created successfully. <br />Please ship out the faulty item. And Our service provider will ship out a
                    good item to you when the faulty item is received.
                </c:if>
                <c:if test="${m3344CreateAESRMAForm.rmaType=='1'}">
                    <!-- Repair RMA -->
                    Your RMA Requested has been created successfully. <br />Please ship out the faulty item.
                    We will return   your item when it is repaired.
                </c:if>

                <c:if test="${m3344CreateAESRMAForm.rmaType=='2' or m3344CreateAESRMAForm.rmaType=='1'}">
                      <blockquote>
                      <p><!-- Ship to:  --><mtag:message key="WEB.M3340CREATEPACRMASUCCESS.SHIP_TO" />
                            ${m3344CreateAESRMAForm.tpmAddress.COMPANY_NAME}<br>
                            <c:if test="${not empty m3344CreateAESRMAForm.tpmAddress.ADDRL1}">
                                <B>${m3344CreateAESRMAForm.tpmAddress.ADDRL1}</B><BR>
                            </c:if>
                            <c:if test="${not empty m3344CreateAESRMAForm.tpmAddress.ADDRL2}">
                                <B>${m3344CreateAESRMAForm.tpmAddress.ADDRL2}</B> <BR>
                            </c:if>
                            <c:if test="${not empty m3344CreateAESRMAForm.tpmAddress.CITY or not empty m3344CreateAESRMAForm.tpmAddress.POSTCODE or not empty m3344CreateAESRMAForm.tpmAddress.STATE}">
                                <B>${m3344CreateAESRMAForm.tpmAddress.CITY}&nbsp;${m3344CreateAESRMAForm.tpmAddress.STATE}&nbsp;&nbsp;${m3344CreateAESRMAForm.tpmAddress.POSTCODE}</B> <BR>
                            </c:if>
                            <c:if test="${not empty m3344CreateAESRMAForm.tpmAddress.COUNTRY}">
                                <B>${m3344CreateAESRMAForm.tpmAddress.COUNTRY}</B> <BR>
                            </c:if>
                      </p>
                    </blockquote>

                </c:if>
                <c:if test="${m3344CreateAESRMAForm.rmaType!='2' and m3344CreateAESRMAForm.rmaType!='1'}">
                    <!-- AES RMA -->
                    We have received your request for product service.
                    <br /> Our service provider will ship out a good item to you with a return label.<br/>
                        Please ship out the faulty item once you receive the good one using the label provided.<br>
                </c:if>
			</c:if>
            <c:if test="${not m3344CreateAESRMAForm.isApprove}">
				Your Service Request has been created successfully. Our service provider will <b>check the request and process it ASAP.</b><br>
			</c:if>
		</div>
		<div>
			<br>
			 
		</div>
		<br>
		<div class="mytext">Please contact a Getac Video Solutions Service Representative at  833-820-5172 if you have any questions regarding this
			process.<br/>Thank you.</div>



	</div>

</body>
</html>
