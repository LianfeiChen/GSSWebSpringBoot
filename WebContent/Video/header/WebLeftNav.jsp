  <!-- Left navbar-header -->
  <div class="navbar-default sidebar" role="navigation">
    <div class="sidebar-nav navbar-collapse slimscrollsidebar">
      <div class="user-profile">
        <div class="dropdown user-pro-body">
          <!--div><img src="${ctx}/GUSAWeb/plugins/images/users/5.jpg" alt="user-img" class="img-circle"></div-->
          <a href="#" class="dropdown-toggle u-dropdown" data-toggle="dropdown" role="button" aria-haspopup="true" aria-expanded="false">
          	User: ${emp_eng_name} <span class="caret"></span>
          </a>
              <ul class="dropdown-menu animated flipInY">
                <li><a href="${ctx}/M1190Action.do?sub=layoutGUSAUserProfile"><i class="ti-user"></i> My Profile</a></li>
                <li><a href="${ctx}/M1190Action.do?sub=layoutGUSAUserAddress"><i class="ti-wallet"></i> Billing Information</a></li>
                 
                 
                <li><a href="${ctx}/m8138MyRMAsAction.do?method=init"><i class="ti-email"></i> My RMAs</a></li>
                  
                <li role="separator" class="divider"></li>
                <li><a href="${ctx}/logout.jsp?redirectUrl=${ctx}/Video"><i class="fa fa-power-off"></i> Logout</a></li>
              </ul>
        </div>
      </div>
      <ul class="nav" id="side-menu">
        <li class="sidebar-search hidden-sm hidden-md hidden-lg">
 
        </li>
        <!--li class="nav-small-cap m-t-10"> &nbsp; Main Menu</li-->
        <li><a id="liHome" href="${ctx}/Video/VideoMenuInstruction.jsp" class="waves-effect"><i class="linea-icon linea-basic fa-fw" data-icon="Z"></i> <span class="hide-menu">Home</span></a>
        </li>
        <li> <a id="liCheckWarranty" href="${ctx}/m1801SearchSNAction.do?method=init" class="waves-effect"><i class="linea-icon linea-elaborate fa-fw" data-icon="l"></i> <span class="hide-menu">Warranty Check</span></a>
        </li>
       	<li><a id="liVeretos" href="${ctx}/m3344CreateAESRMAAction.do?method=layoutProduct" class="waves-effect"><i data-icon="[" class="linea-icon linea-basic fa-fw"></i> <span class="hide-menu">Create Video SR</span></a></li>
        <c:if test="${com_sys_id=='com0041083'}">
        <li><a id="liPartsOrder" href="${ctx}/m3260CreateVideoPartsOrderAction.do?method=videoPartsList" class="waves-effect">
          <i data-icon="A" class="linea-icon linea-ecommerce fa-fw"></i> <span class="hide-menu">Create Parts Order</span></a></li>
        </c:if>
       	<!--li><a href="${ctx}/Video/LaunchVideoEstore.jsp"  target="_blank" class="waves-effect"><i data-icon="o" class="linea-icon linea-ecommerce fa-fw"></i> <span class="hide-menu">e-Store</span></a></li-->
       	

        <li> <a id="liMyAccount" href="#" class="waves-effect"><i data-icon="P" class="linea-icon linea-basic fa-fw"></i> <span class="hide-menu">My Account<span class="fa arrow"></span></span></a>
          <ul class="nav nav-second-level">
            <li> <a href="${ctx}/M1190Action.do?sub=layoutGUSAUserProfile">My Profile</a> </li>
            <li><a href="${ctx}/M1190Action.do?sub=layoutGUSAUserAddress">Billing Information</a></li>
			<li><a href="${ctx}/m8138MyRMAsAction.do?method=init">My RMAs</a></li>
          </ul>
          
        </li>
        <!--li class="nav-small-cap"> &nbsp; Support</li-->
        <li><a id="liContactUs" href="${ctx}/Video/contact-us.jsp" class="waves-effect"><i class="fa fa-circle-o text-danger"></i> <span class="hide-menu">Contact Us</span></a></li>
   
        <!--li><a id="liPrivacy" href="${ctx}/GUSAWeb/web/pages/privacy-policy.jsp" class="waves-effect"><i class="fa fa-circle-o text-primary"></i> <span class="hide-menu">Privacy Policy</span></a></li-->
      </ul>
    </div>
  </div>
  <!-- Left navbar-header end -->
