<c:set var="privacyPolicyId" value=""/>
<c:choose>
    <c:when test="${empty TAG_LANG or TAG_LANG=='en'}">
        <c:set var="privacyPolicyId" value="https://www.getac.com/en/privacy-policy/"/>
        <c:set var="manualId" value="GSS_2_MANUAL_EN"/>
    </c:when>
    <c:when test="${TAG_LANG=='de'}">
        <c:set var="privacyPolicyId" value="https://www.getac.com/de/privacy-policy/"/>
        <c:set var="manualId" value="GSS_2_MANUAL_DE"/>
    </c:when>
    <c:when test="${TAG_LANG=='fr'}">
        <c:set var="privacyPolicyId" value="https://www.getac.com/fr/privacy-policy/"/>
        <c:set var="manualId" value="GSS_2_MANUAL_FR"/>
    </c:when>
    <c:when test="${TAG_LANG=='it'}">
        <c:set var="privacyPolicyId" value="https://www.getac.com/it/privacy-policy/"/>
        <c:set var="manualId" value="GSS_2_MANUAL_IT"/>
    </c:when>
    <c:when test="${TAG_LANG=='es'}">
        <c:set var="privacyPolicyId" value="https://www.getac.com/es/privacy-policy/"/>
        <c:set var="manualId" value="GSS_2_MANUAL_ES"/>
    </c:when>
    <c:when test="${TAG_LANG=='ru'}">
        <c:set var="privacyPolicyId" value="https://www.getac.com/ru/privacy-policy/"/>
    </c:when>
    <c:when test="${TAG_LANG=='cn'}">
        <c:set var="privacyPolicyId" value="https://www.getac.com.cn/zh/privacy-policy/"/>
    </c:when>
    <c:when test="${TAG_LANG=='tw'}">
        <c:set var="privacyPolicyId" value="https://www.getac.com/tw/privacy-policy/"/>
    </c:when>
</c:choose>
<!-- VW Menu -->
<c:if test="${not empty isVWLogin}">
  <!-- Left navbar-header -->
  <div class="navbar-default sidebar" role="navigation">
    <div class="sidebar-nav navbar-collapse slimscrollsidebar">
      <div class="user-profile">
        <div class="dropdown user-pro-body">
          <!--div><img src="${ctx}/GUSAWeb/plugins/images/users/5.jpg" alt="user-img" class="img-circle"></div-->
          <a href="#" class="dropdown-toggle u-dropdown" data-toggle="dropdown" role="button" aria-haspopup="true" aria-expanded="false">
          	<mtag:message key="WEB.M1190GUSAUSERPROFILE.USER_NAME" /><!-- User -->: ${emp_eng_name} <span class="caret"></span>
          </a>
              <ul class="dropdown-menu animated flipInY">
                <li><a href="${ctx}/M1190Action.do?sub=layoutGUSAUserProfile"><i class="ti-user"></i> <mtag:message key="WEB.MYACCOUNTINC.MY_PROFILE" /><!-- My Profile --></a></li>
                  <c:if test="${org_type!='GRO' and org_type!='TPM'}">
                    <li><a href="${ctx}/M1190Action.do?sub=layoutGUSAUserAddress"><i class="ti-wallet"></i> <mtag:message key="WEB.WEBLEFTNAV.BILLING_INFORMATION" /><!-- Billing Information --></a></li>
                  </c:if>
                <li><a href="${ctx}/m8138MyRMAsAction.do?method=init"><i class="ti-email"></i> <mtag:message key="WEB.M8138MYRMAS.MY_RMA" /><!-- My RMAs --></a></li>
                <li role="separator" class="divider"></li>
                <li><a href="${ctx}/logout.jsp?redirectUrl=${ctx}/GUSAWeb/web/vw_pages/VWLogin.jsp"><i class="fa fa-power-off"></i><mtag:message key="WEB.WEBLEFTNAV.LOGOUT" /> <!-- Logout --></a></li>
              </ul>
        </div>
      </div>
      <ul class="nav" id="side-menu">
        <li class="sidebar-search hidden-sm hidden-md hidden-lg">
          <!-- input-group -->
          <!--div class="input-group custom-search-form">
            <input type="text" class="form-control" placeholder="Search...">
            <span class="input-group-btn">
            <button class="btn btn-default" type="button"> <i class="fa fa-search"></i> </button>
            </span> </div-->
          <!-- /input-group -->
        </li>
        <!--li class="nav-small-cap m-t-10"> &nbsp; Main Menu</li-->
        <li><a id="liHome" href="${ctx}/GUSAWeb/web/vw_pages/VWMenuInstruction.jsp" class="waves-effect"><i class="linea-icon linea-basic fa-fw" data-icon="Z"></i> <span class="hide-menu"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.HOME" /><!-- Home --></span></a>
        </li>
        <li> <a id="liCheckWarranty" href="${ctx}/m1801SearchSNAction.do?method=init" class="waves-effect"><i class="linea-icon linea-elaborate fa-fw" data-icon="l"></i> <span class="hide-menu"><mtag:message key="WEB.M1801SEARCHSN.WARRANTY_CHECK" /><!-- Warranty Check --></span></a>
        </li>
		<li> <a id="liCreateRMA" href="${ctx}/m3342CreateVWRMAAction.do?method=layoutProduct" class="waves-effect"><i class="linea-icon linea-basic fa-fw" data-icon="&#xe005;"></i> <span class="hide-menu"><mtag:message key="WEB.M1801SEARCHSN.CREATE_MRA" /><!-- Create RMA --></span></a>
		</li>
		
        <li><a id="liOrderParts" href="${ctx}/m3210CreatePartsOrderAction.do?method=layoutOrderItems" class="waves-effect"><i data-icon="A" class="linea-icon linea-ecommerce fa-fw"></i> <span class="hide-menu">
        	<mtag:message key="WEB.M3342CREATEVWRMA.SELF_MAINTENANCE" /><!-- Order Parts --></span></a>
        </li>
        
        <li> <a id="liMyAccount" href="#" class="waves-effect"><i data-icon="P" class="linea-icon linea-basic fa-fw"></i> 
        	<span class="hide-menu"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.MY_ACCOUNT" /><!-- My Account --><span class="fa arrow"></span></span></a>
          <ul class="nav nav-second-level">
            <li> <a href="${ctx}/M1190Action.do?sub=layoutGUSAUserProfile"><mtag:message key="WEB.MYACCOUNTINC.MY_PROFILE" /><!-- My Profile --></a> </li>
              <c:if test="${org_type!='GRO' and org_type!='TPM'}">
            <li><a href="${ctx}/M1190Action.do?sub=layoutGUSAUserAddress"><mtag:message key="WEB.WEBLEFTNAV.BILLING_INFORMATION" /><!-- Billing Information --></a></li>
              </c:if>
			<li><a href="${ctx}/m8138MyRMAsAction.do?method=init"><mtag:message key="WEB.M8138MYRMAS.MY_RMA" /><!-- My RMAs --></a></li>
			<li><a href="${ctx}/m6755MyQuotesAction.do?method=init"><mtag:message key="WEB.MYACCOUNTINC.MY_QUOTES" /></a></li>
          </ul>
          
        </li>
        <!--li class="nav-small-cap"> &nbsp; Support</li-->
        <li><a id="liContactUs" href="${ctx}/GUSAWeb/web/pages/contact-us.jsp" class="waves-effect"><i class="fa fa-circle-o text-danger"></i> <span class="hide-menu"><mtag:message key="WEB.WEBLEFTNAV.CONTACT_US" /><!-- Contact Us --></span></a></li>

   
        <li><a id="liPrivacy" href="${privacyPolicyId}" class="waves-effect"><i class="fa fa-circle-o text-primary"></i> <span class="hide-menu"><mtag:message key="WEB.WEBLEFTNAV.PRIVACY_POLICY" /><!-- Privacy Policy --></span></a></li>
      </ul>
    </div>
  </div>
  <!-- Left navbar-header end -->
</c:if>

<!--  other menus -->
<c:if test="${empty isVWLogin}">
  <!-- Left navbar-header -->
  <div class="navbar-default sidebar" role="navigation">
    <div class="sidebar-nav navbar-collapse slimscrollsidebar">
      <div class="user-profile">
        <div class="dropdown user-pro-body">
          <!--div><img src="${ctx}/GUSAWeb/plugins/images/users/5.jpg" alt="user-img" class="img-circle"></div-->
          <a href="#" class="dropdown-toggle u-dropdown" data-toggle="dropdown" role="button" aria-haspopup="true" aria-expanded="false">
          	<mtag:message key="WEB.M1190GUSAUSERPROFILE.USER_NAME" /><!-- User -->: ${emp_eng_name} <span class="caret"></span>
          </a>
              <ul class="dropdown-menu animated flipInY">
                <li><a href="${ctx}/M1190Action.do?sub=layoutGUSAUserProfile"><i class="ti-user"></i> <mtag:message key="WEB.MYACCOUNTINC.MY_PROFILE" /><!-- My Profile --></a></li>
                  <c:if test="${org_type!='GRO' and org_type!='TPM'}">
                <li><a href="${ctx}/M1190Action.do?sub=layoutGUSAUserAddress"><i class="ti-wallet"></i> <mtag:message key="WEB.WEBLEFTNAV.BILLING_INFORMATION" /><!-- Billing Information --></a></li>
                  </c:if>
                <c:if test="${org_type=='ENTERPRISE'}">
                	<li><a href="${ctx}/M1110action.do?method=listBranch"><i class="ti-volume"></i><mtag:message key="WEB.MYACCOUNTINC.BRANCHES" /><!-- Branches --></a></li>
                </c:if>

                <c:if test="${isAdminUser=='1'}">
                	<li><a href="${ctx}/M1110action.do?method=listUser"><i class="ti-user"></i><mtag:message key="WEB.M1190GUSAUSERPROFILE.USER_NAME" /><!-- Users --></a></li>
                </c:if>
                <c:if test="${org_country=='CANADA' or country_group=='EEA'}">
                <li><a href="${ctx}/m8138MyRMAsAction.do?method=init"><i class="ti-email"></i> <mtag:message key="WEB.M8138MYRMAS.MY_RMA" /><!-- My RMAs --></a></li>
                <li><a href="${ctx}/m6755MyQuotesAction.do?method=init"><i class="ti-info"></i><mtag:message key="WEB.MYACCOUNTINC.MY_QUOTES" /><!-- My Quotes --></a></li>
                </c:if>
                <!--li><a href="my-order.html"><i class="ti-shopping-cart"></i> My Order</a></li>
                <li><a href="my-current-stock.html"><i class="ti-package"></i> My Current Stock</a></li-->
                <li><a href="${ctx}/m3230RegisterProductAction.do?method=init"><i class="ti-write"></i> <mtag:message key="WEB.WEBLEFTNAV.PRODUCT_REGISTRATION" /><!-- Product Registration --></a></li>
                <li role="separator" class="divider"></li>
                <li><a href="${ctx}/logout.jsp"><i class="fa fa-power-off"></i><mtag:message key="WEB.WEBLEFTNAV.LOGOUT" /> <!-- Logout --></a></li>
              </ul>
        </div>
      </div>
      <ul class="nav" id="side-menu">
        <li class="sidebar-search hidden-sm hidden-md hidden-lg">
          <!-- input-group -->
          <!--div class="input-group custom-search-form">
            <input type="text" class="form-control" placeholder="Search...">
            <span class="input-group-btn">
            <button class="btn btn-default" type="button"> <i class="fa fa-search"></i> </button>
            </span> </div-->
          <!-- /input-group -->
        </li>
        <!--li class="nav-small-cap m-t-10"> &nbsp; Main Menu</li-->
        <li><a id="liHome" href="${ctx}/GUSAWeb/web/pages/${country_group=='EEA'?'EMEA':'GUSA'}MenuInstruction.jsp" class="waves-effect"><i class="linea-icon linea-basic fa-fw" data-icon="Z"></i> <span class="hide-menu"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.HOME" /><!-- Home --></span></a>
        </li>
        <li> <a id="liCheckWarranty" href="${ctx}/m1801SearchSNAction.do?method=init" class="waves-effect"><i class="linea-icon linea-elaborate fa-fw" data-icon="l"></i> <span class="hide-menu"><mtag:message key="WEB.M1801SEARCHSN.WARRANTY_CHECK" /><!-- Warranty Check --></span></a>
        </li>
		<c:if test="${org_country=='CANADA'}">
			<li> <a id="liCreateRMA" href="${ctx}/m3340CreateRMAAction.do?method=layoutProduct&funcId=M3340" class="waves-effect"><i class="linea-icon linea-basic fa-fw" data-icon="&#xe005;"></i> <span class="hide-menu"><mtag:message key="WEB.M1801SEARCHSN.CREATE_MRA" /><!-- Create RMA --></span></a>
			</li>
        </c:if>
        <c:if test="${org_country=='USA'  or country_group=='EEA'}">
			<li> <a id="liCreateRMA" href="${ctx}/m3340CreateRMAAction.do?method=layoutProduct&funcId=M3340" class="waves-effect"><i class="linea-icon linea-basic fa-fw" data-icon="&#xe005;"></i> <span class="hide-menu"><mtag:message key="WEB.M1801SEARCHSN.CREATE_MRA" /><!-- Create RMA --></span></a>
			</li>
			<c:if test="${country_group=='EEA' }">
			<li> <a id="liCreateAESRMA" href="${ctx}/m3350CreateAESRMAAction.do?method=layoutProduct" class="waves-effect"><i class="linea-icon linea-basic fa-fw" data-icon="&#xe005;"></i> <span class="hide-menu"><mtag:message key="WEB.CREATE_AES_RMA" />  <!-- Create advance rma RMA --></span></a>
			</li>
			</c:if>
			
	        <li><a id="liOrderParts" href="${ctx}/m3210CreatePartsOrderAction.do?method=layoutOrderItems" class="waves-effect"><i data-icon="A" class="linea-icon linea-ecommerce fa-fw"></i> <span class="hide-menu"><mtag:message key="WEB.M1801SEARCHSN.ORDER_PARTS" /><!-- Order Parts --></span></a>
	        </li>
	        
	        <li><a id="liCreateUpgrade" href="${ctx}/m3340CreateRMAAction.do?method=layoutProduct&funcId=M3341" class="waves-effect"><i data-icon="L" class="linea-icon linea-ecommerce fa-fw"></i> <span class="hide-menu"><mtag:message key="WEB.WEBLEFTNAV.UPGRADE_DEVICE" /><!-- Upgrade Device --></span></a>
	        </li>
	        <c:if test="${org_country=='USA'}">
		        <li><a id="liPartsUsage" href="${ctx}/m4340RecordSMPartsUsageAction.do?method=init" class="waves-effect"><i data-icon="R" class="linea-icon linea-ecommerce fa-fw"></i> <span class="hide-menu"><mtag:message key="WEB.M4340RECORDSMPARTSUSAGE.PARTS_USAGE" /><!-- Parts Usage --></span></a></li>
	        </c:if>
        </c:if>
        <c:if test="${org_country!='USA'  and org_country!='CANADA'  and country_group!='EEA'}">
			<li> <a id="liCreateRMA" href="${ctx}/m3347CreateROWRMAAction.do?method=init" class="waves-effect"><i class="linea-icon linea-basic fa-fw" data-icon="&#xe005;"></i> <span class="hide-menu"><mtag:message key="WEB.M1801SEARCHSN.CREATE_MRA" /><!-- Create RMA --></span></a></li>
            <li> <a id="liCreateAESRMA" href="${ctx}/m3350CreateAESRMAAction.do?method=layoutProduct" class="waves-effect"><i class="linea-icon linea-basic fa-fw" data-icon="&#xe005;"></i> <span class="hide-menu"><mtag:message key="WEB.CREATE_AES_RMA" />  <!-- Create advance rma RMA --></span></a>
            </li>

            <c:if test="${org_country=='MEXICO'  or org_country=='AUSTRALIA' }">
	        	<li><a id="liOrderParts" href="${ctx}/m3210CreatePartsOrderAction.do?method=layoutOrderItems" class="waves-effect"><i data-icon="A" class="linea-icon linea-ecommerce fa-fw"></i> <span class="hide-menu"><mtag:message key="WEB.M1801SEARCHSN.ORDER_PARTS" /><!-- Order Parts --></span></a></li>
			</c:if>
        </c:if>
          <c:if test="${org_country!='USA'  and org_country!='CANADA'}" >
              <li> <a id="liVeretos" href="${ctx}/m3346CreateVideoSwapRMAAction.do?method=layoutProduct" class="waves-effect"><i data-icon="[" class="linea-icon linea-basic fa-fw"></i> <span class="hide-menu"><mtag:message key="WEB.WEBTOP.VIDEO" /></span></a></li>
          </c:if>

        <li>
        	<c:if test="${country_group=='EEA' and isEShopCustomer=='Y'}">
        		<c:set var="eStoreUrl" value="${ctx}/SpSaleMenu.jsp"/>
        		<a href="${eStoreUrl}" target="_blank" class="waves-effect"><i data-icon="o" class="linea-icon linea-ecommerce fa-fw"></i> <span class="hide-menu">e-Store</span></a>
        	</c:if>
        	<c:if test="${org_country=='USA'  }">
        		<c:set var="eStoreUrl" value="https://www.getacestore.com"/>
        		<a href="${eStoreUrl}" target="_blank" class="waves-effect"><i data-icon="o" class="linea-icon linea-ecommerce fa-fw"></i> <span class="hide-menu">e-Store</span></a>
        	</c:if>
        </li>
        <li> <a id="liMyAccount" href="#" class="waves-effect"><i data-icon="P" class="linea-icon linea-basic fa-fw"></i> 
        	<span class="hide-menu"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.MY_ACCOUNT" /><!-- My Account --><span class="fa arrow"></span></span></a>
          <ul class="nav nav-second-level">
            <li> <a href="${ctx}/M1190Action.do?sub=layoutGUSAUserProfile"><mtag:message key="WEB.MYACCOUNTINC.MY_PROFILE" /><!-- My Profile --></a> </li>
              <c:if test="${org_type!='GRO' and org_type!='TPM'}">
            <li><a href="${ctx}/M1190Action.do?sub=layoutGUSAUserAddress"><mtag:message key="WEB.WEBLEFTNAV.BILLING_INFORMATION" /><!-- Billing Information --></a></li>
              </c:if>
			<c:if test="${org_type=='ENTERPRISE'}">
				<li><a href="${ctx}/M1110action.do?method=listBranch"><mtag:message key="WEB.MYACCOUNTINC.BRANCHES" /><!-- Branches --></a></li>
			</c:if>

			<c:if test="${isAdminUser=='1'}">
				<li><a href="${ctx}/M1110action.do?method=listUser"><mtag:message key="WEB.M1190GUSAUSERPROFILE.USER_NAME" /><!-- Users --></a></li>
			</c:if>
			<li><a href="${ctx}/m8138MyRMAsAction.do?method=init"><mtag:message key="WEB.M8138MYRMAS.MY_RMA" /><!-- My RMAs --></a></li>
			<li><a href="${ctx}/m6755MyQuotesAction.do?method=init"><mtag:message key="WEB.MYACCOUNTINC.MY_QUOTES" /><!-- My Quotes --></a></li>
			<c:if test="${org_country=='USA' }">
        	<li><a href="${ctx}/kaDashboardAction.do?method=showDashboard&module=GUSADashboard" class="waves-effect"><mtag:message key="WEB.MYACCOUNTINC.DASHBOARD" /><!-- Dashboard --></a></li>
        	</c:if>

			<!--li><a href="my-order.html">My Order</a></li>
            <li><a href="my-current-stock.html">My Current Stock</a></li-->
			<li><a href="${ctx}/m3230RegisterProductAction.do?method=init"><mtag:message key="WEB.WEBLEFTNAV.PRODUCT_REGISTRATION" /><!-- Product Registration --></a></li>
			<li><a href="${ctx}/biosDriverAction.do?method=init"><mtag:message key="WEB.M3230REGISTERPRODUCT.DOWNLOAD" /><!-- Download --></a></li>
			<c:if test="${not empty ka_customer_name}">
				<li><a href="${ctx}/kaDashboardAction.do?method=initOverview&module=dashboard"><mtag:message key="WEB.MYACCOUNTINC.DASHBOARD" /><!-- Dashboard --></a></li>
			</c:if>
          </ul>
          
        </li>
        <!--li class="nav-small-cap"> &nbsp; Support</li-->
        <c:if test="${org_country=='USA' or org_country=='CANADA' or country_group=='EEA'}">
        <li><a id="liContactUs" href="${ctx}/GUSAWeb/web/pages/contact-us.jsp" class="waves-effect"><i class="fa fa-circle-o text-danger"></i> <span class="hide-menu"><mtag:message key="WEB.WEBLEFTNAV.CONTACT_US" /><!-- Contact Us --></span></a></li>
        </c:if>
        <li><a id="liFAQ"  href="javascript:showFAQPage();" class="waves-effect"><i class="fa fa-circle-o text-info"></i> <span class="hide-menu">FAQ</span></a></li>

        <li><a id="liPrivacy" href="${privacyPolicyId}" class="waves-effect"><i class="fa fa-circle-o text-primary"></i> <span class="hide-menu"><mtag:message key="WEB.WEBLEFTNAV.PRIVACY_POLICY" /><!-- Privacy Policy --></span></a></li>
        <c:if test="${country_group=='EEA' and not empty manualId}">
        <li><a id="liManual" href="/MSS/downloadFileAction.do?REFERENCE_ID=${manualId}" class="waves-effect"><i class="fa fa-circle-o text-success"></i> <span class="hide-menu"><mtag:message key="WEB.USERMANUALS.GSS2MANUAL" /></span></a></li>
        </c:if>
      </ul>
    </div>
  </div>
  </c:if>
  <!-- Left navbar-header end -->
