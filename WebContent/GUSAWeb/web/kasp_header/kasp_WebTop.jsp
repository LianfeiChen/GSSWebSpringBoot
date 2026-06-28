<!-- Top Navigation -->
<nav class="navbar navbar-default navbar-static-top m-b-0">
	<div class="navbar-header">
		<!-- Toggle icon for mobile view -->
		<a class="navbar-toggle hidden-sm hidden-md hidden-lg " href="javascript:void(0)" data-toggle="collapse"
			data-target=".navbar-collapse"><i class="ti-menu"></i></a>
		<!-- Search input and Toggle icon -->
		<ul class="nav navbar-top-links navbar-left hidden-xs">
			<li><a href="javascript:void(0)" class="open-close hidden-xs waves-effect waves-light"><i
					class="icon-arrow-left-circle ti-menu"></i></a></li>
		</ul>
		<!-- Search input and Toggle icon -->
		<!-- /.dropdown-messages -->
		<ul class="nav navbar-top-links navbar-right pull-right">
			<li class="text-white m-t-20"><mtag:message key="WEB.WEBTOP.HELLO"/><!-- Hello -->, ${emp_eng_name}! <mtag:message key="WEB.WELCOM_PASP"/><!-- welcome to Getac PASP. --> <!--<form role="search" class="app-search hidden-xs">
            <input type="text" placeholder="Search..." class="form-control">
            <a href="search-result.html"><i class="fa fa-search"></i></a>
          </form>-->
			</li>
			<li class="dropdown"><a class="dropdown-toggle waves-effect waves-light"   href="${ctx}/GUSAWeb/web/pages/contact-us.jsp"> <i
					class="fa fa-envelope"></i>
					<!--div class="notify">
						<span class="heartbit"></span><span class="point"></span>
					</div-->
			</a>
				<!-- /.dropdown-messages -->
			</li>
			<!-- /.dropdown -->
			<li class="dropdown"><a class="dropdown-toggle waves-effect waves-light"  href="${ctx}/m3210CreatePartsOrderAction.do?method=layoutCart"> 
				<i class="fa fa-shopping-basket"></i>
				<!--div class="notify">
					<span class="heartbit"></span><span class="point"></span>
				</div-->
			</a> <!-- /.dropdown-tasks --></li>
			<!-- /.dropdown -->
		</ul>
		<!-- .Logo -->
		<div class="top-left-part">
			<a class="logo" href="#"> <!-- Logo icon image, you can use font-icon also --> <b><img
					src="${ctx}/GUSAWeb/plugins/images/getac_logo.png" alt="home"></b>
				<h2><mtag:message key="WEB.PRIMIER_ACCOUNT_SERVICE_PORTAL"/><!-- Premier Account Service Portal --></h2>
			</a>
		</div>
	</div>
	<!-- /.Logo -->
	<!-- /.navbar-header -->
	<!-- /.navbar-top-links -->
	<!-- /.navbar-static-side -->
</nav>
<!-- End Top Navigation -->