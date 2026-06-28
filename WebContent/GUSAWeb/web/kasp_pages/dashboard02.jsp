<%@ include file="/Header/TagHeader.jsp"%>
<html>
<%@ include file="/GUSAWeb/web/kasp_header/kasp_WebHead.jsp"%>
<body class="fix-sidebar fix-header">
<!-- Plugin JavaScript -->
<script src="${ctx}/GUSAWeb/plugins/bower_components/moment/moment.js"></script>
<script src="${ctx}/GUSAWeb/plugins/bower_components/bootstrap-datepicker/bootstrap-datepicker.min.js"></script>
<script src="${ctx}/GUSAWeb/plugins/bower_components/bootstrap-daterangepicker/daterangepicker.js"></script>

<!-- Custom Theme JavaScript -->
<script src="${ctx}/GUSAWeb/web/kasp_js/dashboard3.js"></script>
	
	<script type="text/javascript">
	var inHouseTable=null;
	var historyTable=null;
	 $(document).ready(function(){
		//Colepsible toggle
		 $(".collapseble").click(function () {
		     $(".collapseblebox").fadeToggle(350);
		 });
		
		  inHouseTable=$('#example23').DataTable( {
	  	  "destroy":true,
	        "processing": true,
	        /* "serverSide": true, */
	        "ajax": {
	      	  	url:"${ctx}/kaDashboardAction.do?method=getInHouseSrList&module=srStatusList",
	      		type:"POST",
	      		data:function(d){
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
	    
	    historyTable=$('#example123').DataTable( {
	  	  "destroy":true,
	        "processing": true,
	        /* "serverSide": true, */
	        "ajax": {
	    	  	url:"${ctx}/kaDashboardAction.do?method=getHistorySrList&module=srStatusList",
	  		type:"POST",
	  		data:function(d){
	  			d.modelId=$("#modelSel").val();
	  			d.rangeTime=$("input[name='daterange']").val();
	  		}
	  			  
	    },
	        language: {
	      	    'paginate': {
	      	      'previous': '<span class="fa fa-angle-left"></span>',
	      	      'next': '<span class="fa fa-angle-right"></span>'
	      	    }
	        }
	    } );
	    
	 // Date Picker
	    jQuery('.mydatepicker, #datepicker').datepicker();
	    jQuery('#datepicker-autoclose').datepicker({
	        autoclose: true,
	        todayHighlight: true
	      });
	      
	    jQuery('#date-range').datepicker({
	        toggleActive: true
	      });
	    jQuery('#datepicker-inline').datepicker({
	        
	        todayHighlight: true
	      });

		// Daterange picker
	
		$('.input-daterange-datepicker').daterangepicker({
		          buttonClasses: ['btn', 'btn-sm'],
		                applyClass: 'btn-danger',
		                cancelClass: 'btn-inverse'
		        });
		            $('.input-daterange-timepicker').daterangepicker({
		                timePicker: true,
		                format: 'MM/DD/YYYY h:mm A',
		                timePickerIncrement: 30,
		                timePicker12Hour: true,
		                timePickerSeconds: false,
		                buttonClasses: ['btn', 'btn-sm'],
		                applyClass: 'btn-danger',
		                cancelClass: 'btn-inverse'
		            });
		            $('.input-limit-datepicker').daterangepicker({
		                format: 'MM/DD/YYYY',
		                minDate: '06/01/2015',
		                maxDate: '06/30/2015',
		                buttonClasses: ['btn', 'btn-sm'],
		                applyClass: 'btn-danger',
		                cancelClass: 'btn-inverse',
		                dateLimit: {
		                    days: 6
		                }
		            });
	    
	 });	    
	</script>
	    
	<script type="text/javascript">
		$(document).ready(function(){
			jQuery.ajax({
				    url: "${ctx}/kaDashboardAction.do",
				    type: "post",
			        dataType: "json",
			        data: {method:'getModelList',module:'srStatusList'},
			        error: function(data) {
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
			getChart();
		});
		
		function getChart(){
			var modelId=$("#modelSel").val();
			var iwAppledNum=0;
        	var oowAppledNum=0;
        	var iwInRepair=0;
        	var oowInRepair=0;
        	var iwShipped=0;
        	var oowShipped=0;
			jQuery.ajax({
			    url: "${ctx}/kaDashboardAction.do",
			    type: "post",
		        dataType: "json",
		        data: {method:'getChartData',module:'srStatusList',modelId:modelId},
		        error: function(data) {
		        	alert("Fail to get chart data!");
		        }, 
		        success: function(data, status) {
		        	var iwDom="";
		        	var oowDom="";
					var iwData=data[0];
					var oowData=data[1];
					if(iwData!=null){
						for(var i=0;i<iwData.length;i++){
			        		if(iwData[i].RMA_TYPE=="Applied"){
			        			iwAppledNum=iwData[i].RMA_QTY;
			        			iwDom+="<h5 class='text-muted'>"+iwData[i].RMA_TYPE+"-"+iwData[i].RMA_QTY+"</h5> ";
			        		}else if(iwData[i].RMA_TYPE=="In Repair"){
			        			iwInRepair=iwData[i].RMA_QTY;
			        			iwDom+="<h5 class='text-primary'>"+iwData[i].RMA_TYPE+"-"+iwData[i].RMA_QTY+"</h5> ";
			        		}else if(iwData[i].RMA_TYPE=="Shipped"){
			        			iwShipped=iwData[i].RMA_QTY;
			        			iwDom+="<h5 class='text-info'>"+iwData[i].RMA_TYPE+"-"+iwData[i].RMA_QTY+"</h5> ";
			        		}
			        	}
					
		        	
			        	var iwQtyTotal=iwAppledNum+iwInRepair+iwShipped;
			        	iwDom="<h3 class='box-title'>IW Service Request (QTY="+iwQtyTotal+")</h3><div class='col-md-6 col-sm-6 col-xs-6  m-t-30'>"
			        			+iwDom+"</div><div id='iwSparkline' class='text-center'><canvas width='200' height='200' style='display: inline-block; width: 200px; height: 200px; vertical-align: top;'>"
			        			+"</canvas></div>";
			        	$("#IWChart").empty();
			        	$("#IWChart").append(iwDom);
					}
					if(oowData!=null){
						for(var i=0;i<oowData.length;i++){
			        		if(oowData[i].RMA_TYPE=="Applied"){
			        			oowAppledNum=oowData[i].RMA_QTY;
			        			oowDom+="<h5 class='text-muted'>"+oowData[i].RMA_TYPE+"-"+oowData[i].RMA_QTY+"</h5> ";
			        		}else if(oowData[i].RMA_TYPE=="In Repair"){
			        			oowInRepair=oowData[i].RMA_QTY;
			        			oowDom+="<h5 class='text-primary'>"+oowData[i].RMA_TYPE+"-"+oowData[i].RMA_QTY+"</h5> ";
			        		}else if(oowData[i].RMA_TYPE=="Shipped"){
			        			oowShipped=oowData[i].RMA_QTY;
			        			oowDom+="<h5 class='text-info'>"+oowData[i].RMA_TYPE+"-"+oowData[i].RMA_QTY+"</h5> ";
			        		}
			        	}
					
		        	
			        	var oowQtyTotal=oowAppledNum+oowInRepair+oowShipped;
			        	oowDom="<h3 class='box-title'>OOW Service Request (QTY="+oowQtyTotal+")</h3><div class='col-md-6 col-sm-6 col-xs-6  m-t-30'>"
			        			+oowDom+"</div><div id='oowSparkline' class='text-center'><canvas width='200' height='200' style='display: inline-block; width: 200px; height: 200px; vertical-align: top;'>"
			        			+"</canvas></div>";
			        	$("#OOWChart").empty();
			        	$("#OOWChart").append(oowDom);
					}
		        },
			    async:false
			  });
			$('#iwSparkline').sparkline([iwAppledNum, iwInRepair, iwShipped], {
	            type: 'pie',
	            height: '200',
	            resize: true,
	            sliceColors: ['#bbbbbb', '#6164c1', '#13dafe']
	        });
			$('#oowSparkline').sparkline([oowAppledNum, oowInRepair, oowShipped], {
	            type: 'pie',
	            height: '200',
	            resize: true,
	            sliceColors: ['#bbbbbb', '#6164c1', '#13dafe']
	        });
		}
		
		function getData(){
			getChart();
			getSrList()
		}
		
		function getSrList(){
			inHouseTable.ajax.reload();
			historyTable.ajax.reload();
		}
		
		function exportExcel(a){
			if(a==1){
				var modelId=$("#modelSel").val();
				location.href="${ctx}/kaDashboardAction.do?method=exportInHouseExcel&module=srStatusList&modelId="+modelId;
			}else if(a==2){
				var modelId=$("#modelSel").val();
				var rangeTime=$("input[name='daterange']").val();
				location.href="${ctx}/kaDashboardAction.do?method=exportHistoryExcel&module=srStatusList&modelId="+modelId+"&rangeTime="+rangeTime;
			}
		}
		
		function getHistorySrListByDate(){
			if(historyTable)
			historyTable.ajax.reload();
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
          <h4 class="page-title">SR Status &amp; List</h4>
        </div>
        <div class="col-lg-9 col-sm-8 col-md-8 col-xs-12">
          <ol class="breadcrumb">
            <li><a href="dashboard.html">Dashboard</a></li>
            <li class="active">SR Status &amp; List</li>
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
                        <select class="form-control" id="modelSel" onchange="getData()">
                          <option value="" >Product model</option>
							
                       	</select>
                      </div>
				</div>
              </div>
                      <!-- <div class="col">
                       <h3 class="box-title">OR CHECKING YOUR DEVICE INFORMATION, PLEASE ENTER YOUR SERIAL NUMBER.</h3>
                        <div class="input-group m-l-10">
                      <input type="text" id="" name="" class="form-control" placeholder="Serial Number">
                      <span class="input-group-btn">
                      <button type="button" class="btn waves-effect waves-light btn-danger btn-custom collapseble">Query</button>
                      </span> </div>
                      </div> -->  
          </div>
        </div>  
      </div>
      <!-- row -->
      <div class="row">
        <div class="col-md-12">
          <div class="white-box">
          <!-- <h3>Project name : <this class="text-danger">BMW Project A</this></h3> -->
          	<div class="alert alert-danger">SR Status IW / OOW
          	<button type="button" class="m-b-rr btn waves-effect waves-light btn-default collapseble">SR List</button>
          	</div>
          </div>
        </div>
      </div>
      <!-- /.row -->
      <div class="row">
        <div class="col-sm-12 col-xs-12 col-md-12 col-lg-6">
          <div class="row">
            <div class="col-lg-12">
              <div class="white-box" id="IWChart">
                <!-- <h3 class="box-title">IW SR(QTY=558)</h3>
               	<div class="col-md-6 col-sm-6 col-xs-6  m-t-30">
	               	<h5 class="text-muted">Appled-6</h5> 
	                <h5 class="text-primary">In Repair-22</h5>
	                <h5 class="text-info">Shipped-530</h5>
                </div>
                <div id="sparkline11" class="text-center"><canvas width="200" height="200" style="display: inline-block; width: 200px; height: 200px; vertical-align: top;"></canvas></div> -->
              </div>
            </div>
          </div>
          <!-- /Portlet -->
        </div>
        <div class="col-sm-12 col-xs-12 col-md-12 col-lg-6 ">
          <div class="row">
            
            <div class="col-lg-12">
              <div class="white-box" id="OOWChart">
                <!-- <h3 class="box-title">OOW SR(QTY=45)</h3>
                <div class="col-md-6 col-sm-6 col-xs-6  m-t-30">
                <h5 class="text-primary">In Repair-22</h5>
                <h5 class="text-info">Shipped-530</h5>
                <h5 class="text-muted">Appled-6</h5> </div>
                <div id="sparkline50" class="text-center"><canvas width="200" height="200" style="display: inline-block; width: 200px; height: 200px; vertical-align: top;"></canvas></div> -->
              </div>
            </div>
          </div>
        </div>
      </div>
      <div class="m-t-15 collapseblebox dn">
                  <div class="well nonborder"> 
                 <div class="alert alert-danger">In House SR List</div>
                           
                           <!--box-->
                            <div class="row">
        <div class="col-sm-12">
          <div class="white-box">
            <div class="table-responsive">
            	<div class="dt-buttons m-b-30">
                   <a class="dt-button buttons-excel buttons-html5" tabindex="0" aria-controls="example23" href="javascript:void(0)" onclick="exportExcel(1)"><span>Excel</span></a>
                   <!-- <a class="dt-button buttons-pdf buttons-html5" tabindex="0" aria-controls="example23" href="#"><span>PDF</span></a>
                   <a class="dt-button buttons-print" tabindex="0" aria-controls="example23" href="#"><span>Print</span></a> -->
                   </div>
                <!-- <div class="fileupload btn btn-danger btn-rounded waves-effect waves-light m-t-rr"><span><i class="ion-upload m-r-5"></i>View full report</span>
              	</div> -->
                <table id="example23" class="display nowrap" cellspacing="0" width="100%">
                   
                    <thead>
                        <tr>
                            <th>No</th>
                            <th>SR No</th>
                            <th>S/N</th>
                            <th>Model</th>
                            <th>Country</th>
                            <th>Warranty Status</th>
                            <th>SR Satus</th>
                        </tr>
                    </thead>
                    <tfoot>
                        <tr>
                            <th>No</th>
                            <th>SR No</th>
                            <th>S/N</th>
                            <th>Model</th>
                            <th>Country</th>
                            <th>Warranty Status</th>
                            <th>SR Satus</th>
                        </tr>
                    </tfoot>
                   <%--  <tbody>
                    	<c:if test="${not empty kaDashboardActionForm.inHouseSrList}">
						<c:forEach items="${kaDashboardActionForm.inHouseSrList}" var="item" varStatus="itemStatus">
                        <tr>
                            <th>${itemStatus.count }</th>
                            <td>${item.RMA_LINE_SYS_ID }</td>
                            <td>${item.SN }</td>
                            <td>${item.MODEL_NAME }</td>
                            <td>${item.COUNTRY }</td>
                            <td>${item.RMA_STATUS }</td>
                            <td>${item.RMA_STATUS }</td>
                        </tr>
                       </c:forEach>
                       </c:if>
                    </tbody> --%>
                </table>
            </div>
          </div>
        </div>
      </div>
                            
                            <div class="row m-t-b">
        <div class="col-sm-12">
         <div class="alert alert-danger">SR History List</div>
          <div class="white-box">
            <div class="table-responsive">
                   <div class="dt-buttons">
                   <a class="dt-button buttons-excel buttons-html5" tabindex="0" aria-controls="example123" href="javascript:void(0)" onclick="exportExcel(2)"><span>Excel</span></a>
                   <!-- <a class="dt-button buttons-pdf buttons-html5" tabindex="0" aria-controls="example123" href="#"><span>PDF</span></a>
                   <a class="dt-button buttons-print" tabindex="0" aria-controls="example123" href="#"><span>Print</span></a> -->
                   </div>
        <div class="col-sm-12 m-b-30">
            <div class="row">
                <div class="example">
                  <h5 class="box-title m-t-30">SR Ship Date</h5>
                  <input class="form-control input-daterange-datepicker" type="text" name="daterange" value="02/01/2017 - 02/28/2017" style="width: 20%" onchange="getHistorySrListByDate()">
                </div>
                <!-- <div class="fileupload btn btn-danger btn-rounded waves-effect waves-light m-t-rr"><span><i class="ion-upload m-r-5"></i>View full report</span>
              </div> -->
            </div>
        </div><table id="example123" class="display nowrap" cellspacing="0" width="100%">
                
                    <thead>
                        <tr>
                            <th>No</th>
                            <th>SR No</th>
                            <th>S/N</th>
                            <th>Model</th>
                            <th>Country</th>
                            <th>SR Ship Date</th>
                        </tr>
                    </thead>
                    <tfoot>
                        <tr>
                            <th>No</th>
                            <th>SR No</th>
                            <th>S/N</th>
                            <th>Model</th>
                            <th>Country</th>
                            <th>SR Ship Date</th>
                        </tr>
                    </tfoot>
                </table>
            </div>
          </div>
        </div>
      </div>
                            <!-- /.box--> </div>
                </div>
      <!-- /.row -->

    </div>
    <!-- /.container-fluid -->
    <footer class="footer text-center"> Copyright &copy; Getac Inc. All rights reserved. </footer>
  </div>
  <!-- /#page-wrapper -->
</div>
</body>
</html>
