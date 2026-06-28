
<%@ include file="/Header/TagHeader.jsp"%> 
	
<html lang="en">

	<%@ include file="/GUSAWeb/web/kasp_header/kasp_WebHead.jsp"%>
	
<body class="fix-sidebar">
	
	<%@ include file="/Header/JQueryValidationHeader.jsp"%>
	
<!-- Preloader -->
<div class="preloader">
  <div class="cssload-speeding-wheel"></div>
</div>
<div id="wrapper">
  
  	<%@ include file="/GUSAWeb/web/kasp_header/kasp_WebTop.jsp"%>
	<%@ include file="/GUSAWeb/web/kasp_header/kasp_WebLeftNav.jsp"%>
	
  <!-- Page Content -->
  <div id="page-wrapper">
    <div class="container-fluid">
      <div class="row bg-title">
        <div class="col-lg-3 col-md-4 col-sm-4 col-xs-12">
          <h4 class="page-title">My Account</h4>
        </div>
        <div class="col-lg-9 col-sm-8 col-md-8 col-xs-12">
          <ol class="breadcrumb">
            <li><a href="#">Home</a></li>
            <li class="active">My Account</li>
          </ol>
        </div>
        <!-- /.col-lg-12 -->
      </div>
                
      <!-- .row -->
      <div class="row">
        <div class="col-md-12 col-xs-12">
          <div class="white-box">
            <ul class="nav nav-tabs tabs customtab">
              <li class="active tab"><a href="my-profile.html"> <span class="visible-xs"><i class="fa fa-home"></i></span> <span class="hidden-xs">My Profile</span> </a> </li>
              
              <li><a href="billing-information.html"> <span class="visible-xs"><i class="fa fa-user"></i></span> <span class="hidden-xs">Billing/ Shipping Information</span> </a></li>
              
              <li><a href="my-RMAs.html"> <span class="visible-xs"><i class="fa fa-envelope-o"></i></span> <span class="hidden-xs">My RMAs</span> </a> </li>
              
              <li><a href="my-current-stock.html"> <span class="visible-xs"><i class="fa fa-cog"></i></span> <span class="hidden-xs">My Current Stock</span> </a> </li>
              
              <li><a href="product-registration.html"> <span class="visible-xs"><i class="fa fa-cog"></i></span> <span class="hidden-xs">Product Registration</span> </a> </li>
              
            </ul>
            <div class="tab-content">
              <div class="tab-pane active" id="home">
               <div class="form-group">
				   <div class="col-md-12">
					   <div class="col-md-2 col-sm-12 col-xs-12"><a href="#"><img src="../../plugins/images/users/5.jpg" class="thumb-lg img-rounded" alt="img"></a></div>
				<div class="col-md-10 text-left">
                 <h5 class="font-500">Change Your Photo</h5>
					<p>Photo should be at least 300px x 300px</p>
                 <div class="">
                      <button class="btn btn-danger">Upload Photo</button>
                      <!-- <button class="btn btn-default">Take A Photo</button> -->
                    </div>
                  
                  </div>
				   </div>
               
				  </div><div class="clearfix"></div><hr>
                <form class="form-horizontal form-material">
                  <div class="form-group">
                   <h2 class="col-md-12 text-danger">Basic Information</h2>
                    <label class="col-md-12">User Name</label>
                    <div class="col-md-12">
                      <input type="text" placeholder="Enter your first name" class="form-control form-control-line">
                      <small class="text-danger">Your username should either be an email address.
</small>
                    </div>
                  </div>
                  <div class="form-group">
                    <label class="col-md-12">First Name</label>
                    <div class="col-md-12">
                      <input type="text" placeholder="Enter your first name" class="form-control form-control-line">
                    </div>
                  </div>
                  <div class="form-group">
                    <label class="col-md-12">Last Name</label>
                    <div class="col-md-12">
                      <input type="text" placeholder="Enter your last name" class="form-control form-control-line">
                    </div>
                  </div>
                  <div class="form-group">
                    <label for="example-email" class="col-md-12">Email Address</label>
                    <div class="col-md-12">
                      <input type="email" placeholder="yourmail@yourdomain.com" class="form-control form-control-line" name="example-email" id="example-email">
                    </div>
                  </div>
                  <div class="form-group">
                    <label class="col-sm-12">Currency</label>
                    <div class="col-sm-12">
                      <select class="form-control form-control-line">
                        <option>US Dollars</option>
                        <option>option</option>
                        <option>option</option>
                        <option>option</option>
                        <option>option</option>
                      </select>
                    </div>
                  </div>
                  <div class="form-group">
                   <h2 class="col-md-12 text-danger">Change Password</h2>
                    <label class="col-md-12">Verify Current Password</label>
                    <div class="col-md-12">
                      <input type="password" value="" class="form-control form-control-line">
                    </div>
                  </div>
                  <div class="form-group">
                    <label class="col-md-12">New Password <code>Generate stronger password</code></label>
                    <div class="col-md-12">
                      <input type="password" value="" class="form-control form-control-line">
                      <small class="text-danger">8 characters minimum, One uppercase character, One number.</small>
                    </div>
                  </div>
                  <div class="form-group">
                    <label class="col-md-12">Confirm New Password</label>
                    <div class="col-md-12">
                      <input type="password" value="" class="form-control form-control-line">
                    </div>
                  </div>
                  <div class="form-group">
                    <div class="col-sm-12 text-right">
                      <button class="btn btn-default">Cancel</button>
                      <button class="btn btn-danger">Update</button>
                    </div>
                  </div>
                </form>
              </div>
            </div>
          </div>
        </div>
      </div>
      <!-- /.row -->
      <!-- .right-sidebar -->
      <div class="right-sidebar">
        <div class="slimscrollright">
          <div class="rpanel-title"> Switch Language <span><i class="ti-close right-side-toggle"></i></span> </div>
          <div class="r-panel-body">
            <ul>
              <li><b>Language Options</b></li>
              <li>
                <div class="radio radio-danger">
                  <input type="radio" name="radio" id="radio1" value="option1" checked>
                  <label for="radio1"> English </label>
                </div>
              </li>
              <li>
                <div class="radio radio-danger">
                  <input type="radio" name="radio" id="radio2" value="option2">
                  <label for="radio2"> 简体中文 </label>
                </div>
              </li>
              <li>
                <div class="radio radio-danger">
                  <input type="radio" name="radio" id="radio3" value="option3">
                  <label for="radio3"> 正體中文 </label>
                </div>
              </li>
              <li>
                <div class="radio radio-danger">
                  <input type="radio" name="radio" id="radio4" value="option4">
                  <label for="radio4"> Deutsch </label>
                </div>
              </li>
              <li>
                <div class="radio radio-danger">
                  <input type="radio" name="radio" id="radio5" value="option5">
                  <label for="radio5"> Italiano </label>
                </div>
              </li>
              <li>
                <div class="radio radio-danger">
                  <input type="radio" name="radio" id="radio6" value="option6">
                  <label for="radio6"> Français </label>
                </div>
              </li>
              <li>
                <div class="radio radio-danger">
                  <input type="radio" name="radio" id="radio7" value="option7">
                  <label for="radio7"> Русский </label>
                </div>
              </li>
              <li>
                <div class="radio radio-danger">
                  <input type="radio" name="radio" id="radio8" value="option8">
                  <label for="radio8"> Español </label>
                </div>
              </li>
            </ul>
            
            
          </div>
        </div>
      </div>
      <!-- /.right-sidebar -->
    </div>
    <!-- /.container-fluid -->
    <footer class="footer text-center">Copyright © Getac Inc. All rights reserved. </footer>
  </div>
  <!-- /#page-wrapper -->
</div>

<!-- Sparkline chart JavaScript -->
<script src="../plugins/bower_components/jquery-sparkline/jquery.sparkline.min.js"></script>
<script src="../plugins/bower_components/jquery-sparkline/jquery.charts-sparkline.js"></script>
<!--Style Switcher -->
<script src="../plugins/bower_components/styleswitcher/jQuery.style.switcher.js"></script>
</body>
</html>