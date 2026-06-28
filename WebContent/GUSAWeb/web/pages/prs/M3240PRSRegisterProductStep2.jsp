
<%@ include file="/Header/TagHeader.jsp"%>
<html>
<%@ include file="/GUSAWeb/web/header/PRSWebHead.jsp"%>


<body class="fix-sidebar">
	<%@ include file="/Header/JQueryValidationHeader.jsp"%>
	<script  type="text/javascript" src="${ctx}/scripts/utils.js?ver=1.3"></script>
	
	<script type="text/javascript">
	$(document).ready(function(){
		//disable blur check
		if($.validationEngine)
			$.validationEngine.defaults.validationEventTrigger = "";
		jQuery('form').validationEngine();
		//add trigger when validation succeed: disable all buttons
		$('form').bind("jqv.form.result", function(event , errorFound){
			if(!errorFound)  
			{
				disableAllButtons();
			}
		});				

	});
	
	function processAction(method,form)
	{
		form.method.value=method;
 
		$(form).submit();
	}
	
// 	function downloadSN(){
// 		var url="${ctx}/m3230RegisterProductAction.do?method=downloadResult";
// 		var form = $('form')[0];
// 		var dc = new DownloadController(url,form);
// 		dc.downloadByIFrame();
// 	}
	function preventEnter(){
		if (event.keyCode == 13) {
	        event.preventDefault();
	    }
	}
	</script>
<style>
	a.how_find_number{
		text-decoration: underline;
		cursor: auto;
	}	 
</style>

	<!--popup of find sn-->
	<%@ include file="/GUSAWeb/web/header/PRSDivFindSN.jsp"%>

 <!--Middle Container-->
 <div class="content_group">
  <div class="content_center">

   <div class="middle_container">
    <div class="main" style="min-height: 646px;">

     <div class="fullsize_part">
      <h3 class="big_title"><mtag:message key="WEB.PRS.PRODUCT_REGISTRATION"/></h3>

     </div>
     <!-- menu nav-->
     <c:set var="activePSSMenu" value="2" />
     <%@ include file="/GUSAWeb/web/header/PRSMenuNav.jsp"%>


      
      
      <div class="block_with_border">
       ${m3240PRSRegisterProductForm.message}
       
       <h2 id="step2" class="orange"><mtag:message key="WEB.PRS.STEP" /> 2.</h2>
       <h2 class="big_title"><mtag:message key="WEB.PRS.REGISTER_PRODUCT"/></h2>
       <a href="javascript:void(0)" onclick="jQuery(document).find('#howtopopup, #shade').fadeIn('fast');"
        class="how_find_number"><mtag:message key="WEB.PRS.SN_BANNER"/></a>
       <html:form action="/m3240PRSRegisterProductAction.do" styleId="m3240PRSRegisterProductForm"
        styleClass="form-horizontal form-inline" method="post">
      
       <div class="row">
        <label><mtag:message key="WEB.PRS.ENTER_SN"/></label>
        <html:text property="sn" tabindex="2" styleClass="validate[required]" styleId="sn"  onkeypress="preventEnter()"/>
       </div>

       <button  type="button" class="btn orange" onclick="processAction('checkSN', this.form)"><mtag:message key="WEB.Submit"/> </button>
       <input type="hidden" name="method" id="method" value=""/>
       </html:form>
       
       <div class="or_solid">
        <div class="ortext"><!-- OR --><mtag:message key="WEB.M3230REGISTERPRODUCT.OR"/></div>
       </div>
       <html:form action="/m3240PRSRegisterProductAction.do"  enctype="multipart/form-data"
        styleClass="form-horizontal form-inline" method="post">
       <div class="row">
        <h2 class="big_title"><mtag:message key="WEB.PRS.ADD_SN_VIA_EXCEL"/></h2>
        <label><mtag:message key="WEB.PRS.DOWNLOAD_BANNER"/></label> 
        <a href="/MSS/downloadFileAction.do?REFERENCE_ID=M3230_UPLOAD_SN_SAMPLE" class="btn orange"><mtag:message key="WEB.Download"/> <!-- Excel --><mtag:message key="WEB.M3240PRSREGISTERPRODUCTSTEP2.EXCEL"/></a> 
        &nbsp; &nbsp;
        <a href="${ctx}/m3230RegisterProductAction.do?method=downloadResult" class="btn orange"><mtag:message key="WEB.PRS.DOWNLOAD_REGISTERED_PRODUCTS"/></a> 
        &nbsp; &nbsp;
        <div> 
        <input type="file" id="fileExcel"  class="validate[required]"  name="fileExcel" />
        <button  type="button" class="btn orange" onclick="processAction('checkUploadExcel', this.form)"><mtag:message key="WEB.UPLOAD"/> <!-- Excel --><mtag:message key="WEB.M3240PRSREGISTERPRODUCTSTEP2.EXCEL"/></button>
        </div>
       </div>
       <input type="hidden" name="method"  value=""/>
       </html:form>
      </div>
      
      
    </div>
   </div>
  </div>
 </div>




</body>
</html>