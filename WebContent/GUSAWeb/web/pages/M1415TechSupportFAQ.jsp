
<%@ include file="/Header/TagHeader.jsp"%>
<html>

<%@ include file="/GUSAWeb/web/header/WebHead.jsp"%>

<body class="fix-sidebar">
	<script type='text/javascript'>
		function checkSearch() {
			var sn = $.trim($('#sn').val());
			if (!sn) {
				alert("Please input System SN");
				return false;
			}
			disableAllButtons();
			return true;
		}
	</script>
	<!-- Preloader -->
	<div class="preloader">
		<div class="cssload-speeding-wheel"></div>
	</div>
	<div id="wrapper">

		<%@ include file="/GUSAWeb/web/header/WebTop.jsp"%>
		<%@ include file="/GUSAWeb/web/header/WebLeftNav.jsp"%>
		<link rel="stylesheet" href="${ctx}/GUSAWeb/web/css/main.css" type="text/css">
		<script type="text/javascript" src="${ctx}/GUSAWeb/web/js/faq.js"></script>
		<!-- page content -->
		<div id="page-wrapper">

			<div class="container-fluid faq">

				<div class="rsrc-post-content post-188 page type-page status-publish hentry">
					<header>
						<h1 class="entry-title page-header">Tech Support FAQ</h1>
						<time class="posted-on published" datetime="2016-11-16"></time>
					</header>


					<form:form action="${ctx}/m1415TechSupportFAQAction">
						<div class="faq-search-box-container">
							<input type="submit" value="Find" class="faq-serial-search-button"></input>
							<div class="faq-search-container">
								<input type="text" name="sn" value="${m1415TechSupportFAQForm.sn}" class="faq-serial-box" placeholder="Search by Serial Number" style="width: 100%;" />
							</div>
						</div>
						<input type="hidden" name="method" id="method" value="searchSN" />
					</form:form>

					<br/>
					<div class="faq-search-box-container faq-search-container">
						${m1415TechSupportFAQForm.message}
					</div>


					<c:if test="${not empty  m1415TechSupportFAQForm.faqItems}">
						<div class="faq-search-box-container faq-search-container">
							<input type="text" placeholder="Search FAQ" id="searchBox" class="faq-search-box" type="text" />
						</div>
						<c:set var="oldFAQGroupName" value="" />
						<c:forEach items="${m1415TechSupportFAQForm.faqItems}" var="item">
							<c:if test="${item.FAQ_GROUP_NAME!=oldFAQGroupName}">
								<h3 class="faq-term-title faq-term-handheld">${item.FAQ_GROUP_NAME}</h3>
								<c:set var="oldFAQGroupName" value="${item.FAQ_GROUP_NAME}" />
							</c:if>

							<div class="faq-wrap">
								<div class="faq-title faq-closed">${item.FAQ_QUESTION}</div>
								<div class="faq-content faq-closed" style="display: none;">${item.FAQ_ANSWER}</div>
							</div>
						</c:forEach>
					</c:if>
				</div>

			</div>
		</div>

	</div>
	<script type="text/javascript">
		//$('#liFAQ').addClass('active');
	</script>
</body>
</html>
