<%@ include file="/Header/TagHeader.jsp"%>
<%
    /**
     * <p>Title:M3345 BMW Register RMA </p>
     * <p>Description: M3345 BMW Web RMA Apply</p>
     * <p>Copyright: Copyright (c) 2004-9-21</p>
     * <p>Company: </p>
     *
     * @author Kelvin
     * @version 1.0
     */
%>
<html:html>
    <head>
        <title>
            M3347 Register RMA
        </title>
		<%@ include file="/Header/StyleJSHeader.jsp"%>
		<%@ include file="/Header/JQueryValidationHeader.jsp"%>
        <script type='text/javascript'>  
            
 
        	function checkAssetTagNo() {
				var getacSN = alltrim(document.getElementById('serialnumber').value); 
            	var getacCategory = alltrim(document.getElementById('userCategory').value); 
            	var assetTagNo = alltrim(document.getElementById('tagNo').value); 
        		if (assetTagNo == "") {
          			if (getacSN.value != "") 
          				checkGetacSN();
          			else
          				document.getElementById('submit2').disabled = true;
        			return;
        		} else {
        			//alert("assetTagNo"+assetTagNo);
        			$.ajax({
        						url : "m3345Action.do",
        						type : "post",
        						dataType : "json",
        						data : {
        							sub : "checkAssetTagNo",
        							tagNo : assetTagNo,
        							userCategory :getacCategory
        						},
        						timeout : 20000,
        						error : function(data) {
        							alert("'No Asset Tag No found!");
        							alert("ERROR:" + data);
        						},
        						success : function(data, status) {
        							if (data.success) {
        			                	document.getElementById('submit2').disabled = false;
        							} else {
        								alert(data.message);
        			                	document.getElementById('submit2').disabled = true;
        							}
        						}
        					});
        		}
        	}
        	
        	function checkGetacSN(){

            	var getacSN = alltrim(document.getElementById('serialnumber').value); 
            	var getacCategory = alltrim(document.getElementById('userCategory').value); 
            	var assetTagNo = alltrim(document.getElementById('tagNo').value) ; 
            	if(assetTagNo==""){
	        		if (getacSN == "") {
	          			//if (assetTagNo.value != "") 
	          			//	checkAssetTagNo();
	          			//else
	          				document.getElementById('submit2').disabled = true;
	        			return;
	        		} else {
	        			//alert("assetTagNo"+assetTagNo);
	        			$.ajax({
	        						url : "m3345Action.do",
	        						type : "post",
	        						dataType : "json",
	        						data : {
	        							sub : "checkGetacSN",
	        							serialnumber : getacSN,
	        							userCategory :getacCategory
	        						},
	        						timeout : 20000,
	        						error : function(data) {
	        							alert("'No Getac SN found!");
	        							alert("ERROR:" + data);
	        						},
	        						success : function(data, status) {
	        							if (data.success) {
	        			                	document.getElementById('submit2').disabled = false;
	        							} else {
	        								alert(data.message);
	        			                	document.getElementById('submit2').disabled = true;
	        							}
	        						}
	        					});
	        		}        		
  	        	}
        	}
 
        function checkForm() {

            document.forms[0].submit2.disabled = true;
           /* if (document.getElementById('tagNo').value == "") {
                alert('<mtag:message key="WEB.PleaseInput"/> ' + 'tagNo!'); 
                checkAssetTagNo();
                return false;
            }*/
             
            if(document.getElementById('isUsedBuffer').checked==true && alltrim(document.getElementById('newBufferSN').value)=="" &&
            	(document.getElementById('userCategory').value == "R00035" || document.getElementById('userCategory').value == "R00023" 
           		|| document.getElementById('userCategory').value == "pc00000049")){ 
          			alert('<mtag:message key="WEB.PleaseInput"/> ' + 'New Buffer SN');
          			if (document.getElementById('tagNo').value != "") 
          				checkAssetTagNo();
          			else if(document.getElementById('serialnumber').value != "") 
          				checkGetacSN();
                	return false;
         	}

            if (document.getElementById('symptom').value == "") {
                alert('<mtag:message key="WEB.PleaseInput"/> ' + '<mtag:message key="WEB.Symptom"/>'); 
      			if (document.getElementById('tagNo').value != "") 
      				checkAssetTagNo();
      			else if(document.getElementById('serialnumber').value != "") 
      				checkGetacSN();
                return false;
            }
            if (document.getElementById('symptom').value == "SM100" && document.getElementById('description').value == "") {
                alert('<mtag:message key="WEB.PleaseInput"/> ' + '<mtag:message key="WEB.ProbDesc"/>');
      			if (document.getElementById('tagNo').value != "") 
      				checkAssetTagNo();
      			else if(document.getElementById('serialnumber').value != "") 
      				checkGetacSN();
                return false;
            }
          
        } 
        
        function disableNewBufferSN(){
        	if(document.getElementById('isUsedBuffer').checked==true && 
        		(document.getElementById('userCategory').value == "R00035" || document.getElementById('userCategory').value == "R00023" 
        		|| document.getElementById('userCategory').value == "pc00000049")){
        		document.getElementById('isUsedBuffer').disabled = 'false';
        	}
        	else document.getElementById('isUsedBuffer').disabled = 'true';
        }
        function doHelp()
        {
        	var category = document.getElementById('userCategory').value;
        	window.open("${ctx}/m3345Action.do?sub=help&userCategory="+category,"_blank");
        } 
        
        function showMessage(userCategory){   
        	if(categoryList!=null){
        		
	            for(var i=0; i<categoryList.length; i++)
	            {
	        	      if (categoryList[i] == userCategory){
	        	        	document.getElementById('showMessageTag').style.display="";
	        	        	document.getElementById('showMessageSN').style.display="";
	        	        	break;
	        	      }
	        	      else{
	      	        		document.getElementById('showMessageTag').style.display="none";
	      	        		document.getElementById('showMessageSN').style.display="none";
	      	 	 	  } 
	        	}
        	}
        	
 	    }
    	</script>
        <script type='text/javascript'>  
        var categoryList = [<c:forEach items="${M3345ActionForm.showMessageCategoryList}" var="item">"${item}",</c:forEach>""];
        </script>

    </head>
    <body bgcolor="#FFFFFF">
<!-- page header -->            
 <%@ include file="/Header/cssBodyHeader.inc"%>
        <html:form action="/m3345Action.do" method="POST" onsubmit="return checkForm()">
            <table  style="width:100%"  border="1">
                <tr bgcolor="E4E4E4" valign=middle>
                    <td width="100%" align="left"><b><font face="Arial" size=2><mtag:message key="WEB.ShippingAddress"/>:</font></b>
                        </td>
                </tr>
                <tr>
                    <td  width="100%">
                    	<font face="Arial" size=2>${M3345ActionForm.address }   <br> 
                    	${M3345ActionForm.address2}<c:if test="${not empty M3345ActionForm.address2}"><br/></c:if> 
                    	${M3345ActionForm.city}<c:if test="${not empty M3345ActionForm.city}"><br></c:if> 
                    	${M3345ActionForm.country}<c:if test="${not empty M3345ActionForm.country}"><br></c:if> 
                    	${M3345ActionForm.zip}<c:if test="${not empty M3345ActionForm.zip}"><br></c:if> <br>
                    	${M3345ActionForm.phone}<c:if test="${not empty M3345ActionForm.phone}"><br></c:if> 
                    	${M3345ActionForm.email}</font><c:if test="${not empty M3345ActionForm.email}"><br> </c:if> 
                    	</td>
                </tr>               
            </table>
            <hr>
            <!--show rma detail-->
            <table border=1  id="RMADetails"   style="width:100%" >
                <tr bgcolor="E4E4E4" valign=middle>
                    <td width="50%" colspan=2 align=left><b><font face="Arial" size=2>&nbsp;<mtag:message key="WEB.ReturnMaterialAuthorizationDetail"/></font></b></td>
                    <td width="50%" colspan=2 align=right></td>
                </tr>
                <tr>
                    <td height="20" align=left  colspan=3 > <font face="Arial" size=2><B><mtag:message key="WEB.IHave"/>
                            <html:select property="userCategory" styleId="userCategory" onchange = "checkAssetTagNo();showMessage(this.value)" >
                                 <html:optionsCollection property="categoryList"/>
                            </html:select> <font face="Arial" size=2 color=#FF0000>*</font>that I want to Repair.
                        </B>
                        </font></td>
                        <td align=right><a href="#" onclick="doHelp()">
						     Help
					      </a>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</td>
                </tr>
                <tr bgcolor="E4E4E4" valign=middle>
                    <td width="50%"  colspan=4 align=left><b><font face="Arial" size=2>&nbsp;Getac <mtag:message key="WEB.ProductInformation"/></font></b></td>
                </tr>

                <tr>
                    
                    <td width="15%" align=right><font face="Arial" size=2>Asset Tag No:</font></td>
                    <td align=left> <font face="Arial" size=2>
                        <html:text  property="tagNo" styleId="tagNo" styleClass="validate[groupRequired[payments]] fieldInput2"  size="20" onchange = "checkAssetTagNo()"  maxlength="20"/>      
                        </font>                  
                  	<br><span id="showMessageTag" style="display:none"><font face="Arial" size=2 color=#FF0000>Please fill in Laptop Asset Tag</font></span>
                    </td>
                  	<td width="15%" align=right> Used Getac On Site Buffer Stock?</td>
                    <td align=left> 
                    <html:checkbox property="isUsedBuffer"  styleId="isUsedBuffer" value="1" > Yes,</html:checkbox>
                    New Unit SN:<br>
                     <html:text styleClass="fieldInput2" property="newBufferSN" styleId="newBufferSN" size="15"/>
                    </td>
                </tr>
                <tr>
                    <td width="15%" align=right><font face="Arial" size=2>Getac SN#:</font></td>
                    <td align=left> <font face="Arial" size=2>
                        <html:text property="serialnumber" styleId="serialnumber" styleClass="validate[groupRequired[payments]] fieldInput2" size="20" onchange = "checkGetacSN()" maxlength="20"/></font>
 					<br><span id="showMessageSN" style="display:none" ><font face="Arial" size=2 color=#FF0000>Please fill in Laptop SN</font></span>
                    </td>
                    <td width="15%" align=right><font face="Arial" size=2><mtag:message key="WEB.CustomerReferNo"/>:</font></td>
                    <td align=left> <font face="Arial" size=2>
                        <html:text styleClass="fieldInput2" property="tracking_number" styleId="tracking_number" size="20" maxlength="20"/></font>
                    </td>
                </tr>
                <tr>
                    <td width="15%" align=right><font face="Arial" size=2 color=#FF0000>* </font><font face="Arial" size=2 ><mtag:message key="WEB.Symptom"/>:</font></td>
                    <td align=left colspan="3"> <font face="Arial" size=2>
                        <html:select property="symptom" styleId="symptom" styleClass="validate[required] ">
                            <mtag:multiLangOptionsCollection property="symptomList" keyPrefix="SELECT.RMA_SYMPTOM"/>
                        </html:select>
                        </font></td>   
                </tr>
                <tr>
                    <td width="15%" align=right> <font face="Arial" size=2 ><mtag:message key="WEB.ProbDesc"/>:</font></td>
                    <td align=left colspan="3"> <font face="Arial" size=2>
                        <html:textarea property="description" styleId="description" cols="70" rows="4" 
                        	onkeydown="textCounter(this.form.description,500)"></html:textarea></font></td>
                </tr>  
                <tr>
                    <td width="100%" colspan=4 align=left></td>
                </tr>
                <tr bgcolor="E4E4E4">
                    <td width="100%" align=left colspan="4"><font face=Arial size=2 color=#FF0000>
                        <mtag:message key="WEB.RMATip5"/></font>
                    </td>
                </tr>
            </table>
            <br >
            <div align="center">
                <br >
                <input type="hidden" name="sub" id="sub" value="APPLY"/>  
                <html:hidden property="country" styleId="country"/>
                <html:hidden property="ship_address_id" styleId="ship_address_id"/>
                <input class="buttonleg" type="submit" size="20" value="<mtag:message key='WEB.Apply'/>" name="submit2" id="submit2"  disabled/>
            </div>
            
        </html:form>
        
 <%@ include file="/Header/cssBodyFooter.inc"%>
        
    </body>
</html:html>
