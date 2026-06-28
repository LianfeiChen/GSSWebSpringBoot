<link rel="stylesheet" href="${ctx}/scripts/jQueryValidator/validationEngine.jquery.css" type="text/css"/>
<script type="text/javascript">
if("undefined"==typeof(jQuery))
	document.write('<script src="${ctx}/scripts/jquery.js"><\/script><script src="${ctx}/scripts/jquery-migrate.js"><\/script>');
</script>

<script type='text/javascript' src='${ctx}/scripts/jQueryValidator/languages/jquery.validationEngine-${TAG_LANG}.js?ver=1.3'></script>
<script type="text/javascript">
if("undefined"==typeof($.fn.validationEngineLanguage))
	document.write('<script type="text/javascript" src="${ctx}/scripts/jQueryValidator/languages/jquery.validationEngine-en.js?ver=1.2"><\/script>');
</script>
<script type='text/javascript' src='${ctx}/scripts/jQueryValidator/jquery.validationEngine.js?ver=1.1'></script>