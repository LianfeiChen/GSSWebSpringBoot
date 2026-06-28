
<%@ include file="/Header/TagHeader.jsp"%>
<html>
<c:if test="${isVideo=='true'}">
<%@ include file="/Video/header/WebHead.jsp"%>
</c:if>

<c:if test="${is_KA!='Y' and isVideo!='true'}">
<%@ include file="/GUSAWeb/web/header/WebHead.jsp"%>
</c:if>


<body class="fix-sidebar">
	<%@ include file="/Header/JQueryValidationHeader.jsp"%>
	<script type="text/javascript">
		
	</script>
	<!-- Preloader -->
	<div class="preloader">
		<div class="cssload-speeding-wheel"></div>
	</div>
	<div id="wrapper">
 
<c:if test="${isVideo=='true'}">
		<%@ include file="/Video/header/WebTop.jsp"%>
		<%@ include file="/Video/header/WebLeftNav.jsp"%>
</c:if>
<c:if test="${is_KA!='Y' and isVideo!='true'}">
		<%@ include file="/GUSAWeb/web/header/WebTop.jsp"%>
		<%@ include file="/GUSAWeb/web/header/WebLeftNav.jsp"%>
</c:if>
		<!-- page content -->
		

 <div id="page-wrapper">
    <div class="container-fluid">
		<p></p>
                
      
      <!-- .row -->
      <div class="row">
        <div class="col-md-12">
          <div class="white-box">
            <h2 class="m-t-40"><mtag:message key="WEB.M3340CREATEPACRMASUCCESS.RMA" /> <!-- RMA --><label class="lead">${m3344CreateAESRMAForm.rmaId}</label> <!--is created successfully! --><mtag:message key="WEB.M3210CREATEPARTSORDERSUCCESS.IS_CREATED_SUCCESSFULLY" /></h2>
            
            <p>
            	<!-- Dear Customer --><mtag:message key="WEB.M3344CREATEAESRMASUCCESS.DEAR_CUSTOMER" />,<br />
            	<c:if test="${m3344CreateAESRMAForm.isApprove}">
					<c:if test="${m3344CreateAESRMAForm.rmaType=='2'}">
					<!-- swap RMA -->
		            Your RMA Requested has been created successfully. <br />Please ship out the faulty item. And Our service provider will ship out a
					good item to you when the faulty item is received.
					</c:if>
					<c:if test="${m3344CreateAESRMAForm.rmaType=='1'}">
					<!-- Repair RMA -->
		            Your RMA Requested has been created successfully. <br />Please ship out the faulty item.
		            We will return  your item when it is repaired.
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
            		<mtag:message key="WEB.M3344CREATEAESRMASUCCESS.RMA" /> 
		            <!--  Your RMA Requested has been created successfully. <br /> Our service provider will ship out a
					good item to you with a return label.<br /> Please ship out the faulty item once you receive the good one using the
					label provided. -->
					</c:if>
					
				</c:if>
            	<c:if test="${not m3344CreateAESRMAForm.isApprove}">
            		<mtag:message key="WEB.M3344.AES.RMA.REGISTER.SUCCESS.MESSGAE" /> 
            		<!-- Your Service Request Requested has been created successfully. Our service provider will <b>check the request and process it ASAP.</b> -->
            	</c:if>
				<br>
			</p>
            <hr>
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