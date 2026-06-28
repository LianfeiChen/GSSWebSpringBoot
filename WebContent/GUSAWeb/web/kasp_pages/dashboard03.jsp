<%@ include file="/Header/TagHeader.jsp"%>
<html lang="en">
<%@ include file="/GUSAWeb/web/kasp_header/kasp_WebHead.jsp"%>
<body>
	<script type="text/javascript">
		$(function(){
			jQuery.ajax({
				    url: "${ctx}/kaDashboardAction.do",
				    type: "post",
			        dataType: "json",
			        data: {method:'getModelList',module:'purchasedDevices'},
			        error: function(data){
			        	alert("Fail to get Model list!");
			        }, 
			        success: function(data, status) {
			        	var options="<option value=''>Product model</option>";
			        	for(var i=0;i<data.length;i++){
			        		options+="<option value='"+data[i].COM_MODEL_ID+"'>"+data[i].MODEL+"</option>";
			        	}
			        	$("#modelSel").empty();
			        	$("#modelSel").append(options);
			        },
				    async:false
				  });
			getShippedQuantityTotal();
		});
		
		function getShippedQuantityTotal(){
			jQuery.ajax({
			    url: "${ctx}/kaDashboardAction.do",
			    type: "post",
		        dataType: "json",
		        data: {method:'getShippedQuantityTotal',module:'purchasedDevices',modelId:$("#modelSel").val()},
		        error: function(data){
		        	alert("Fail to get shipped quantity total!");
		        }, 
		        success: function(data, status) {
		        	var shippedQuantityTotal=data.SHIPPED_QUANTITY;
		        	var str='Total Shipped Qty='+shippedQuantityTotal;
		        	$("#shippedQuantityTotal").text(str);
		        },
			    async:false
			  });
		}
		
		function getPurchasedDevice(){
			$("#shippingDetail").css("display","none");
			purchasedDeviceTal.ajax.reload();
			getShippedQuantityTotal();
		}
		
		function exportExcel(){
			var modelId=$("#modelSel").val();
			location.href="${ctx}/kaDashboardAction.do?method=exportPurchasedDeviceExcel&module=purchasedDevices&modelId="+modelId;
		}
		
		function getShippingDetail(itemNumber,model,country){
			//get data from ajax
			jQuery.ajax({
			    url: "${ctx}/kaDashboardAction.do",
			    type: "post",
		        dataType: "json",
		        data: {method:'getShippingDetailList',module:'purchasedDevices',itemNumber:itemNumber,country:country},
		        error: function(data){
		        	alert("Fail to get Shipping Detail List!");
		        }, 
		        success: function(data, status) {
		        	if(data.data && data.data.length){
		        		//reformat date
		        		for(var iPtr=0;iPtr<data.data.length;iPtr++){
		        			if(data.data[iPtr][2]){
		        				data.data[iPtr][2] = jsonObject2Date(data.data[iPtr][2]).toLocaleDateString();
		        			}
		        			if(data.data[iPtr][3]){
		        				data.data[iPtr][3] = jsonObject2Date(data.data[iPtr][3]).toLocaleDateString();
		        			}
		        		}
		        	
			        	$('#example123').DataTable( {
					    	  "destroy":true,
					          "processing": true,
					          /* "serverSide": true, */
					          "data":   data.data, 
					          language: {
					        	    'paginate': {
					        	      'previous': '<span class="fa fa-angle-left"></span>',
					        	      'next': '<span class="fa fa-angle-right"></span>'
					        	    }
					          }
					      } );
						var info="PN="+itemNumber+";Model="+model+";Country="+country+";";
						$("#shippingDetailInfo").text(info);
						$("#shippingDetail").show();
		        	}
		        	else{
		        		alert("No Shipping Detail found!");
		        	}
		        	
		        },
			    async:false
			  });
			
			
		}
		
		function exportShippingDetail(itemNumber,model,country){
			var modelId=$("#modelSel").val();
			location.href="${ctx}/kaDashboardAction.do?method=exportShippingDetail&module=purchasedDevices&modelId="+model+"&itemNumber="+itemNumber+"&country="+country;
		}
		
		
		function getUnitDetail(serialNumber,itemNumber){
			jQuery.ajax({
			    url: "${ctx}/kaDashboardAction.do",
			    type: "post",
		        dataType: "json",
		        data: {method:'getUnitDetail',module:'purchasedDevices',serialNumber:serialNumber,itemNumber:itemNumber},
		        error: function(data){
		        	alert("Fail to get unit detail!");
		        }, 
		        success: function(data, status) {
		        	warrantyExpiredDate = data.WarrantyExpiredDate;
		        	if(warrantyExpiredDate){
		        		warrantyExpiredDate = jsonObject2Date(warrantyExpiredDate).toLocaleDateString();
		        	}
		        	var dom="<tr id='tr-id-1' class='tr-class-1'><td>System SN</td><td><a href='javascript:void(0);'>"+data.SystemSN
		        			+"</a></td></tr><tr id='tr-id-2' class='tr-class-2'><td>System PN</td><td><a href='javascript:void(0);'>"+data.SystemPN
		        			+"</a></td></tr><tr id='tr-id-3' class='tr-class-3'><td>Model</td><td><a href='javascript:void(0);'>"+data.Model
		        			+"</a></td></tr><tr id='tr-id-3' class='tr-class-3'><td>Warranty Expired Date</td><td><a href='javascript:void(0);'>"+warrantyExpiredDate
		        			+"</a></td></tr><tr id='tr-id-4' class='tr-class-4'><td>Last Shipped Country</td><td><a href='javascript:void(0);'>"+data.LastShippedCountry
		        			+"</a></td></tr><tr id='tr-id-6' class='tr-class-6'><td>BIOS</td><td><a href='javascript:void(0);'>"+data.BIOS
		        			+"</a><button type='button' class='btn btn-default btn-circle m-l-10' onclick='toBiosDownloadPage();'><i class='fa fa-cloud-download'></i> </button></td></tr>"
	                		+"<tr id='tr-id-7' class='tr-class-7'><td>EC FW</td><td><a href='javascript:void(0);'>"+data.ECFW
	                		+"</a><button type='button' class='btn btn-default btn-circle m-l-10' onclick='toBiosDownloadPage();'><i class='fa fa-cloud-download'></i> </button></td></tr>"
	                		+"<tr id='tr-id-8' class='tr-class-8'><td>MAC address</td><td><a href='javascript:void(0);'>"+data.MACaddress
	                		+"</a></td></tr><tr id='tr-id-9' class='tr-class-9'><td>UUID</td><td><a href='javascript:void(0);'>"+data.UUID
	                		+"</a></td></tr><tr id='tr-id-10' class='tr-class-10'><td>IMEI</td><td><a href='javascript:void(0);'>"+data.IMEI
	                		+"</a></td></tr>";
		        	$("#modalBody").html(dom);
		        	//$('#exampleModal02').show();
		        },
			    async:false
			  });
		}
		
		function toBiosDownloadPage(){
			location.href='${ctx}/biosDriverAction.do?method=init';
		}
		
		function getShippingDetailBySn(){
			var serialNumber=$("#snQuery").val();
			if(serialNumber==null||serialNumber==""){
				alert("Please input the serial number");
				return;
			}
			getUnitDetail(serialNumber,'');
		}
	</script>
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
          <h4 class="page-title">Purchased Device List</h4>
        </div>
        <div class="col-lg-9 col-sm-8 col-md-8 col-xs-12">
          
          <ol class="breadcrumb">
            <li><a href="dashboard.html">Dashboard</a></li>
            <li class="active">Purchased Device List</li>
          </ol>
        </div>
        <!-- /.col-lg-12 -->
      </div>
      <div class="row">
        <div class="col-sm-12">
          <div class="white-box">
            <h3 class="box-title m-b-0">Select by</h3>
              <div class="form-group">
                <div class="input-group m-t-10 m-b-display">
                      <div class="col-md-12">
                        <select class="form-control" id="modelSel" onchange="getPurchasedDevice()">
                        	
                       	</select>
                      </div>
				</div>
              </div>
              <div class="col">
                       <h3 class="box-title">OR CHECKING YOUR DEVICE INFORMATION, PLEASE ENTER YOUR SERIAL NUMBER.</h3>
                        <div class="input-group m-l-10">
                      <input type="text" id="snQuery" name="" class="form-control" placeholder="Serial Number">
                      <span class="input-group-btn">
                      <button type="button" class="btn waves-effect waves-light btn-danger btn-custom collapseble" data-toggle="modal" data-target="#exampleModal02" onclick="getShippingDetailBySn()">Query</button>
                      </span> </div>
                      </div> 
          </div>
        </div>  
      </div>
      <div class="row">
        <div class="col-sm-12">
          <div class="white-box">
            <div class="alert alert-info">Purchased Device</div>
            <p class="text-muted m-b-30" id="shippedQuantityTotal"></p>
            <div class="table-responsive">
                <div id="example23_wrapper" class="dataTables_wrapper">
                   <div class="dt-buttons m-b-30">
                   <a class="dt-button buttons-excel buttons-html5" tabindex="0" aria-controls="example23" href="javascript:void(0);" onclick="exportExcel()"><span>Excel</span></a>
                   </div>
                 
			 
                   <table id="example23" class="display nowrap dataTable" cellspacing="0" width="100%" role="grid" aria-describedby="example23_info" style="width: 100%;">
                    <thead>
                        <tr>
                        	<th>No</th>
                        	<th>Model Name</th>
                        	<th>Part Number</th>
                        	<th>Ship to Country</th>
                        	<th>Shipped Quantity</th>
                        </tr>
                    </thead>
                    <tfoot>
                        <tr>
                        	<th>No</th>
                        	<th>Model Name</th>
                        	<th>Part Number</th>
                        	<th>Ship to Country</th>
                        	<th>Shipped Quantity</th>
                        </tr>
                    </tfoot>
                </table>
                </div>
            </div>
          </div>
        </div>
        
      </div>
      <!-- /.row -->
      <!-- .right-sidebar -->
       
      <div class="m-t-15 dn" id="shippingDetail" >
                  <div class="well nonborder"> 
                           
                           <!--box-->
            <div class="alert alert-success">Shipping detail information</div>
            <p class="text-muted m-b-30" id="shippingDetailInfo"></p>
                           
              <table id="example123" class="display nowrap dataTable" cellspacing="0" width="100%" role="grid" aria-describedby="example23_info" style="width: 100%;">
              <thead>
                  <tr role="row">
                  	<th class="sorting" tabindex="0" aria-controls="example123" rowspan="1" colspan="1" aria-label="no" >No</th>
                  	<th class="sorting" tabindex="0" aria-controls="example123" rowspan="1" colspan="1" aria-label="PN: activate to sort column ascending">SN</th>
                  	<th class="sorting_desc" tabindex="0" aria-controls="example123" rowspan="1" colspan="1" aria-label="Office: activate to sort column ascending" aria-sort="descending">Ship Date</th>
                  	<th rowspan="1" colspan="1" class="sorting" aria-label="Age: activate to sort column ascending" tabindex="0" aria-controls="example123">Warranty Expiry Date</th>
                  </tr>
              </thead>
              <tfoot>
                  <tr>
                  	<th rowspan="1" colspan="1">No</th>
                  	<th rowspan="1" colspan="1">SN</th>
                  	<th rowspan="1" colspan="1">Ship Date</th>
                  	<th rowspan="1" colspan="1">Warranty Expiry Date</th>
                  </tr>
              </tfoot>
          </table>
                            <!-- /.box--> </div>
     </div>
      <!-- /.right-sidebar -->
				<div class='modal fade' id='exampleModal02' tabindex='-1' role='dialog' aria-labelledby='exampleModalLabel021'>
					<div class='modal-dialog' role='document'>
						<div class='modal-content'>
							<div class='modal-header'>
								<button type='button' class='close' data-dismiss='modal' aria-label='Close'>
									<span aria-hidden='true'>&times;</span>
								</button>
								<h4 class='modal-title' id='exampleModalLabel021'>Selected device's information</h4>
							</div>
							<table data-toggle='table' data-height='250' data-mobile-responsive='true' class='table-striped display nowrap dataTable'
								style='width: 100%'>
								<thead>
									<tr>
										<th style='width: 40%'>Name</th>
										<th>Info.</th>
									</tr>
								</thead>
								<tbody id='modalBody'></tbody>
							</table>
							<div class='modal-footer'>
								<button type='button' class='btn btn-default' data-dismiss='modal'>Close</button>
							</div>
						</div>
					</div>
				</div>
			</div>
    <!-- /.container-fluid -->
    <footer class="footer text-center">Copyright &copy; Getac Inc. All rights reserved. </footer>
  </div>
  <!-- /#page-wrapper -->
</div>
<!-- /#wrapper -->


<script>

    
    var purchasedDeviceTal=$('#example23').DataTable( {
  	  "destroy":true,
        "processing": true,
        /* "serverSide": true, */
        "ajax": {
      	  	url:"${ctx}/kaDashboardAction.do",
      		type:"POST",
      		data:function(d){
      			d.method='getPurchasedDeviceList';
      			d.module='purchasedDevices';
      			d.modelId=$("#modelSel").val();
      		}
      			  
        },
        language: {
      	    'paginate': {
      	      'previous': '<span class="fa fa-angle-left"></span>',
      	      'next': '<span class="fa fa-angle-right"></span>'
      	    }
        }
    } );
	
	 

  </script>


</body>
</html>
