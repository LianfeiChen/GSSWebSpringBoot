<%@ include file="/Header/TagHeader.jsp"%>
<html>
<c:if test="${is_KA=='Y'}">
<%@ include file="/GUSAWeb/web/kasp_header/kasp_WebHead.jsp"%>
</c:if>
<c:if test="${is_KA!='Y'}">
<%@ include file="/GUSAWeb/web/header/WebHead.jsp"%>
</c:if>

<body class="fix-sidebar fix-header">
<script type="text/javascript" src="${ctx}/scripts/chart/canvasjs.min.js?ver=1"></script>  
<script type="text/javascript">
	$(document).ready(function(){
		$(document).ready(function(){
		 	$(".preloader").fadeIn();
			getChart();
		});
					
	});

	//show 2 pie charts data	
	function getChart(){
		jQuery.ajax({
		    url: "${ctx}/kaDashboardAction.do",
		    type: "post",
	        dataType: "json",
	        data: {method:'getChartData',module:'dashboard', modelId: $('#modelId').val(), country:$('#country').val()},
	        error: function(data) {
	        	alert("Fail to get chart data!");
	        }, 
	        success: function(data, status) {
				var deviceData=data[0];
				var srData=data[1];
				var perfData = data[2];
				var symptomData = data[3];
				if(deviceData!=null){
					//add onclick call back
					showColumnChart(deviceData, ["MODEL","SHIPPED_QUANTITY"], "deviceChart", "My Purchased Devices",chartSelectedHandler,"COM_MODEL_ID" );
				}else{
					$('#deviceChart').text("No device found!");
				}
				
				if(srData!=null){
					//add onclick call back
					showColumnChart(srData, ["SR_TYPE","SR_QTY"], "srChart", "Service Requests",chartSelectedHandler,"SR_TYPE"); 
				}else{
					$('#srChart').text("No Service Requests found!");
				}
				if(perfData!=null){
					showComboChart(perfData, ["MONTH","SR_QTY","TAT"], "perfChart", "Service Request Performance");
				}else{
					$('#perfChart').text("No Service Requests found!");
				}
				if(symptomData!=null){
					showPieChart(symptomData, ["SYMPTOM","SR_QUANTITY"], "symptomChart", "Reported Failures Symptom");
				}else{
					$('#symptomChart').text("No Service Requests found!");
				}
				$(".preloader").fadeOut();
	        },
		    async:true
		  });
		 
	}
	//show column chart
	function showColumnChart(chartData, aColumns, chartDivId, chartTitle, eventHandler, nameColumn) {

		var dataPts = [];
		for(var iRow=0;iRow<chartData.length;iRow++)
		{
			rowData = {};
			rowData.label =chartData[iRow][aColumns[0]];
			rowData.y =chartData[iRow][aColumns[1]];
			if(nameColumn)
				rowData.name = chartData[iRow][nameColumn];
			dataPts[iRow]=rowData;
		}

		var chartDataOption ={
			type: "column",
			name: chartDivId,
			showInLegend: true,
			toolTipContent: "{y}",
			//yValueFormatString: "#0.#,,. Million",
			legendText: "{indexLabel}",
			dataPoints: dataPts
		};
		if(eventHandler){
			chartDataOption.click = eventHandler;
		}	
		var chart = new CanvasJS.Chart(chartDivId,  {
				theme: "theme2",
				title:{
					text: chartTitle
				},
				data: [
					chartDataOption
				]
			});
		chart.render();
		 
	}
	
	//show a pie chart
	function showPieChart(chartData, aColumns, chartDivId, chartTitle, eventHandler, nameColumn) {

		var dataPts = [];
		for(var iRow=0;iRow<chartData.length;iRow++)
		{
			rowData = {};
			rowData.indexLabel =chartData[iRow][aColumns[0]];
			rowData.y =chartData[iRow][aColumns[1]];
			if(nameColumn)
				rowData.name = chartData[iRow][nameColumn];
			dataPts[iRow]=rowData;
		}

		var chartDataOption ={
			type: "pie",
			name: chartDivId,
			showInLegend: true,
			toolTipContent: "{y} - #percent %",
			//yValueFormatString: "#0.#,,. Million",
			legendText: "{indexLabel}",
			dataPoints: dataPts
		};
		if(eventHandler){
			chartDataOption.click = eventHandler;
		}	
		var chart = new CanvasJS.Chart(chartDivId,  {
				theme: "theme2",
				title:{
					text: chartTitle
				},
				data: [
					chartDataOption
				]
			});
		chart.render();
		 
	}
	//show combo chart
	function showComboChart(chartData, aColumns, chartDivId, chartTitle) {
		var aSeriesData = [];
		//init series
		for(var iS=1;iS<aColumns.length;iS++){
			var dataPts = [];

			for(var iRow=0;iRow<chartData.length;iRow++)
			{
				rowData = {};
				var xVal = chartData[iRow][aColumns[0]];
				if(typeof xVal!='number'){
					rowData.x = (iRow+1);
					rowData.label = xVal;
				}
				else{
					rowData.x = xVal;
				}
				rowData.y =chartData[iRow][aColumns[iS]];
				dataPts[iRow]=rowData;
			}
			var typeName = iS==1?"column":"line";
			var axisYType = "primary";
			if(iS>1)
				axisYType= "secondary";
			aSeriesData[iS-1] ={type:typeName,
				showInLegend: true,	
				legendText: aColumns[iS],
				axisYType : axisYType,
				dataPoints: dataPts
			};
		}

		var chart = new CanvasJS.Chart(chartDivId,
    	{
			theme: "theme2",
			title:{
			  text: chartTitle		      
			},
			axisX:{
				labelAngle: 150
			},
			axisY: {			 			
				title: "SR QTY"
			},
			axisY2: {			 			
				title: "TAT"
			},
			data: aSeriesData
    	});
    	chart.render();
	}
	
	//procedure to process chart click event
	function chartSelectedHandler(evt)
	{
		// alert(evt.dataPoint.y +","+evt.dataPoint.indexLabel);
		if(evt.dataSeries.name=='deviceChart'){
			showDeviceList(evt.dataPoint.name);
		}
		else{
			showSRList(evt.dataPoint.name);
		}
	}
	//show charts and hide detail table
	function backtoChart()
	{
		//show chart
		$("div[id^='divChart']").fadeIn();
		//hide results
		$('#divSRResult').fadeOut();
		$('#divDeviceResult').fadeOut();
	}
	
	//show SR detail List
	function showSRList(srType){
		//hide chart
		$("div[id^='divChart']").fadeOut();
		//show result table
		$('#divSRResult').fadeIn();
		
		$(".preloader").fadeIn();

		jQuery.ajax({
		    url: "${ctx}/kaDashboardAction.do",
		    type: "post",
	        dataType: "json",
	        data: {method:'getSRData',module:'dashboard',srType:srType, modelId: $('#modelId').val(), country:$('#country').val()},
	        error: function(data){
	        	alert("Fail to get SR Info");
	        	$(".preloader").fadeOut();

	        }, 
	        success: function(data, status) {
	    		var aData=[];
	        	for(var i=0;i<data.length;i++){
	        		var aLine = [(i+1),data[i].RMA_LINE_SYS_ID, data[i].SERIAL_NUMBER, 
	        		             data[i].MODEL
	        		             ,data[i].COUNTRY
	        		             ,data[i].WARRANTY_STATUS,data[i].SR_STATUS  ];
	        		aData[i]=aLine;
	        	}
	    	    $('#tblSRList').DataTable( {
	  	    	  "destroy":true,
	  	          "processing": true,
	  	          "data":  aData,
	  	          language: {
	  	        	    'paginate': {
	  	        	      'previous': '<span class="fa fa-angle-left"></span>',
	  	        	      'next': '<span class="fa fa-angle-right"></span>'
	  	        	    }
	  	          }
	  	      	});	    		
	    			
	        	$(".preloader").fadeOut();
	    		
	        },
		    async: true
		  });
	}
	//show purchased device detail list
	function showDeviceList(modelId){
		//hide chart
		$("div[id^='divChart']").fadeOut();
		//show result table
		$('#divDeviceResult').fadeIn();
		 
		$(".preloader").fadeIn();
		jQuery.ajax({
		    url: "${ctx}/kaDashboardAction.do",
		    type: "post",
	        dataType: "json",
	        data: {method:'getDeviceData',module:'dashboard', modelId:modelId, country:$('#country').val()},
	        error: function(data){
	        	alert("Fail to get Purchased Devices Info");
	        	$(".preloader").fadeOut();
	        }, 
	        success: function(data, status) {
	        	var aData=[];
	        	for(var i=0;i<data.length;i++){
	        		var aLine = [(i+1),
	        		             '<button type="button" class="btn btn-default btn-circle m-l-10" data-toggle="modal"  data-target="#exampleModal02" data-whatever="@mdo" onclick="getUnitDetail(\''+data[i].SERIAL_NUMBER+'\',\''+data[i].ITEM_NUMBER+'\')"><i class="fa fa-file-o"></i> </button>'+
	        		             data[i].SERIAL_NUMBER, 
	        		             data[i].MODEL
	        		             , jsonObject2Date(data[i].WARRANTY_EXPIRED_DATE).toLocaleDateString()
	        		             ,data[i].COUNTRY];
	        		aData[i]=aLine;
	        	}
	    	    $('#tblPurchasedDevices').DataTable( {
	  	    	  "destroy":true,
	  	          "processing": true,
	  	          "data":  aData,
	  	          language: {
	  	        	    'paginate': {
	  	        	      'previous': '<span class="fa fa-angle-left"></span>',
	  	        	      'next': '<span class="fa fa-angle-right"></span>'
	  	        	    }
	  	          }
	  	      	});
	    	    $(".preloader").fadeOut();	    	    
	        },
		    async: true
		  }); 
	}
	
	//redirect to download page
	function toBiosDownloadPage(){
		location.href='${ctx}/biosDriverAction.do?method=init';
	}
	
	//show a unit detail
	function getUnitDetail(serialNumber,itemNumber){
		jQuery.ajax({
		    url: "${ctx}/kaDashboardAction.do",
		    type: "post",
	        dataType: "json",
	        data: {method:'getUnitDetail',module:'dashboard',serialNumber:serialNumber,itemNumber:itemNumber},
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
	//submit form
	function refreshDashboard(form){
		$(".preloader").fadeIn();
		backtoChart();
		getChart();
	}
	
</script>
<style type="text/css">
.hasDetail path{
	cursor: pointer;
}
</style>
<!-- Preloader -->
<div class="preloader" id="myPreloader">
  <div class="cssload-speeding-wheel"></div>
</div>


<div id="wrapper">
<c:if test="${is_KA=='Y'}">
		<%@ include file="/GUSAWeb/web/kasp_header/kasp_WebTop.jsp"%>
		<%@ include file="/GUSAWeb/web/kasp_header/kasp_WebLeftNav.jsp"%>
</c:if>
<c:if test="${is_KA!='Y'}">
		<%@ include file="/GUSAWeb/web/header/WebTop.jsp"%>
		<%@ include file="/GUSAWeb/web/header/WebLeftNav.jsp"%>
</c:if>

  <!-- Page Content -->
  <div id="page-wrapper">
    <div class="container-fluid">
      <div class="row bg-title">
        <div class="col-lg-3 col-md-4 col-sm-4 col-xs-12">
          <h4 class="page-title"><mtag:message key="WEB.MYACCOUNTINC.DASHBOARD"/><!-- Dashboard --></h4>
        </div>
        <div class="col-lg-9 col-sm-8 col-md-8 col-xs-12">
          <ol class="breadcrumb">
            <li class="active"><mtag:message key="WEB.MYACCOUNTINC.DASHBOARD"/><!-- Dashboard --></li>
          </ol>
        </div>
        <!-- /.col-lg-12 -->
      </div>
      <html:form method="post" action="/kaDashboardAction">
      	<html:hidden property="method" />
      	<html:hidden property="module" />
       <div class="row">
        <div class="col-sm-12 col-xs-12 col-md-12 col-lg-12">
          <div class="white-box">
            <h3 class="box-title m-b-0"><mtag:message key="WEB.SELECT_BY"/><!-- Select by --></h3>
              <div class="form-group">
                <div class="input-group m-t-10 m-b-display">
                      <div class="col-md-12">
                      	<html:select property="modelId" styleId="modelId"  styleClass="form-control" onchange="refreshDashboard(this.form);" >
                      	<html:optionsCollection property="modelList"/>
                      	</html:select>
                      </div>
					<div class="col-md-12">
                      	<html:select property="country" styleId="country" styleClass="form-control"  onchange="refreshDashboard(this.form);" >
                      	<html:optionsCollection property="countryList"/>
                      	</html:select>
					
					</div>
				</div>
              </div>

          </div>
        </div>  
      </div>
      </html:form>
 
      <!-- /.row of charts -->
      <div class="row" id="divChart1">
        <div class="col-sm-12 col-xs-12 col-md-12 col-lg-6">
          <div class="row">
            <div class="col-lg-12">
              <div class="white-box hasDetail" id="deviceChart"    style="height:300px; padding: 0px;" >
                
              </div>
            </div>
          </div>
          <!-- /Portlet -->
        </div>
        <div class="col-sm-12 col-xs-12 col-md-12 col-lg-6 ">
          <div class="row">
            
            <div class="col-lg-12">
              <div class="white-box hasDetail" id="srChart"    style="height:300px; padding: 0px;" >
                
              </div>
            </div>
          </div>
        </div>
      </div>
      <div class="row" id="divChart2">
        <div class="col-sm-12 col-xs-12 col-md-12 col-lg-6">
          <div class="row">
            <div class="col-lg-12">
              <div class="white-box" id="perfChart"  style="height:300px; padding: 0px;"  >
                
              </div>
            </div>
          </div>
          <!-- /Portlet -->
        </div>
        <div class="col-sm-12 col-xs-12 col-md-12 col-lg-6 ">
          <div class="row">
            
            <div class="col-lg-12">
              <div class="white-box" id="symptomChart"   style="height:300px; padding: 0px;" >
                
              </div>
            </div>
          </div>
        </div>
      </div>
      
      <div class="row">
      	<div class="col-sm-12 col-xs-12 col-md-12 col-lg-12">
      		Click a sect of a chart to drill down to the detail.
      	</div>
      </div>
      <!-- /.row -->
      
      <!-- /.row of table -->
      <div class="row" id="divDeviceResult" style="display:none;">
        <div class="col-sm-12">
          <div class="white-box">
            <div class="alert alert-info"  >Purchased Devices <input type="button" value=" Back " class="btn btn-danger" onclick="backtoChart();"/></div>
            <div class="table-responsive">
                <div id="example23_wrapper" class="dataTables_wrapper">
                   <table id="tblPurchasedDevices" class="display nowrap dataTable"  role="grid" aria-describedby="example23_info" style="width: 100%;">
                    <thead>
                        <tr>
                        	<th>#</th>
                        	<th>Serial Number</th>
                        	<th>Product Model</th>
                        	<th>Warranty Expiration Date</th>
                        	<th>Country</th>
                        </tr>
                    </thead>
                    <tbody id="tbDevice"></tbody>
                    <tfoot>
                        <tr id="trResultFoot">
                        	<th>#</th>
                        	<th>Serial Number</th>
                        	<th>Product Model</th>
                        	<th>Warranty Expiration Date</th>
                        	<th>Country</th>
                        </tr>
                    </tfoot>
                </table>
                </div>
            </div>
          </div>
        </div>
      </div>
      
      <div class="row" id="divSRResult" style="display:none;">
        <div class="col-sm-12">
          <div class="white-box">
            <div class="alert alert-info" >Service Requests <input type="button" value=" Back " class="btn btn-danger" onclick="backtoChart();"/></div>
            <div class="table-responsive">
                <div id="example23_wrapper" class="dataTables_wrapper">
                   <table id="tblSRList" class="display nowrap dataTable"  role="grid" aria-describedby="example23_info" style="width: 100%;">
                    <thead>
                        <tr>
                        	<th>#</th>
                        	<th>SR#</th>
                        	<th>Serial Number</th>
                        	<th>Model</th>
                        	<th>Country</th>
                        </tr>
                    </thead>
                    <tbody id="tbSR"></tbody>
                    <tfoot>
                        <tr>
                        	<th>#</th>
                        	<th>SR#</th>
                        	<th>Serial Number</th>
                        	<th>Model</th>
                        	<th>Country</th>
                        </tr>
                    </tfoot>
                </table>
                </div>
            </div>
          </div>
        </div>
      </div>

		<div class='modal fade' id='exampleModal02' tabindex='-1' role='dialog' aria-labelledby='exampleModalLabel021'>
			<div class='modal-dialog' role='document'>
				<div class='modal-content'>
					<div class='modal-header'>
						<button type='button' class='close' data-dismiss='modal' aria-label='Close'>
							<span aria-hidden='true'>&times;</span>
						</button>
						<h4 class='modal-title' id='exampleModalLabel021'>Selected device's information</h4>
					</div>
					<table data-toggle='table' data-height='250' data-mobile-responsive='true'
						class='table-striped display nowrap dataTable' style='width: 100%'>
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
    <footer class="footer text-center"> Copyright &copy; Getac Inc. All rights reserved. </footer>
  </div>
  <!-- /#page-wrapper -->
</div>
</body>
</html>
