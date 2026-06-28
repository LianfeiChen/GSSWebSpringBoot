
<%@ include file="/Header/TagHeader.jsp"%>
<html>
<%@ include file="/GUSAWeb/web/header/WebHead.jsp"%>

<body class="fix-sidebar">
	<%@ include file="/Header/JQueryValidationHeader.jsp"%>
	<script type="text/javascript">
		
	</script>
	<!-- Preloader -->
	<div class="preloader">
		<div class="cssload-speeding-wheel"></div>
	</div>
	<div id="wrapper">
 
		<%@ include file="/GUSAWeb/web/header/WebTop.jsp"%>
		<%@ include file="/GUSAWeb/web/header/WebLeftNav.jsp"%>
		<!-- page content -->
		

 <div id="page-wrapper">
    <div class="container-fluid">
		<p></p>
                
      
      <!-- .row -->
      <div class="row">
        <div class="col-md-12">
          <div class="white-box">
            <h2 class="m-t-40">SR <label class="lead">${m3344CreateAESRMAForm.rmaId}</label>  is created successfully! </h2>
            <p>Dear Customer ,<br />   Your Service Request has been created successfully. <br /> Please ship out the faulty device to our Service Provider.
                After our service center receives item and confirms it complies with Getac's warranty terms a replacement item will be shipped to you. <br /> </p>
            <hr>
                <h3 class="box-title text-danger">Service Provider Shipping Address :</h3>
	            <div class="table-responsive">
	               <table class="table">
	                <tbody>
	                  <tr>
	                    <td class="col-lg-4"><!-- Contact Name --><mtag:message key="WEB.M3210CREATEPARTSORDERCONFIRMATION.CONTACT_NAME" /></td>
	                    <td>${m3344CreateAESRMAForm.tpmAddress.CONTACT_FIRNAME}</td>
	                  </tr>
	                  <tr>
	                    <td><!-- Contact Phone --><mtag:message key="WEB.M3210CREATEPARTSORDERCONFIRMATION.CONTACT_PHONE" /></td>
	                    <td>${m3344CreateAESRMAForm.tpmAddress.TELEPHONE}</td>
	                  </tr>
	                  <tr>
	                    <td><!--Contact Email  --><mtag:message key="WEB.M3210CREATEPARTSORDERCONFIRMATION.CONTACT_EMAIL" /></td>
	                    <td>${m3344CreateAESRMAForm.tpmAddress.E_MAIL}</td>
	                  </tr>
	                  <tr>
	                    <td><!-- Company Name --><mtag:message key="WEB.M1190GUSAUSERADDRESS.COMPANY_NAME" /></td>
	                    <td>${m3344CreateAESRMAForm.tpmAddress.COMPANY_NAME}</td>
	                  </tr>
					<tr>
						<td> <!-- Country --><mtag:message key="WEB.M1190GUSAUSERADDRESS.COUNTRY" /></td>
						<td>${m3344CreateAESRMAForm.tpmAddress.COUNTRY}</td>
					</tr>
					<tr>
						<td> <!-- Address1 --><mtag:message key="WEB.M1190GUSAUSERADDRESS.ADDRESS_1" /></td>
						<td>${m3344CreateAESRMAForm.tpmAddress.ADDRL1}</td>
					</tr>
					<tr>
						<td> <!-- Address2 --><mtag:message key="WEB.M1110ADDMODIFYBRANCH.ADDRESS_2" /></td>
						<td>${m3344CreateAESRMAForm.tpmAddress.ADDRL2}</td>
					</tr>
					<tr>
						<td> <!-- City --><mtag:message key="WEB.M1190GUSAUSERADDRESS.CITY" /></td>
						<td>${m3344CreateAESRMAForm.tpmAddress.CITY}</td>
					</tr>
					<tr>
						<td> <!-- State/Province --><mtag:message key="WEB.M1190GUSAUSERADDRESS.STATE/PROVINCE" /></td>
						<td> ${m3344CreateAESRMAForm.tpmAddress.STATE}</td>
					</tr>
					<tr>
						<td><!-- Postal code --><mtag:message key="WEB.M3210CREATEPARTSORDERCONFIRMATION.POSTAL_CODE" /></td>
						<td>${m3344CreateAESRMAForm.tpmAddress.POSTCODE}</td>
					</tr>                  
	                
	                </tbody>
	              </table>
	            </div>
           </div>
    
          
        </div>
      </div>
      
      <!-- /.row -->
    </div>
    <!-- /.container-fluid -->
    <footer class="footer text-center"> <!--Copyright &copy; Getac Inc. All rights reserved --><mtag:message key="WEB.CONTACT-APAC.COPRIGHT_RESERVED" /></footer>
  </div>
  <!-- /#page-wrapper -->
		
		
	</div>
	<script type="text/javascript">
		$('#liVeretos').addClass('active');
	</script>
</body>
</html>