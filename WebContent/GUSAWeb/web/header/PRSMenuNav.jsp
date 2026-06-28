<div class="wizard-steps">
	<ul>
	
	<li id="liMenu1" class="${activePSSMenu=='1'?'step_on':''}">
			<h2 class="${activePSSMenu=='1'?'white':''}"><mtag:message key="WEB.PRS.STEP" />  1.</h2>
			<p class="${activePSSMenu=='1'?'white':''}"><mtag:message key="WEB.PRS.FILL_CONTACT"/></p>
			<h3>
				<img src="${ctx}/images/prs/5step01_new_${activePSSMenu=='1'?'white':'black'}.png" width="61" height="61" data-pin-nopin="true">
			</h3>
	</li>
 

	<li id="liMenu2"  class="${activePSSMenu=='2'?'step_on':''}">
		<h2 class="${activePSSMenu=='2'?'white':''}"><mtag:message key="WEB.PRS.STEP" /> 2.</h2>
		<h3>
			<img src="${ctx}/images/prs/5step02_new_${activePSSMenu=='2'?'white':'black'}.png" width="61" height="61" data-pin-nopin="true">
		</h3>
		  <p class="${activePSSMenu=='2'?'white':''}"><mtag:message key="WEB.PRS.ONE_UNIT_INFO"/></p>
		  <p class="${activePSSMenu=='2'?'white':''}"><mtag:message key="WEB.PRS.MULTI_UNITS_INFO"/></p>
		<!--div class="wizard-buttons">
			<a href="/MSS/downloadFileAction.do?REFERENCE_ID=M3230_UPLOAD_SN_SAMPLE" class="wizard_btn_orange">Download an Excel</a>
		</div>
		<div class="wizard-buttons">
			<a href="#" class="wizard_btn_orange">Upload Excel</a>
		</div-->
	</li>


	<li id="liMenu3" class="${activePSSMenu=='3'?'step_on':''}">
		<h2 class="${activePSSMenu=='3'?'white':''}"> <mtag:message key="WEB.PRS.STEP" /> 3.</h2>
		<h3>
			<img src="${ctx}/images/prs/5step03_new_${activePSSMenu=='3'?'white':'black'}.png" width="61" height="61" data-pin-nopin="true">
		</h3>
		<p class="${activePSSMenu=='3'?'white':''}"><mtag:message key="WEB.PRS.CONFIRM_DATA_TAB"/></p>
	</li>
	</ul>
</div>
<c:if test="${activePSSMenu=='2'}">
<script type="text/javascript">
	var outHtml=$('#liMenu1')[0].outerHTML;
	$('#liMenu1')[0].outerHTML='<a href="#">'+outHtml+'</a>';
</script>	
</c:if>

<c:if test="${activePSSMenu=='3'}">
<script type="text/javascript">
	var outHtml=$('#liMenu1')[0].outerHTML;
	$('#liMenu1')[0].outerHTML='<a href="#">'+outHtml+'</a>';
	outHtml=$('#liMenu2')[0].outerHTML;;
	$('#liMenu2')[0].outerHTML='<a href="#">'+outHtml+'</a>';
</script>	
</c:if>