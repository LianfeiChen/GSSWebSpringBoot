<%@ include file="/Header/TagHeader.jsp"%> 
<html>
<head>
<title>M3346 Create Getac Video   RMA</title>  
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
			<p>Dear Customer ,
			
			SR <label class="lead">${m3344CreateAESRMAForm.rmaId}</label>  is created successfully for your device ${m3344CreateAESRMAForm.sn}! 
            <br /> Please ship out the faulty device to our Service Provider.
                After our service center receives item and confirms it complies with Getac's warranty terms a replacement item will be shipped to you <br /> </p>
		</div>
	</div>

</body>
</html>
