
<%@ include file="/Header/TagHeader.jsp"%>
<html>
<%@ include file="/GUSAWeb/web/header/PRSWebHead.jsp"%>


<body class="fix-sidebar">
	<%@ include file="/Header/JQueryValidationHeader.jsp"%>
	<script  type="text/javascript" src="${ctx}/scripts/utils.js?ver=1.3"></script>
	
	<script type="text/javascript">
	function 	goBack(){
		//history.back();
		location.href="${ctx}/m3240PRSRegisterProductAction.do?method=initRegisterSNStep";
	}
	function showMoreItems(){
		$('div.invisibleDiv').show();
		$('#divMore').hide();
	}
	</script>
	<style>
	.invisibleDiv{
		display:none;
	}
	</style>
	<!--popup of find sn-->
	<%@ include file="/GUSAWeb/web/header/PRSDivFindSN.jsp"%>

	<!--Middle Container-->
	<div class="content_group">
		<div class="content_center">

			<div class="middle_container">
				<div class="main" style="min-height: 646px;">

					<div class="fullsize_part">
						<h3 class="big_title">
							<mtag:message key="WEB.PRS.PRODUCT_REGISTRATION" />
						</h3>

					</div>
					<!-- menu nav-->
					<c:set var="activePSSMenu" value="3" />
					<%@ include file="/GUSAWeb/web/header/PRSMenuNav.jsp"%>

					<html:form action="/m3240PRSRegisterProductAction.do" styleId="m3240PRSRegisterProductForm"
						styleClass="form-horizontal form-inline" method="post" onsubmit="disableAllButtons();return true;">

						<div class="block_with_border">
							${m3240PRSRegisterProductForm.message}
							<h2 id="step3" class="orange">  <mtag:message key="WEB.PRS.STEP" />  3.</h2>
						<c:if test="${empty m3240PRSRegisterProductForm.errorSNList}">
							<h2 class="big_title"> <mtag:message key="WEB.PRS.CONFIRM_SN" /></h2>
							<c:forEach items="${m3240PRSRegisterProductForm.snList}" var="item" varStatus="itemIndex"  >
								<div class="row ${itemIndex.count>10?'invisibleDiv':''}">
									<h2>${itemIndex.count}. ${item}</h2>
								</div>
								<c:if test="${itemIndex.count==10 and fn:length(m3240PRSRegisterProductForm.snList)>10}">
									<div class="row" id="divMore">
										<h2><button  class="btn orange mt20" type="button" onclick="showMoreItems();"><mtag:message key="WEB.MORE" />...</button></h2>
									</div>
								</c:if>
							</c:forEach>
							<c:forEach items="${m3240PRSRegisterProductForm.snList}" var="item" varStatus="itemIndex"><input type="hidden" name="snList" value="${item}"/></c:forEach>
							<button class="btn orange mt20"><mtag:message key="WEB.PRS.CONFIRM_SUBMIT" /> </button>
						</c:if>	

						<c:if test="${not empty m3240PRSRegisterProductForm.errorSNList}">
							<h2 class="big_title"> <mtag:message key="WEB.PRS.INVALID_SN_ALERT" /> </h2>
							<!--p> <a href="${ctx}/m3240PRSRegisterProductAction.do?method=initRegisterSNStep"> <mtag:message key="WEB.M3343RMASubmit.4" /></a>
								
							</p-->
							<c:forEach items="${m3240PRSRegisterProductForm.errorSNList}" var="item" varStatus="itemIndex">
								<div class="row ${itemIndex.count>10?'invisibleDiv':''}">
									<h2>${itemIndex.count}. ${item}</h2>
								</div>
								<c:if test="${itemIndex.count==10 and fn:length(m3240PRSRegisterProductForm.errorSNList)>10}">
									<div class="row" id="divMore">
										<h2><button  class="btn orange mt20" type="button" onclick="showMoreItems();"><mtag:message key="WEB.MORE" />...</button></h2>
									</div>
								</c:if>
							</c:forEach>
							
							<button type="button" onclick="goBack()" class="btn orange mt20"> <mtag:message key="WEB.Back" />  </button>
						</c:if>
						

						</div>
						<html:hidden property="method" styleId="method" value="finishRegistration" />
						
					</html:form>




				</div>
			</div>
		</div>
	</div>
</body>
</html>