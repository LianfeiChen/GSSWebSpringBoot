<!-- VW Menu -->
<c:if test="${not empty isVWLogin}">
  <!-- Top Navigation -->
  <nav class="navbar navbar-default navbar-static-top m-b-0">
    <div class="navbar-header"> <a class="navbar-toggle hidden-sm hidden-md hidden-lg " href="javascript:void(0)" data-toggle="collapse" data-target=".navbar-collapse"><i class="ti-menu"></i></a>
      <div class="top-left-part"><a class="logo" href="#"><span class="hidden-xs"><!--This is dark logo text-->
      	<img src="${ctx}/GUSAWeb/plugins/images/eliteadmin-text.png" alt="home" class="dark-logo" /><!--This is light logo text--><img src="${ctx}/GUSAWeb/plugins/images/eliteadmin-text-dark.png" alt="home" class="light-logo" /></span></a></div>
      <ul class="nav navbar-top-links navbar-left hidden-xs">
        <li><a href="javascript:void(0)" class="open-close hidden-xs waves-effect waves-light"><i class="icon-arrow-left-circle ti-menu"></i></a></li>
        <li  class="text-white m-t-20">
          <!--form role="search" class="app-search hidden-xs">
            <input type="text" placeholder="Search..." class="form-control">
            <a href="search-result.html"><i class="fa fa-search"></i></a>
          </form-->
          <mtag:message key="WEB.WEBTOP.HELLO" /><!-- Hello -->, ${emp_eng_name}!<mtag:message key="WEB.WEBTOP.WELCOME_TO" /><!--  Welcome to Getac service center -->
        </li>
      </ul>
      <ul class="nav navbar-top-links navbar-right pull-right">
        <li class="dropdown"> <a class="dropdown-toggle waves-effect waves-light"  href="${ctx}/GUSAWeb/web/pages/contact-us.jsp"><i class="icon-envelope"></i>
          <div><span class="heartbit"></span><span class="point"></span></div>
          </a>
        </li>
        <!-- /.dropdown -->
        <li class="dropdown"> <a class="dropdown-toggle waves-effect waves-light"  href="${ctx}/m3210CreatePartsOrderAction.do?method=layoutCart"><i class="ti-shopping-cart"></i>
        	<c:if test="${not empty sessionScope.ORDERED_ITEMS_JSON and sessionScope.ORDERED_ITEMS_JSON !='[]'}">
        		<c:set var="cartNotify" value="notify"/>
        	</c:if>
          <div class="${cartNotify}"><span class="heartbit"></span><span class="point"></span></div>
          </a>
        </li>
          <!-- /.dropdown-tasks -->
        <!-- /.dropdown -->
        <!--li class="right-side-toggle"> <a class="waves-effect waves-light" href="javascript:void(0)"><i class="ti-world"></i></a></li-->
        <!-- /.dropdown -->
      </ul>
    </div>
    <!-- /.navbar-header -->
    <!-- /.navbar-top-links -->
    <!-- /.navbar-static-side -->
  </nav>

</c:if>

<!--  other menus -->
<c:if test="${empty isVWLogin}">

  <!-- Top Navigation -->
  <nav class="navbar navbar-default navbar-static-top m-b-0">
    <div class="navbar-header"> <a class="navbar-toggle hidden-sm hidden-md hidden-lg " href="javascript:void(0)" data-toggle="collapse" data-target=".navbar-collapse"><i class="ti-menu"></i></a>
      <div class="top-left-part"><a class="logo" href="#"><span class="hidden-xs"><!--This is dark logo text-->
      	<img src="${ctx}/GUSAWeb/plugins/images/eliteadmin-text.png" alt="home" class="dark-logo" /><!--This is light logo text--><img src="${ctx}/GUSAWeb/plugins/images/eliteadmin-text-dark.png" alt="home" class="light-logo" /></span></a></div>
      <ul class="nav navbar-top-links navbar-left hidden-xs">
        <li><a href="javascript:void(0)" class="open-close hidden-xs waves-effect waves-light"><i class="icon-arrow-left-circle ti-menu"></i></a></li>
        <li  class="text-white m-t-20">
          <!--form role="search" class="app-search hidden-xs">
            <input type="text" placeholder="Search..." class="form-control">
            <a href="search-result.html"><i class="fa fa-search"></i></a>
          </form-->
          <mtag:message key="WEB.WEBTOP.HELLO" /><!-- Hello -->, ${emp_eng_name}!<mtag:message key="WEB.WEBTOP.WELCOME_TO" /><!--  Welcome to Getac service center -->
        </li>
      </ul>
      <ul class="nav navbar-top-links navbar-right pull-right">
      	<c:if test="${org_country=='USA' or org_country=='CANADA' or country_group=='EEA'}">
        <li class="dropdown"> <a class="dropdown-toggle waves-effect waves-light"  href="${ctx}/GUSAWeb/web/pages/contact-us.jsp"><i class="icon-envelope"></i>
          <div><span class="heartbit"></span><span class="point"></span></div>
          </a>
        </li>
        <!-- /.dropdown -->
        <li class="dropdown"> <a class="dropdown-toggle waves-effect waves-light"  href="${ctx}/m3210CreatePartsOrderAction.do?method=layoutCart"><i class="ti-shopping-cart"></i>
        	<c:if test="${not empty sessionScope.ORDERED_ITEMS_JSON and sessionScope.ORDERED_ITEMS_JSON !='[]'}">
        		<c:set var="cartNotify" value="notify"/>
        	</c:if>
          <div class="${cartNotify}"><span class="heartbit"></span><span class="point"></span></div>
          </a>
        </li>
        </c:if>
          <!-- /.dropdown-tasks -->
        <!-- /.dropdown -->
        <!-- .Megamenu -->
        <li class="mega-dropdown">
          <a class="dropdown-toggle waves-effect waves-light" data-toggle="dropdown" href="#"><span class="hidden-xs"></span> <i class="ti-layout-grid3"></i></a>
          <ul class="dropdown-menu mega-dropdown-menu animated bounceInDown">
            <li class="col-sm-3">
              <ul>
                <li class="dropdown-header"><mtag:message key="WEB.WEBTOP.WARRANTY" /><!-- Warranty --></li>
                <li><a href="${ctx}/m1801SearchSNAction.do?method=init"><mtag:message key="WEB.M1801SEARCHSN.WARRANTY_CHECK" /><!-- Warranty Check --></a></li>
				<c:if test="${org_country=='CANADA'}">
                <li><a href="${ctx}/m3340CreateRMAAction.do?method=layoutProduct&funcId=M3340"><mtag:message key="WEB.M1801SEARCHSN.CREATE_MRA" /><!-- Create RMA --></a></li>
				</c:if>
                <c:if test="${org_country=='USA' or country_group=='EEA'}">
	                <li><a href="${ctx}/m3340CreateRMAAction.do?method=layoutProduct&funcId=M3340"><mtag:message key="WEB.M1801SEARCHSN.CREATE_MRA" /><!-- Create RMA --></a></li>
	                <li><a href="${ctx}/m3210CreatePartsOrderAction.do?method=layoutOrderItems"><mtag:message key="WEB.M1801SEARCHSN.ORDER_PARTS" /><!-- Order Parts --></a></li>
	                <li><a href="${ctx}/m3340CreateRMAAction.do?method=layoutProduct&funcId=M3341"><mtag:message key="WEB.WEBTOP.UPGRADE" /><!-- Upgrade --></a></li>
	                <c:if test="${org_country=='USA'}">
		                <li><a href="${ctx}/m3344CreateAESRMAAction.do?method=layoutProduct"><mtag:message key="WEB.WEBTOP.VIDEO" /><!-- Video --></a></li>
		                <li><a href="${ctx}/m4340RecordSMPartsUsageAction.do?method=init"><mtag:message key="WEB.M4340RECORDSMPARTSUSAGE.PARTS_USAGE" /><!-- Parts Usage --></a></li>
	                </c:if>
	                <c:if test="${(org_country=='POLAND' or org_country=='ISRAEL') and TAG_LANG=='en'}">
		                <li><a href="${ctx}/m3346CreateVideoSwapRMAAction.do?method=layoutProduct"><mtag:message key="WEB.WEBTOP.VIDEO" /><!-- Video --></a></li>
	                </c:if>
                </c:if>
		        <c:if test="${org_country!='USA'  and org_country!='CANADA'  and country_group!='EEA'}">
		        	<li><a href="${ctx}/m3347CreateROWRMAAction.do?method=init"><mtag:message key="WEB.M1801SEARCHSN.CREATE_MRA" /><!-- Create RMA --></a></li>
		        </c:if>
                
              </ul>
            </li>
            <c:if test="${org_country=='USA' or org_country=='CANADA' or country_group=='EEA'}">
            <li class="col-sm-3">
              <ul>
	                <li class="dropdown-header"><mtag:message key="WEB.TOP_ORDER" /><!-- Order --></li>
					<c:if test="${country_group=='EEA' and isEShopCustomer=='Y'}">
						<li><a href="${ctx}/SpSaleMenu.jsp" target="_blank">e-Store</a></li>
					</c:if>
					<c:if test="${country_group!='EEA'}">
						<li><a href="https://www.getacestore.com" target="_blank">e-Store</a></li>
					</c:if>
			  </ul>
            </li>
            </c:if>
            <li class="col-sm-3">
              <ul>
                <li class="dropdown-header"><mtag:message key="WEB.WEBTOP.SUPPORT" /><!-- Support --></li>
                <c:if test="${org_country=='USA' or org_country=='CANADA' or country_group=='EEA'}">
                <li><a href="${ctx}/GUSAWeb/web/pages/contact-us.jsp"><mtag:message key="WEB.WEBLEFTNAV.CONTACT_US" /><!-- Contact Us --></a></li>
                </c:if>
                <li><a href="javascript:showFAQPage();">FAQ</a></li>
              </ul>
            </li>
            <li class="col-sm-3">
              <ul>
                <li class="dropdown-header"><mtag:message key="WEB.M1110ADDMODIFYBRANCH.MY_ACCOUNT" /><!-- My Account --></li>
                <li><a href="${ctx}/M1190Action.do?sub=layoutGUSAUserProfile"><mtag:message key="WEB.MYACCOUNTINC.MY_PROFILE" /><!-- My Profile --></a></li>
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
                <!--li><a href="my-order.html">My Order</a></li>
                <li><a href="my-current-stock.html">My Current Stock</a></li-->
                <li><a href="${ctx}/m3230RegisterProductAction.do?method=init"><mtag:message key="WEB.WEBLEFTNAV.PRODUCT_REGISTRATION" /><!-- Product Registration --></a></li>
              </ul>
            </li>
            <li class="col-sm-12 m-t-40 demo-box">
               <div class="row">
               	   <c:if test="${country=='USA' or country=='CANADA'}">
	                  <div class="col-sm-4"><div class="white-box text-center bg-danger"><a href="#" target="_blank" class="text-white"><i class="fa fa-phone fa-3x"></i><br/><mtag:message key="WEB.WEBTOP.HAVE" /><!-- Have a question? Call us now --><br>+1-949-681-2900</a></div></div>
	                  <div class="col-sm-4"><div class="white-box text-center bg-danger"><a href="#" target="_blank" class="text-white"><i class="fa fa-comments-o fa-3x"></i><br/><mtag:message key="WEB.WEBTOP.WE_ARE_OPEN" /><!-- We are open 24/7 --><br/>Mon -Sun 00 -24 (PST)</a></div></div>
	                  <div class="col-sm-4"><div class="white-box text-center bg-danger"><a href="mailto:GetacSupport_US@getac.com" class="text-white"><i class="fa fa-envelope-o fa-3x" data-icon="v"></i><br/><mtag:message key="WEB.WEBTOP.DROP" /><!-- Drop us an email --><br/>GetacSupport_US@getac.com</a></div></div>
                  </c:if>
               	  <c:if test="${country_group=='EEA'}">
						<div class="col-sm-4"><div class="white-box text-center bg-danger"><a href="#" target="_blank" class="text-white"><i class="fa fa-phone fa-3x"></i><br/><mtag:message key="WEB.WEBTOP.HAVE" /><!-- Have a question? Call us now --><br>+44-1952 207228 </a></div></div>
						<div class="col-sm-4"><div class="white-box text-center bg-danger"><a href="mailto:GetacSupport_Europe@getac.com" class="text-white"><i class="fa fa-envelope-o fa-3x" data-icon="v"></i><br/><mtag:message key="WEB.WEBTOP.DROP" /><!-- Drop us an email --><br/>GetacSupport_EU@getac.com</a></div></div>
               	   </c:if>
               </div>
            </li>
          </ul>
        </li>
        <!-- /.Megamenu -->
        <!--li class="right-side-toggle"> <a class="waves-effect waves-light" href="javascript:void(0)"><i class="ti-world"></i></a></li-->
        <!-- /.dropdown -->
      </ul>
    </div>
    <!-- /.navbar-header -->
    <!-- /.navbar-top-links -->
    <!-- /.navbar-static-side -->
  </nav>
</c:if>