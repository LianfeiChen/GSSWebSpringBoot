<%@ include file="/Header/TagHeader.jsp"%>
<html lang="en">
<%@ include file="/GUSAWeb/web/kasp_header/kasp_WebHead.jsp"%>
<body>
	<script>
	var pssTal=null;
	 $(document).ready(function(){
 		pssTal=$('#example23').DataTable( {
		"destroy":true,
        "processing": true,
        /* "serverSide": true, */
        "ajax": {
      	  	url:"${ctx}/kaDashboardAction.do",
      		type:"POST",
      		data:function(d){
      			d.method='getPssList';
      			d.module='purchasedPssList';
      			d.modelId=$("#modelSel").val();
      		}
      			  
        },
	  language: {
	    'paginate': {
	      'previous': '<span class="fa fa-angle-left"></span>',
	      'next': '<span class="fa fa-angle-right"></span>'
	    }
	  }
		});
	 });
  </script>
	<script type="text/javascript">
		$(function(){
			jQuery.ajax({
				    url: "${ctx}/kaDashboardAction.do",
				    type: "post",
			        dataType: "json",
			        data: {method:'getModelList',module:'purchasedPssList'},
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
		});
		
		function getPssDetail(itemNumber){
			var title="PSS of "+itemNumber;
			$("#pssDetailTitle").text(title);
				$('#example123').DataTable( {
					"destroy":true,
			        "processing": true,
			        "ajax": {
			      	  	url:"${ctx}/kaDashboardAction.do",
			      		type:"POST",
			      		data:function(d){
			      			d.method='getPssDetailList';
			      			d.module='purchasedPssList';
			      			d.itemNumber=itemNumber;
			      		}
			        },
				  language: {
				    'paginate': {
				      'previous': '<span class="fa fa-angle-left"></span>',
				      'next': '<span class="fa fa-angle-right"></span>'
				    }
				  }
			});
			$("#pssDetailDiv").show(1000);
		}
		function downloadPSSDetail(itemNumber){
			//download PSS detail by PSS item number
			$('#itemNumber').val(itemNumber);
			$('#method').val('exportPssDetail');
			$('#module').val('purchasedPssList');
			 var dc = new DownloadController($('form')[0].action,$('form')[0]);
			 dc.downloadByIFrame();
		}
		function getPssList(){
			pssTal.ajax.reload();
		}
		
		function exportExcel(){
			var modelId=$("#modelSel").val();
			location.href="${ctx}/kaDashboardAction.do?method=exportPssExcel&module=purchasedPssList&modelId="+modelId;
		}
	</script>
<!-- Preloader -->
<div class="preloader">
  <div class="cssload-speeding-wheel"></div>
</div>
<div id="wrapper">
  		<%@ include file="/GUSAWeb/web/kasp_header/kasp_WebTop.jsp"%>
		<%@ include file="/GUSAWeb/web/kasp_header/kasp_WebLeftNav.jsp"%>
	<html:form styleId="kaDashboardActionForm" action="/kaDashboardAction" method="post" >
		<input type="hidden" name="method" id="method" value=""/>
		<input type="hidden" name="itemNumber" id="itemNumber" value=""/>
		<input type="hidden" name="module" id="module" value=""/>
	</html:form>
  <!-- Page Content -->
  <div id="page-wrapper">
    <div class="container-fluid">
      <div class="row bg-title">
        <div class="col-lg-3 col-md-4 col-sm-4 col-xs-12">
          <h4 class="page-title">Purchased PSS List</h4>
        </div>
        <div class="col-lg-9 col-sm-8 col-md-8 col-xs-12">
          
          <ol class="breadcrumb">
            <li><a href="dashboard.html">Dashboard</a></li>
            <li class="active">Purchased PSS List</li>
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
                        <select class="form-control" id="modelSel" onchange="getPssList()">
                       	</select>
                      </div>
				</div>
              </div>
          </div>
        </div>  
      </div>
      <div class="row">
        <div class="col-sm-12">
          <div class="white-box">
            <div class="alert alert-info">${ka_customer_name} PSS Information</div>
            <p class="text-muted m-b-30">Premium Service Item</p>
            <div class="table-responsive">
                <div id="example23_wrapper" class="dataTables_wrapper">
                   <div class="dt-buttons">
                   <a class="dt-button buttons-excel buttons-html5" tabindex="0" aria-controls="example23" href="javascript:void(0);" onclick="exportExcel()"><span>Excel</span></a>
                   </div>
                   <table id="example23" class="display nowrap dataTable" cellspacing="0" width="100%" role="grid" aria-describedby="example23_info" style="width: 100%;">
                    <thead>
                        <tr>
                        	<th>No</th>
                        	<th>PSS SKU ID</th>
                        	<th>Description</th>
                        	<th>Qty</th>
                        </tr>
                    </thead>
                    <tfoot>
                        <tr>
                        	<th>No</th>
                        	<th>PSS SKU ID</th>
                        	<th>Description</th>
                        	<th>Qty</th>
                        </tr>
                    </tfoot>
                    <tbody>
                    	 
                    </tbody>
                </table>
                </div>
            </div>
          </div>
        </div>
        
      </div>
      <!-- /.row -->
       
      <div class="m-t-15 collapseblebox dn" id="pssDetailDiv">
                  <div class="well nonborder"> 
                           
                           <!--box-->
            <div class="alert alert-success" id="pssDetailTitle"></div>
                            <p class="text-muted"></p>
                            <table id="example123" class="display nowrap dataTable" cellspacing="0" width="100%" role="grid" aria-describedby="example23_info" style="width: 100%;">
                    <thead>
                        <tr role="row">
                        	<th class="sorting" tabindex="0" aria-controls="example123" rowspan="1" colspan="1" aria-label="no" >No</th>
                        	<th class="sorting" tabindex="0" aria-controls="example123" rowspan="1" colspan="1" aria-label="PN: activate to sort column ascending">Model</th>
                        	<th class="sorting_desc" tabindex="0" aria-controls="example123" rowspan="1" colspan="1" aria-label="Office: activate to sort column ascending" aria-sort="descending">Serial Number</th>
                        </tr>
                    </thead>
                    <tfoot>
                        <tr>
                        	<th rowspan="1" colspan="1">No</th>
                        	<th rowspan="1" colspan="1">Model</th>
                        	<th rowspan="1" colspan="1">Serial Number</th>
                        </tr>
                    </tfoot>
                   
                </table>
                            <!-- /.box--> </div>
                </div>
      <!-- /.right-sidebar -->
    </div>
    <!-- /.container-fluid -->
    <footer class="footer text-center">Copyright &copy; Getac Inc. All rights reserved. </footer>
  </div>
  <!-- /#page-wrapper -->
</div>
</body>
</html>
