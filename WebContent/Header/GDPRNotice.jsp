
<style type="text/css">
p.MsoNormal {
	margin-bottom: .0001pt;
	font-size: 12.0pt;
	font-family: "Arial", "sans-serif";
	margin-left: 0in;
	margin-right: 0in;
	margin-top: 0in;
	text-align: left;
}

 p.MsoCenter {
	margin-bottom: .0001pt;
	font-size: 14.0pt;
	font-family: "Arial", "sans-serif";
	margin-left: 0in;
	margin-right: 0in;
	margin-top: 0in;
	text-align: center;
}
  

 
button.consent{
	font-size:12.0pt;
  line-height:100%;
  font-family:"Arial";
  color:white;
  padding:3px;
  border:0px;
  background: #00FE2A; 
  
}
button.decline{
font-size:12.0pt;
  line-height:100%;
  font-family:"Arial";
  color:white;
  background: #BFBFBF;
  padding:3px;
  border:0px; 
}
</style>

<script type="text/javascript">
function updatePrivacyPolicyLink(){
	//change wording for none english GDPR
	var lang = "${TAG_LANG}";
	if(lang!="" && lang!="en" && lang!="ru" && lang!="tw" && lang!="cn"){
		var html=$('#divGDPR').html();
		var toFind ="REFERENCE_ID=GETAC_SERVICE_PRIVACY_POLICY_EN";
		var replaceAs = "REFERENCE_ID=GETAC_SERVICE_PRIVACY_POLICY_"+lang.toUpperCase();
		html = html.replace(new RegExp(toFind, 'g'), replaceAs);
		$('#divGDPR').html(html);
	}
}
</script>		
<div id="divGDPR" style="display:none;">

<mtag:message key="WEB.GDPRNotice.1" />
<mtag:message key="WEB.GDPRNotice.2" />
<p>
</p>
<p class="MsoCenter">
<button type="button" class="consent" name="btnGDPRConsent"> &nbsp; <mtag:message key="WEB.GDPRNotice.Consent" /> &nbsp; </button> &nbsp; &nbsp;
<button type="button"  class="decline" name="btnGDPRDecline"  > &nbsp; <mtag:message key="WEB.GDPRNotice.NotConsent" /> &nbsp; </button>
</p>
</div>				