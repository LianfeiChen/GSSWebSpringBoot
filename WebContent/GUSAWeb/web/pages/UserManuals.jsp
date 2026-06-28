<%@ include file="/Header/TagHeader.jsp"%>
<html>
<%@ include file="/GUSAWeb/web/header/WebHead.jsp"%>

<body  >
 
<script type="text/javascript">
	var b300TextTag='<mtag:message key="WEB.USERMANUALS.B300" />';
	function calcNewTag(refId){
		var model = new String(refId).replace('_SM_Manual','');
		return new String(b300TextTag).replace('B300', model);
	}
	
	jQuery(document).ready(function(){
		/* $('a[id^="aManual"]').each(function(index, elem){
			var model = new String(elem.id).replace('aManual','');
			$(this).text(new String($(this).text()).replace('B300', model));
		});
		*/
		querySMManualListBack = function(data){
			hideLoading();
			if (!data.result)
				return;
			var html="";
			var dataList = data.result;
			for(iPtr=0;iPtr<dataList.length;iPtr++) {
				var lineHtml="";
				var jsonObj = dataList[iPtr]["REFERENCE_ID"];
				if(null==jsonObj)
					jsonObj="";
				lineHtml += '<h3><a href="/MSS/downloadFileAction.do?REFERENCE_ID='+jsonObj+'">'+
					calcNewTag(jsonObj)+'</a></h3>';
				html +=lineHtml;					
			}
			$('#divManualList').html(html);
		}
		var param = {
			method : "getReportJson",
			funcId: "SM_MANUAL_LIST",
			reportId: 106
		};		
		
		showLoading();
		callJQueryAjax("/MSS/commonReportAction.do", param, querySMManualListBack, "Fail to query!",200000,hideLoading);		
		
	});
</script>

  
	<!-- Preloader -->
	<div class="preloader">
		<div class="cssload-speeding-wheel"></div>
	</div>
	<div id="wrapper">

		<%@ include file="/GUSAWeb/web/header/WebTop.jsp"%>
		<%@ include file="/GUSAWeb/web/header/WebLeftNav.jsp"%>
		<!-- page content -->
		<div id="page-wrapper">
			<div class="container-fluid">

				<div class="row rsrc-content">


					<article class="col-md-9 rsrc-main">


						<div class="rsrc-post-content post-188 page type-page status-publish hentry">
							<header>
								<h1 class="entry-title page-header"><!--Parts Replace Manuals  --><mtag:message key="WEB.USERMANUALS.PARTS" /></h1>
							</header>
							<div class="entry-content" id="divManualList">
								<!-- 
								<h3><a href="/MSS/downloadFileAction.do?REFERENCE_ID=A140_SM_Manual" id="aManualA140"><mtag:message key="WEB.USERMANUALS.B300" /></a></h3>
								<h3><a href="/MSS/downloadFileAction.do?REFERENCE_ID=B300_SM_Manual"><!-- B300 Self Maintain Manual -- ><mtag:message key="WEB.USERMANUALS.B300" /></a></h3>
								<h3><a href="/MSS/downloadFileAction.do?REFERENCE_ID=F110_SM_Manual"><!-- F110 Self Maintain Manual -- ><mtag:message key="WEB.USERMANUALS.F110" /></a></h3>
								<h3><a href="/MSS/downloadFileAction.do?REFERENCE_ID=MX50_SM_Manual" id="aManualMX50"><mtag:message key="WEB.USERMANUALS.B300" /></a></h3>
								<h3><a href="/MSS/downloadFileAction.do?REFERENCE_ID=RX10_SM_Manual"><!--RX10 Self Maintain Manual  -- ><mtag:message key="WEB.USERMANUALS.RX10" /></a></h3>
								<h3><a href="/MSS/downloadFileAction.do?REFERENCE_ID=S400_SM_Manual"><!-- S400 Self Maintain Manual -- ><mtag:message key="WEB.USERMANUALS.S400" /></a></h3>
								<h3><a href="/MSS/downloadFileAction.do?REFERENCE_ID=S410_SM_Manual"><!-- S410 Self Maintain Manual -- ><mtag:message key="WEB.USERMANUALS.S410" /></a></h3>
								<h3><a href="/MSS/downloadFileAction.do?REFERENCE_ID=T800_SM_Manual"><!-- T800 Self Maintain Manual -><mtag:message key="WEB.USERMANUALS.T800" /></a></h3>
								<h3><a href="/MSS/downloadFileAction.do?REFERENCE_ID=V110_SM_Manual"><!--  V110 Self Maintain Manual-- ><mtag:message key="WEB.USERMANUALS.V110" /></a></h3>
								<h3><a href="/MSS/downloadFileAction.do?REFERENCE_ID=X500_SM_Manual"><!-- X500 Self Maintain Manual -- ><mtag:message key="WEB.USERMANUALS.X500" /></a></h3>
								<h3><a href="/MSS/downloadFileAction.do?REFERENCE_ID=ZX70_SM_Manual" id="aManualZX70"><mtag:message key="WEB.USERMANUALS.B300" /></a></h3>
								 -->
							</div>

							<div class="clear"></div>
							<div class="rsrc-comments">
								<a name="comments"></a>
							</div>

						</div>


					</article>


				</div>
			</div>
		</div>
		<!-- /.container-fluid -->
		<footer class="footer text-center"> <!-- Copyright &copy; Getac Inc. All rights reserved. --><mtag:message key="WEB.CONTACT-APAC.COPRIGHT_RESERVED" /></footer>
	</div>


</body>

</html>
