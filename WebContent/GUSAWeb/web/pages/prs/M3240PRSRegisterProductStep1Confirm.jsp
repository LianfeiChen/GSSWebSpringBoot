
<%@ include file="/Header/TagHeader.jsp"%>
<html>
<%@ include file="/GUSAWeb/web/header/PRSWebHead.jsp"%>


<body class="fix-sidebar">
	<%@ include file="/Header/JQueryValidationHeader.jsp"%>
	<script  type="text/javascript" src="${ctx}/scripts/utils.js?ver=1.3"></script>
	
	<script type="text/javascript">
	function 	goBack(){
		//history.back();
		$('#method').val('init');
		$('form')[0].submit();
	}	
	</script>

 
	<!--Middle Container-->
 <div class="content_group">
  <div class="content_center">

   <div class="middle_container">
    <div class="main" style="min-height: 646px;">

     <div class="fullsize_part">
      <h3 class="big_title"><mtag:message key="WEB.PRS.PRODUCT_REGISTRATION"/></h3>

     </div>
     
     <!-- display menu nav-->
     <c:set var="activePSSMenu" value="1" />
     <%@ include file="/GUSAWeb/web/header/PRSMenuNav.jsp"%> 

     <html:form action="/m3240PRSRegisterProductAction.do" styleId="m3240PRSRegisterProductForm"
      styleClass="form-horizontal form-inline" method="post" onsubmit="disableAllButtons();return true;">

      <div class="block_with_border">
       <h2 class="big_title"><mtag:message key="WEB.PRS.CONFIRM_STEP1_SUMMARY"/></h2>
       <p><mtag:message key="WEB.PRS.CONFIRM_STEP1_DETAIL"/></p>



      </div>
      <div class="block_with_border">

       <div class="row">
        <label><mtag:message key="WEB.CustomerName"/>*</label>
        <h2>${m3240PRSRegisterProductForm.shiptoCompanyName}</h2>

       </div>
       <!--div class="row">
        <label><mtag:message key="WEB.PRS.DUNS"/></label>
        <h2>898900181</h2>
       </div-->
       <div class="row">
        <label><mtag:message key="WEB.Firstname"/>*</label>
        <h2>${m3240PRSRegisterProductForm.shiptoFirstname}</h2>
       </div>
       <div class="row">
        <label><mtag:message key="WEB.Surname"/></label>
        <h2>${m3240PRSRegisterProductForm.shiptoSurname}</h2>
       </div>
       <div class="row">
        <label><mtag:message key="WEB.PRS.EMAIL_ADDRESS"/>*</label>
        <h2>${m3240PRSRegisterProductForm.emailAddress}</h2>
       </div>
       <div class="row">
        <label><mtag:message key="WEB.PRS.Phone"/>*</label>
        <h2>${m3240PRSRegisterProductForm.shiptophone}</h2>
       </div>

       <div class="row">
        <label><mtag:message key="WEB.PRS.Job"/></label>
        <h2><c:if test="${not empty m3240PRSRegisterProductForm.job}">
        	<mtag:message key="SELECT.PRS_JOB.${m3240PRSRegisterProductForm.job}"/> 
        	</c:if></h2>
       </div>

       <div class="row">
        <label><mtag:message key="WEB.Country"/>*</label>
        <h2>${m3240PRSRegisterProductForm.shiptocountry} </h2>
       </div>

       <div class="row">
        <label><mtag:message key="WEB.StateProvince"/></label>
        <h2>${m3240PRSRegisterProductForm.shiptoState}</h2>
       </div>

       <div class="row">
        <label><mtag:message key="WEB.City"/></label>
        <h2>${m3240PRSRegisterProductForm.shiptocity}</h2>
       </div>

       <div class="row">
        <label><mtag:message key="WEB.Address"/></label>
        <h2>${m3240PRSRegisterProductForm.shiptoaddr}</h2>
       </div>

       <div class="row">
        <label><mtag:message key="WEB.PRS.Vertical"/>*</label>
        <h2><mtag:message key="SELECT.PRS_VERTICAL_MARKET.${m3240PRSRegisterProductForm.verticalMarket}"/></h2>
       </div>

       <div class="row">
        <label><mtag:message key="WEB.PRS.ContactPreference"/></label>
        <h2><c:if test="${not empty m3240PRSRegisterProductForm.contactPreference}">
        	<mtag:message key="SELECT.CONTACT_PREFERENCE.${m3240PRSRegisterProductForm.contactPreference}"/>
        	</c:if>
        	</h2>
       </div>
       
       <div class="row">
            <button type="button" class="btn orange mt20" onclick="goBack();"><mtag:message key="WEB.Back"/></button> &nbsp;
       		<button type="submit" class="btn orange mt20"><mtag:message key="WEB.PRS.CONFIRM_SUBMIT"/></button>
       
       </div>
       

      </div>
		<!--save info-->
		<html:hidden  property="emailAddress" />
		<html:hidden  property="password" />
		<html:hidden  property="shiptoCompanyName" />
		<html:hidden  property="shiptoFirstname" />
		<html:hidden  property="shiptoSurname" />
		<html:hidden  property="shiptophone" />
		<html:hidden  property="job" />
		<html:hidden  property="shiptocountry" />
		<html:hidden  property="txtShiptoProvince" />
		<html:hidden  property="shiptoState" />
		<html:hidden  property="shiptocity" />
		<html:hidden  property="shiptoaddr" />
		<html:hidden  property="verticalMarket" />
		<html:hidden  property="contactPreference" />
		<html:hidden  property="recvNews" />
		
		<input type="hidden" name="method" id="method" value="confirmContact"/>
		<html:hidden property="shiptoAddrSysId" />
     </html:form>
    </div>
   </div>
  </div>
 </div>





</body>
</html>