<%@ include file="/Header/TagHeader.jsp"%>
<%@ page import="com.mitac.struts.MSSAction" %>
<%@ page import="com.mitac.utils.ConfigSet" %>
<html>
<%@ include file="/GUSAWeb/web/header/PRSWebHead.jsp"%>
<%
MSSAction.getLang(request, session);
ConfigSet cs = new ConfigSet();
String SUPPORT_SITE_URL = ConfigSet.IS_LIVE_SERVER?
    cs.getConfig("LIVE_SUPPORT_URL"):
    cs.getConfig("TEST_SUPPORT_URL");
request.setAttribute("SUPPORT_SITE_URL", SUPPORT_SITE_URL);    
%>

<body class="fix-sidebar">
     
	<%@ include file="/Header/JQueryValidationHeader.jsp"%>
	<%@ include file="/Header/JQuerySelectBox.jsp"%>
	<script  type="text/javascript" src="${ctx}/scripts/utils.js?ver=1.3"></script>
     <!-- Modal -->
     <link href="${ctx}/GUSAWeb/web/css/modal.css" rel="stylesheet" type="text/css" />
    <c:if test="${TAG_LANG=='en'}">
		<script type="text/javascript" src="${ctx}/GUSAWeb/web/js/modal.js"></script>
	</c:if>
		
	<style type="text/css">
	select.chzn-select{
		width:410px;
	}
	input.custom_checkbox{
		appearance: none;
		-moz-appearance: none; /* Firefox */
		-webkit-appearance: none; /* Safari and Chrome */
	}
 
	</style>
	<script type="text/javascript">
    /*Choose contact method*/
    $(document).ready(function(){
	    $('.contact_methods .custom_checkbox').bind('click', function () {
	    	restyleCheckbox(this);
	        //$(this).parents('tr').find('.custom_checkbox').removeClass('checked');
	        //$(this).addClass('checked');
	        var isDisabled= !this.checked;//(this.id=='disagreedDiv');
	        $('#btnSubmitContact').prop('disabled',isDisabled);
	    });
	    
	    //init user name
	    checkUsername($('#emailAddress').val());
	    //start validate engine
	    $('#m3240PRSRegisterProductForm').validationEngine();
	    
	    //init address controls
		$("input[type='text'],#shiptocountry,#shiptoState").each(function() {
			this.oldValue = this.value;//init old value 
		});
	    
	    //change contact us hyperlink
	    var lang = "${TAG_LANG}";
	    if(lang && lang!="en")
	    	$('a[href="http://us.getac.com/contact/contact.html"]').attr("href","http://"+lang+".getac.com/contact/contact.html");
    });
    
    //check email address
	function checkUsername(username) {
    	//hide login
    	showLoginDiv(false);
    	//don't need to check username if it is already logged in
    	if('${com_sys_id}'){
    		//make email readonly
    		$('#emailAddress').prop('readonly',true);
    		return;
    	}
    	if(!username)
    		return;
		var param = {
				method : "checkUsername",
				username: username
			};
		var setUserInfo=function(vResult){
			if(vResult.success && "" != vResult.data)
				//show login
				showLoginDiv(true);
		}
		callJQueryAjax("commonAjaxAction.do", param, setUserInfo, "Fail to verify username!" );
	}
    function showLoginDiv(  isShowLogin)
    {
    	if(isShowLogin){
    		$('#loginDiv').show();
    		$('#customerRegisterDiv').hide();
    		$('#customerConfirmDiv').hide();
    	}
    	else{
    		$('#loginDiv').hide();
    		$('#customerRegisterDiv').show();
    		$('#customerConfirmDiv').show();
    	}
    }
    
    //login, then go to next page
	function login(){
		$('#method').val('login');
		$('#m3240PRSRegisterProductForm')[0].submit();
		disableAllButtons();
	} 
    
    //submit contact info
    function submitContact(){
    	$('select.chzn-select').show();
    	var checkSuc=$('#m3240PRSRegisterProductForm').validationEngine('validate');
    	$('select.chzn-select').hide();
    	if(checkSuc){
    		//check if any fields are changed
    		var isChanged = false;
    		$("input[type='text'],#shiptocountry,#shiptoState").each(function() {
    			if(this.oldValue != this.value){
    				isChanged = true;
    				return false;//stop loop
    			}
    		});
    		if(isChanged){
    			//address has been changed, clear it
    			$('#shiptoAddrSysId').val('');
    		}
    		$('#method').val('submitContact');
    		$('#m3240PRSRegisterProductForm').submit();
    		disableAllButtons();
    	}	
    }
    function updateSelectBox(controlId){
    	$('#'+controlId).removeClass('chzn-done');
		$('#'+controlId+'_chzn').remove();
		//$('#'+controlId).chosen(); 
		$(".chzn-select").chosen();
		$(".chzn-select-deselect").chosen({allow_single_deselect:true}); 
    }
	//refresh statelist by country
	function updateStateList(country, stateId)
	{
		//check country
		if('USA'!=country && 'CANADA'!=country ){
			//clear state list
			$('#'+stateId).empty();
			updateSelectBox(stateId);
			return;
		}
		var param = {
				method : "getStateList",
				country: country
			};		
		//callJQueryAjax("m3340CreateRMAAction.do", param, callBackAddress, "Fail to Validate Address Detail!" );
		jQuery.ajax({
		    url: "m3340CreateRMAAction.do",
		    type: "post",
	        dataType: "json",
	        data: param,
	        timeout:  20000,
	        error: function(data) {
	        	alert("Fail to get state/province list!");
	        	bRet = false;
	        }, 
	        success: function(data, status) {
	        	if(data.success){
	        		//clear statelist
	        		var stateCtrl=$('#'+stateId).empty();
	        		//add items
	        		var stateList=data.stateList;
	        		for(var iPtr=0;iPtr<stateList.length;iPtr++){
	        			stateCtrl.append("<option value='" + stateList[iPtr].value+ "'>" + stateList[iPtr].label + "</option>");
	        		}

	        		updateSelectBox(stateId);
	        		
	        	}
	        },
		    async:false
		  });
	}
	
	function sendResetPwd(){
		var lang = "${TAG_LANG}";
		if(lang=='cn')
			lang='zh-cn';
		else if(lang=='tw')
			lang='zh-tw';
		else if(lang=='en')
			lang='en-ie';
		window.open("${SUPPORT_SITE_URL}/Portal/Index?code="+lang+"&type=forget");	
		//send email to reset password
    	//var checkSuc=$('#emailAddress').validationEngine('validate');
		//if(!checkSuc)
		//	location.href="${ctx}/M1112action.do?method=send&email="+$('#emailAddress').val();
	}
	
	function restyleCheckbox(chkBox){
		if(chkBox.checked)
			$(chkBox).addClass("checked");
		else
			$(chkBox).removeClass("checked");
	}
	</script>

 <!--Middle Container-->
 <div class="content_group">
  <div class="content_center">

   <div class="middle_container">
    <div class="main" style="min-height: 963px;">

     <div class="fullsize_part">
      <h3 class="big_title"><mtag:message key="WEB.PRS.TITLE" /></h3>
      <p><mtag:message key="WEB.PRS.DISCLAIMER" /> 
      </p>
     </div>

     <!-- display menu nav-->
     <c:set var="activePSSMenu" value="1" />
     <%@ include file="/GUSAWeb/web/header/PRSMenuNav.jsp"%> 

     <html:form action="/m3240PRSRegisterProductAction.do" styleId="m3240PRSRegisterProductForm"
      styleClass="form-horizontal form-inline" method="post">
      
      
      <div class="block_with_border">
       ${m3240PRSRegisterProductForm.message}
       <h2 class="big_title"><mtag:message key="WEB.PRS.REGISTER_PRODUCT"/></h2>


       <div class="row clearfix">
        <label><mtag:message key="WEB.REQUIRED_FIELDS"/>*</label><br> <label><mtag:message key="WEB.PRS.EMAIL_ADDRESS"/>*</label>
        <html:text property="emailAddress" styleClass="validate[required,minSize[8],maxSize[100],custom[email]]" tabindex="2"  styleId="emailAddress"
          onchange="checkUsername(this.value)"  />
          
        <p class="red" id="pEmailAlert" style="display:none;">
         * <mtag:message key="WEB.PRS.EMAIL_ALERT"/> 
        </p>

       </div>
      </div>
      <!-- login div-->
      <div style="display:none;" id="loginDiv" class="block_with_border new_field">
       <h2 class="big_title"><mtag:message key="WEB.PRS.LOGIN_ALERT"/> </h2>
       <div class="row clearfix new_row">
        <label><mtag:message key="WEB.Password"/>*<br> <html:password property="password" styleClass="validate[required]" tabindex="2"  styleId="password" />
        </label>
         <span class="red">
          <a href="javascript:sendResetPwd();"><mtag:message key="WEB.M1112.Desc1"/>?</a>
         </span>

       </div>
       <button type="button" class="btn orange new_row" onclick="login()"><mtag:message key="WEB.home.Login"/></button>
      </div>
      
      <!-- register form-->
      <div class="block_with_border" id="customerRegisterDiv">

       <div class="row">
        <label><mtag:message key="WEB.CustomerName"/>*</label> <html:text property="shiptoCompanyName" styleClass="validate[required]" tabindex="2"  styleId="shiptoCompanyName" />
       </div>
	   <div class="row">
        <label><mtag:message key="WEB.PRS.Vertical"/>*</label>
        <div class="row clearfix">
         <div class="customer_select_delete">
          <html:select property="verticalMarket" styleId="verticalMarket" styleClass="validate[required] chzn-select"  tabindex="13"  >
           <html:optionsCollection property="verticalMarketList" />
          </html:select>
         </div>
        </div>
       </div>       
       <!--div class="row">
        <label><mtag:message key="WEB.PRS.DUNS"/></label>  
       </div-->
       <div class="row">
        <label><mtag:message key="WEB.Firstname"/>*</label> <html:text property="shiptoFirstname" styleClass="validate[required]" tabindex="3"  styleId="shiptoFirstname" />
       </div>
       <div class="row">
        <label><mtag:message key="WEB.Surname"/>*</label> <html:text property="shiptoSurname" styleClass="validate[required]" tabindex="4"  styleId="shiptoSurname" />
       </div>
       <div class="row">
        <label><mtag:message key="WEB.PRS.Phone"/>*</label> <html:text property="shiptophone" styleClass="validate[required]" tabindex="5"  styleId="shiptophone" />
       </div>


       <div class="row">
        <label><mtag:message key="WEB.Country"/>*</label>
        <div class="row clearfix">
         <div class="customer_select_delete">
          <html:select property="shiptocountry" styleId="shiptocountry" tabindex="8" onchange="updateStateList(this.value, 'shiptoState');" styleClass="chzn-select validate[required]">
           <html:optionsCollection property="countryList" />
          </html:select>
         </div>
        </div>
       </div>

       <div class="row">
        <label><mtag:message key="WEB.StateProvince"/></label>
        <div class="row clearfix">
         <div class="customer_select_delete">
          <html:text property="txtShiptoProvince" styleId="txtShiptoProvince" tabindex="9"  style="display:none" />
          <html:select property="shiptoState" styleId="shiptoState" tabindex="9" styleClass="chzn-select" >
           <html:optionsCollection property="stateList" />
          </html:select>
         </div>
        </div>
       </div>

       <div class="row">
        <label><mtag:message key="WEB.City"/>*</label> <html:text property="shiptocity" styleClass="validate[required]" tabindex="11"  styleId="shiptocity" />
       </div>

       <div class="row">
        <label><mtag:message key="WEB.Address"/>*</label> <html:text property="shiptoaddr" styleClass="validate[required]" tabindex="12"  styleId="shiptoaddr" />
       </div>

       <div class="row">
        <label><mtag:message key="WEB.PRS.Job"/></label>
        <div class="row clearfix">
         <div class="customer_select_delete">
          <html:select property="job" styleClass="form-control chzn-select" tabindex="6" styleId="job">
           <html:optionsCollection property="jobList" />
          </html:select>
         </div>
        </div>
       </div>
       

       <div class="row">
        <label><mtag:message key="WEB.PRS.ContactPreference"/></label>
        <div class="row clearfix">
         <div class="customer_select_delete">
         <html:select property="contactPreference" styleId="contactPreference" styleClass="chzn-select"  tabindex="14"  >
         	<html:optionsCollection property="contactPrefList" />
          </html:select>
         </div>
        </div>
       </div>
 	  <div class="row">
      
         <html:checkbox styleClass="custom_checkbox" styleId="recevNews" property="recvNews" value="1" onchange="restyleCheckbox(this)" /> 
         <span><mtag:message key="WEB.PRS.RECEIVE_NEWS"/></span>
       </div>

      </div>

      <div class="block_with_border" id="customerConfirmDiv">
       <h2 class="big_title"><mtag:message key="WEB.PRS.DataPrivacy"/></h2>
       <fieldset class="f_set">
        <p><mtag:message key="WEB.PRS.DataPrivacyInfo"/>  
        </p>
       </fieldset>
       <table class="contact_methods">
        <tbody>
          
         <tr id="contact-email">
          <td>
          	<input type="checkbox" class="custom_checkbox" value="1"    /> 
           	<span><mtag:message key="WEB.PRS.AGREE"/></span>
          </td>
          <!-- td>
           <div id="disagreedDiv" class="custom_checkbox"></div> <span><!wmtag:message key="WEB.PRS.DISAGREE"/></span>
          </td -->
         </tr>
        </tbody>
       </table>
       <input id="btnSubmitContact" type="button" class="btn orange mt20"  disabled="disabled" onclick="submitContact()" value="SUBMIT">
       
      </div>
      <input type="hidden" name="method" id="method" value="submitContact"/>
      <html:hidden styleId="shiptoAddrSysId"  property="shiptoAddrSysId" />
     </html:form>
    </div>
   </div>
  </div>
 </div>
 
<!-- Modal -->
<c:if test="${TAG_LANG=='en' and param['from_site']=='us.getac.com'}">
<!--
<div class="modalOverlay">
	<div class="modalBox">
		<div class="modalContent">
			<header>
				<div class="header-content">
					<h2>get more from getac.</h2>
					<h3>register today.</h3>
					<p>Take advantage of these great benefits:</p>
					<ul>
						<li>2 month extended service warranty</li>
						<li>Access to Getac Service System</li>
					</ul>
					<span>*Valid on units purchased after 1st May 2017</span>
				</div>
				<a href="/" class="closeModal" type="button"><span>x</span></a>
			</header>
			<div class="stepsSection">
				<h2>You are only 3 steps away from free benefits:</h2>
				<div class="row">
					<div class="col-4 step1">
						<div class="step-content">
							<span>Step 1</span>
							<p>Supply your 
							contact information</p>
						</div>
					</div>
					<div class="col-4 step2">
						<div class="step-content">
							<span>Step 2</span>
							<p>Enter the Serial Number of your unit</p>
						</div>
					</div>
					<div class="col-4 step3">
						<div class="step-content">
							<span>Step 3</span>
							<p>Confirm your details</p>
						</div>
					</div>
				</div>
			</div>
			<div class="termSection">
				<h2>Terms and conditions</h2>
				<p>1.  General and Warranty Extension</p>
				<ol>
				  <li>Standard warranty shall be effective from the date of original purchase and continue for a period of thirty-six (36) months. You may confirm the warranty status of your device(s) at http://www.getac.com-- >Support-- >Warranty Check.</li>
				  <li>If your device(s) remains(s) under warranty upon your registration, you shall enjoy an additional warranty extension for a period of two (2) months.</li>
				  <li >Getac reserves the right to change the offer without notification.</li>
				  <li>Notwithstanding the foregoing, if you have already enjoyed an additional Service Agreement with an effective period beyond said extended warranty, the Service Agreement would prevail.</li>
				</ol>
				<p>2.  Getac Service System</p>
				<ol>
				   <li>To access more service of your device(s), please contact us by our service portal, Getac Service System, at  www.getac.com-- >Support-- >Product Repair.</li>
				</ol>
			</div>
			<a href="#" class="btn_showMore">Read more</a>
			<div class="buttonBox">
				<a href="/" class="btn_orange btn_close">Close</a>
				<a href="#" class="btn_orange btn_accept">Accept and Register</a>
			</div>
		</div>
	</div>
</div-->
</c:if>
	<script type="text/javascript"> $(".chzn-select").chosen(); $(".chzn-select-deselect").chosen({allow_single_deselect:true}); </script>
</body>
</html>