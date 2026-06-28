<%@taglib uri="/WEB-INF/mitac-tag.tld" prefix="mtag"%>
<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="com.mitac.utils.*" %>
<%@ page import="java.util.*"%>
<%@ page import="com.mitac.db.DBBean"%>
<html>
    <head>
        <%@ include file="/Header/TagHeader.jsp"%>
		 <script type="text/javascript" src="${ctx}/scripts/jquery.js"></script>
		 <script type="text/javascript" src="${ctx}/scripts/jquery-migrate.js"></script>
		
		<%@ include file="/Header/StyleJSHeader.jsp"%>
       <link href="${ctx}/css/cookie_statement.css" rel="stylesheet" type="text/css">
       
        <title>WebRMA Online System</title>
        <meta http-equiv="Content-Type" content="text/html; charset=utf-8">
        <base target="content">
        
        <script  type="text/javascript">
	      //activate selected menu item and disable the others
	        function activateMenuItem(selected_item)
	        {
	            //deactivate current menu item
	            var oldMenuItem = document.getElementsByClassName("active");
	            for (var i = 0; i < oldMenuItem.length; ++i) {
	                var item = oldMenuItem[i];  
	                item.className="";
	            }
	            //activate selected item
	            selected_item.className="active";
	        }
 
			//language changed	      
            function language_change()
            {
                document.forms[0].action = "/WEB/index.jsp";
                document.forms[0].submit();
            }
			
        	$(document).ready(function () {		
        		
        		//alert(GetCookie('AllowCookie'));
        		
        		if(getCookie('AllowCookie')!='Y')
        		{
        			$('.cookie_statement_group').show();
//         			$('.drawer-hamburger').addClass("drawer-hamburger-cookie");
//         			$('.drawer-open').addClass("drawer-hamburger-cookie");
        		}

        		
        		$('.btn_close').click(function(){
        			$('.cookie_statement_group').fadeOut('fast');		
//         			$('.drawer-hamburger').removeClass("drawer-hamburger-cookie");
        		});
        		
        		$('.submit').click(function(){
        			$('.cookie_statement_group').fadeOut('fast');		
//         			$('.drawer-hamburger').removeClass("drawer-hamburger-cookie");
        			setCookie('AllowCookie', 'Y',365*10);
        		});
        	
            });				
		</script>
	</head>
<body>
    <form action="/WEB/index.jsp" method="post" target="_parent">
		<c:if test="${not empty com_sys_id}">
			<!--              	//user has logged in, so show menu-->
 <%
            String log_com_sys_id = NullTranslator.convertNullIntoString(session.getAttribute("com_sys_id"), "");

            DBBean db = DBBean.createInstance();
            db.getConnection();
            //check if it is Sp sale customer
            String strSQL_c = "select *  from org_relation o_r where '" + log_com_sys_id + "' =  o_r.EX_ORG_ID and o_r.RELATION_ID = '7' and o_r.STATUS ='1' and o_r.WEB_STATUS = '1'";
            Vector  spSaleCustomerResult = db.getQuery(strSQL_c,null);
          	//check if it is USA/Canada customer
            String strSQL_usa = "select * from organization where  upper(trim(COUNTRY_SYS_ID)) in ('USA','CANADA') and  org_id = '" + log_com_sys_id + "' and STATUS = '1'";
            Vector   usaCustomerResult = db.getQuery(strSQL_usa,null);
            //then check if it is BMW Customer
            String sqlBMWCustomer = "select org_id from organization where nvl(ORG_PARENT_ID, org_id)=:BMW_HQ_ORG_ID and org_id=:CHECK_ORG_ID";
            Map<String,Object> params = new HashMap<String,Object>();
            String bmwHQId = new ConfigSet().getConfig("BMW_HQ_ORG_ID");
            params.put("BMW_HQ_ORG_ID", bmwHQId);
            params.put("CHECK_ORG_ID", log_com_sys_id);
            List  vBMWCustomer=db.getQueryByNamedParam(sqlBMWCustomer, params);
            db.closeConnection();
            

			request.setAttribute("vBMWCustomer", vBMWCustomer);
			request.setAttribute("usaCustomerResult", usaCustomerResult);
			request.setAttribute("spSaleCustomerResult", spSaleCustomerResult);
            //String isCarServerCountry = (String) session.getAttribute("iSCARSERVICE_COUNTRY");

 %>			
<!-- include head -->

<div class="top_group"> 
		<!-- bottom part -->
		<div class="bottom_part">
			
			<!-- top menu-->
					<ul class="top_menu">
						<li><h1 class="logo">
								<a href="${ctx}/MenuInstruction.jsp">Getac</a>
							</h1></li>
						<c:if test="${not empty vBMWCustomer}">
							<!-- 	//show bmw customer menu -->	
							<li><a id="mm_register_rma" href="${ctx}/m3345Action.do?sub=INIT" onclick="activateMenuItem(this)" class="active" target="content"><mtag:message key="WEB.RegisterRMA" /></a></li>
							<li><a id="mm_check_rma" href="${ctx}/m8135BMWOSRMAInquiryAction.do?method=init" onclick="activateMenuItem(this)" target="content"><mtag:message key="WEB.OSRMA" /></a></li>
							<li><a id="mm_check_sn" href="${ctx}/m8135BMWOSRMAInquiryAction.do?method=listOSBMWSN" onclick="activateMenuItem(this)" target="content"><mtag:message key="WEB.SNCheck" /></a></li>
							<li><a id="mm_report" href="/MSS/m8600BMWReportAction.do?method=init&webLoginComId=${com_sys_id}" onclick="activateMenuItem(this)" target="content"><mtag:message key="WEB.BMWReport" /></a></li>
							<li><a id="mm_update_account" href="${ctx}//M1190Action.do?sub=WEBUpdate" onclick="activateMenuItem(this)" target="content"><mtag:message key="WEB.AccountInfo" /></a></li>
							<li><a id="mm_logout" href="${ctx}/logout.jsp" onclick="activateMenuItem(this)" target="_top"><mtag:message key="WEB.Logout" /></a></li>
							<li class="logo"><img src="${ctx}/images/logos/BMW-Logo.png" height="60px"></li>
						</c:if>

						<c:if test="${empty vBMWCustomer }">
							<c:if test="${not empty usaCustomerResult}">
								<!-- 	//for usa customer, link to another rma apply page -->
								<li><a id="mm_register_rma" href="http://us.getac.com/page-support/service" onclick="activateMenuItem(this)" class="active" target="_top"><mtag:message key="WEB.RegisterRMA" /></a></li>
							</c:if>
							<c:if test="${empty usaCustomerResult}">

								<c:if test="${iSCARSERVICE_COUNTRY=='YES' or is_AES_COUNTRY=='YES'}">
									<!-- for multi rma service country, show rma registration menu  -->
									<li><a id="mm_register_rma" href="${ctx}/RMARegistrationMenu.jsp" onclick="activateMenuItem(this)" class="active" target="content"><mtag:message key="WEB.RegisterRMA" /></a></li>
								</c:if>


								<c:if test="${iSCARSERVICE_COUNTRY!='YES' and is_AES_COUNTRY!='YES'}">
									<li><a id="mm_register_rma" href="${ctx}/M3347Action.do?sub=INIT" onclick="activateMenuItem(this)" class="active" target="content"><mtag:message key="WEB.RegisterRMA" />(RTB)</a></li>
								</c:if>
							</c:if>
							<li><a id="mm_check_rma" href="${ctx}/m8130SearchAction.do?functionId=INIT" onclick="activateMenuItem(this)" target="content"><mtag:message key="WEB.RMACheck" /></a></li>
							<li><a id="mm_check_warranty" href="${ctx}/m1801SearchSNAction.do?method=init" onclick="activateMenuItem(this)" target="content"><mtag:message key="WEB.WarrantyCheck" /></a></li>

							<li><a id="mm_check_quote" href="${ctx}/m6750Action.do" onclick="activateMenuItem(this)" target="content"><mtag:message key="WEB.Quotation" /></a></li>

							<li><a id="mm_drivers" href="http://us.getac.com/support/drivers.html" onclick="activateMenuItem(this)" target="_blank"><mtag:message key="WEB.BIOSDRIVERS" /></a></li>
							<li><a id="mm_prs" href="${ctx}/m3240PRSRegisterProductAction.do?method=initRegisterSNStep" onclick="activateMenuItem(this)" target="content"><mtag:message key="WEB.PRS.PRODUCT_REGISTRATION" /></a></li>
							
							<li><a id="mm_update_account" href="${ctx}/M1190Action.do?sub=WEBUpdate" onclick="activateMenuItem(this)" target="content"><mtag:message key="WEB.AccountInfo" /></a></li>
							<c:if test="${not empty spSaleCustomerResult}">
								<li><a id="mm_sp_sale" href="${ctx}/SpSaleMenu.jsp" onclick="activateMenuItem(this)" target="content"><mtag:message key="WEB.SPORDER" /></a></li>
							</c:if>
							<li><a id="mm_logout" href="${ctx}/logout.jsp" onclick="activateMenuItem(this)" target="_top"><mtag:message key="WEB.Logout" /></a></li>
						</c:if>

					</ul>


				</div>
</div>    
	</c:if>
	<c:if test="${empty com_sys_id}">
		<c:set var="cookiePolicyId" value=""/>
		<c:choose>
			<c:when test="${empty TAG_LANG or TAG_LANG=='en'}"><c:set var="cookiePolicyId" value="GETAC_SERVICE_COOKIE_POLICY_EN"/></c:when>
			<c:when test="${empty TAG_LANG or TAG_LANG=='de'}"><c:set var="cookiePolicyId" value="GETAC_SERVICE_COOKIE_POLICY_DE"/></c:when>
			<c:when test="${empty TAG_LANG or TAG_LANG=='fr'}"><c:set var="cookiePolicyId" value="GETAC_SERVICE_COOKIE_POLICY_FR"/></c:when>
			<c:when test="${empty TAG_LANG or TAG_LANG=='it'}"><c:set var="cookiePolicyId" value="GETAC_SERVICE_COOKIE_POLICY_IT"/></c:when>
			<c:when test="${empty TAG_LANG or TAG_LANG=='es'}"><c:set var="cookiePolicyId" value="GETAC_SERVICE_COOKIE_POLICY_ES"/></c:when>
		</c:choose>
		<c:if test="${not empty cookiePolicyId}">
		
			<div class="cookie_statement_group" style="display:none;">
				<div class="cookie_statement_center">
					<a href="javascript:return;" class="btn_close">x</a>
					<ul class="cookie_statement_ul">
						<li><mtag:message key="WEB.COOKIE_TEXT" /></li>
						<li><a target="_top" href="/MSS/downloadFileAction.do?REFERENCE_ID=${cookiePolicyId}"><mtag:message key="WEB.COOKIE.MORE_INFO"/></a></li>
						<li><a href="javascript:return;" class="submit"><mtag:message key="WEB.CONTINUE"/></a></li>
					</ul>
				</div>
			</div>
		</c:if>
			<!-- 	//not logged in yet, show first page -->
	     <div><mtag:message key="WEB.top.lang"/>:
	     	<select name="lang_code" onchange="language_change()">
	             <option value="en">English</option>
	             <option value="cn">简体中文</option>
	             <option value="tw">正體中文</option>
	             <option value="de">Deutsch</option>
	             <option value="it">Italiano</option>
	             <option value="fr">français</option>
	             <option value="ru">русский</option>
	             <option value="es">Español</option>
	         </select>
	     </div>

     </c:if>
	<c:if test="${not empty TAG_LANG}">
        <script type="text/javascript">
             if (document.forms[0].lang_code != null)
                document.forms[0].lang_code.value = "${TAG_LANG}";
        </script>
    </c:if>
    </form>
</body>
</html>
