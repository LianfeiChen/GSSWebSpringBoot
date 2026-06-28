 <!-- Left navbar-header -->
         <div class="navbar-default sidebar" role="navigation">
            <div class="sidebar-nav navbar-collapse slimscrollsidebar">
            	<c:set var="createRMAUrl" value="${ctx}/M3347Action.do?sub=INIT" />
           		<c:set var="contactUSUrl" value="${ctx}/GUSAWeb/web/pages/contact-apac.jsp" />
            	<c:if test="${org_country=='USA'}">
            		<c:set var="createRMAUrl" value="https://service.getac.us/" />
            		<c:set var="contactUSUrl" value="${ctx}/GUSAWeb/web/pages/contact-us.jsp" />
            		
            	</c:if>
            	<c:if test="${org_country=='CANADA'}">
            		<c:set var="createRMAUrl" value="${ctx}/m3340CreateRMAAction.do?method=layoutProduct&funcId=M3340" />
            		<c:set var="contactUSUrl" value="${ctx}/GUSAWeb/web/pages/contact-us.jsp" />
            	</c:if>
            	<c:if test="${org_country=='AUSTRIA' or org_country=='AZERBAIJAN' or org_country=='BELGIUM' or org_country=='BULGARIA' or org_country=='CROATIA' or org_country=='CYPRUS' or org_country=='CZECH REPUBLIC' or org_country=='DENMARK' or org_country=='ESTONIA' or org_country=='FINLAND' or org_country=='FRANCE' or org_country=='GERMANY' or org_country=='GREECE' or org_country=='HUNGARY' or org_country=='IRELAND' or org_country=='ISRAEL' or org_country=='JERSEY' or org_country=='KOSOVO' or org_country=='LATVIA' or org_country=='LITHUANIA' or org_country=='LUXEMBOURG' or org_country=='MALTA' or org_country=='NETHERLANDS' or org_country=='NORWAY' or org_country=='POLAND' or org_country=='PORTUGAL' or org_country=='ROMANIA' or org_country=='SLOVAKIA' or org_country=='SLOVENIA' or org_country=='SPAIN' or org_country=='SWEDEN' or org_country=='SWITZERLAND' or org_country=='TANZANIA' or org_country=='UK' or org_country=='UKRAINE'}">
            		<c:set var="contactUSUrl" value="${ctx}/GUSAWeb/web/pages/contact-emea.jsp" />
            	</c:if>
               <ul class="nav" id="side-menu">
                  <li class="sidebar-search hidden-sm hidden-md hidden-lg">
                     <!-- input-group -->
                     <div class="input-group custom-search-form">
                        <input type="text" class="form-control" placeholder="Search...">
                        <span class="input-group-btn">
                        <button class="btn btn-default" type="button"> <i class="fa fa-search"></i> </button>
                        </span> 
                     </div>
                     <!-- /input-group -->
                  </li>
                  <li class="user-pro"> 
					<a href="#" class="waves-effect"><img src="${logo_url}" alt="user-img" class="img-circle"> <span class="hide-menu">${emp_eng_name}<span class="fa arrow"></span></span></a>
					<ul class="nav nav-second-level collapse">
					  <li><a href="${ctx}/M1190Action.do?sub=layoutGUSAUserProfile"><i class="ti-user"></i><mtag:message key="WEB.MYACCOUNTINC.MY_PROFILE"/> <!-- My Profile --></a></li>
					  <li><a href="${ctx}/M1190Action.do?sub=layoutGUSAUserAddress"><i class="ti-wallet"></i><mtag:message key="WEB.WEBLEFTNAV.BILLING_INFORMATION"/> <!-- Billing Information --></a></li>
					  <li><a href="${ctx}/m8138MyRMAsAction.do?method=init"><i class="ti-email"></i><mtag:message key="WEB.M8138MYRMAS.MY_RMA"/> <!-- My RMAs --></a></li>
					  <!--li><a href="${ctx}/GUSAWeb/web/kasp_pages/my-current-stock.html"><i class="ti-settings"></i> My Current Stock</a></li-->
					  <li><a href="${ctx}/logout.jsp"><i class="fa fa-power-off"></i><mtag:message key="WEB.WEBLEFTNAV.LOGOUT"/> <!-- Logout --></a></li>
					</ul>
		        </li>
                  <!-- User profile-->
                  <li class="nav-small-cap m-t-10">---<mtag:message key="WEB.MAIN_MEUN"/> <!-- Main Menu --></li>
                  <li><a href="${ctx}/m1801SearchSNAction.do?method=init" class="waves-effect"><i class="fa fa-file-text fa-fw" data-icon="l"></i> <span class="hide-menu"><mtag:message key="WEB.M1801SEARCHSN.WARRANTY_CHECK"/><!-- Warranty Check --></span></a></li>
           		<c:if test="${ka_customer_name!='698'}">
                  <li><a id="liCreateRMA" href="${createRMAUrl}" class="waves-effect"><i class="fa fa-cogs fa-fw" data-icon="l"></i> <span class="hide-menu"><mtag:message key="WEB.M1801SEARCHSN.CREATE_MRA"/><!-- Create RMA --></span></a></li>
                 </c:if> 
                  <c:if test="${org_country=='CANADA' or org_country=='USA' }">
                  <li><a id="liOrderParts" href="${ctx}/m3210CreatePartsOrderAction.do?method=layoutOrderItems" class="waves-effect"><i data-icon="A" class="fa fa-suitcase fa-fw"></i> <span class="hide-menu"><mtag:message key="WEB.M1801SEARCHSN.ORDER_PARTS"/><!-- Order Parts --></span></a></li>
                  </c:if>
                  <li><a href="${ctx}/biosDriverAction.do?method=init" class="waves-effect"><i data-icon="A" class="fa fa-download fa-fw"></i> <span class="hide-menu"><mtag:message key="WEB.M3230REGISTERPRODUCT.DOWNLOAD"/><!-- Download --></span></a></li>
                  <li>
                  <a id="liDashboard" href="${ctx}/kaDashboardAction.do?method=initOverview&module=dashboard" class="waves-effect"><i data-icon="A" class="fa fa-bar-chart-o fa-fw"></i>
                  		 <span class="hide-menu"><mtag:message key="WEB.MYACCOUNTINC.DASHBOARD"/><!-- Dashboard --></span></a> 
                   
			          <!--ul class="nav nav-second-level"-->
			            <!--li><a href="${ctx}/kaDashboardAction.do?method=initOverview" class="waves-effect"><i class="fa fa-cubes"></i> <span class="hide-menu">Dashboard</span></a></li-->
			            <!--li><a href="${ctx}/kaDashboardAction.do?method=initPurchasedDevices&module=purchasedDevices" class="waves-effect"><i class="fa fa-database"></i> <span class="hide-menu">Purchased Devices</span></a></li-->
			            <!--li><a href="${ctx}/kaDashboardAction.do?method=initPremiumService&&module=purchasedPssList" class="waves-effect"><i class="fa fa-dashboard"></i> <span class="hide-menu">Purchased PSS</span></a></li-->
			            <!--li><a href="${ctx}/kaDashboardAction.do?method=initSR&module=srStatusList" class="waves-effect"><i class="fa fa-cube"></i> <span class="hide-menu">SR Status & List</span></a></li-->
			          <!--/ul-->
			      </li>
                  
                  <li class=""> <a href="#" id="liMyAccount" class="waves-effect"><i data-icon="P" class="fa fa-user fa-fw"></i> <span class="hide-menu"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.MY_ACCOUNT"/><!-- My Account --><span class="fa arrow"></span></span></a>
			          <ul class="nav nav-second-level " aria-expanded="false" >
			            <li><a href="${ctx}/M1190Action.do?sub=layoutGUSAUserProfile"><mtag:message key="WEB.MYACCOUNTINC.MY_PROFILE"/><!-- My Profile --></a></li>
			            <li><a href="${ctx}/M1190Action.do?sub=layoutGUSAUserAddress"><mtag:message key="WEB.WEBLEFTNAV.BILLING_INFORMATION"/><!-- Billing Information --></a></li>
			            <li><a href="${ctx}/m8138MyRMAsAction.do?method=init"><mtag:message key="WEB.M8138MYRMAS.MY_RMA"/><!-- My RMAs --></a></li>
			            <!--li><a href="${ctx}/GUSAWeb/web/kasp_pages/my-current-stock.html">My Current Stock</a></li-->
						<li><a href="${ctx}/m3230RegisterProductAction.do?method=init"><mtag:message key="WEB.WEBLEFTNAV.PRODUCT_REGISTRATION"/><!-- Product Registration --></a></li>
			            <li><a href="${ctx}/logout.jsp"><mtag:message key="WEB.WEBLEFTNAV.LOGOUT"/><!-- Logout --></a></li>
			          </ul>
       			</li>
              <li><a href="${contactUSUrl}" class="waves-effect"><i class="fa fa-circle-o text-danger"></i> <span class="hide-menu"><mtag:message key="WEB.WEBLEFTNAV.CONTACT_US"/><!-- Contact Us --></span></a></li>
              <!--li><a href="https://www.getacestore.com/faq/" target="_blank" class="waves-effect"><i class="fa fa-circle-o text-info"></i> <span class="hide-menu">FAQ</span></a></li-->
              <li><a href="${ctx}/GUSAWeb/web/pages/privacy-policy.jsp" class="waves-effect"><i class="fa fa-circle-o text-primary"></i> <span class="hide-menu"><mtag:message key="WEB.WEBLEFTNAV.PRIVACY_POLICY"/><!-- Privacy Policy --></span></a></li>
               </ul>
            </div>
         </div>
         <!-- Left navbar-header end -->