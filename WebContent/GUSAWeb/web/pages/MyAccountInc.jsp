<!-- VW Menu -->
<c:if test="${not empty isVWLogin}">
	<ul class="nav nav-tabs tabs customtab">
		<li id="liProfileTab" ><a href="${ctx}/M1190Action.do?sub=layoutGUSAUserProfile"> <span class="visible-xs"><i class="fa fa-home"></i></span> <span
				class="hidden-xs"><!-- My Profile --><mtag:message key="WEB.MYACCOUNTINC.MY_PROFILE" />
				</span>
		</a></li>
        <c:if test="${org_type!='GRO' and org_type!='TPM'}">
		<li id="liAddressTab" ><a href="${ctx}/M1190Action.do?sub=layoutGUSAUserAddress"> <span class="visible-xs"><i class="fa fa-user"></i></span> <span
				class="hidden-xs"><!--Billing/ Shipping Information  --><mtag:message key="WEB.MYACCOUNTINC.BILLING/SHIPPINGINFORMATION" /></span>
		</a></li>
        </c:if>
		<li  id="liMyRMAsTab"><a href="${ctx}/m8138MyRMAsAction.do?method=init"> <span class="visible-xs"><i
					class="fa fa-envelope-o"></i></span> <span class="hidden-xs"> <mtag:message key="WEB.M8138MYRMAS.MY_RMA" /><!-- My RMAs --></span>
		</a></li>
	</ul>			
			
</c:if>


<!--  other menus -->
<c:if test="${empty isVWLogin}">
		<ul class="nav nav-tabs tabs customtab">
			<li id="liProfileTab" ><a href="${ctx}/M1190Action.do?sub=layoutGUSAUserProfile"> <span class="visible-xs"><i class="fa fa-home"></i></span> <span
					class="hidden-xs"><!-- My Profile --><mtag:message key="WEB.MYACCOUNTINC.MY_PROFILE" />
					</span>
			</a></li>
            <c:if test="${org_type!='GRO' and org_type!='TPM'}">
			<li id="liAddressTab" ><a href="${ctx}/M1190Action.do?sub=layoutGUSAUserAddress"> <span class="visible-xs"><i class="fa fa-user"></i></span> <span
					class="hidden-xs"><!--Billing/ Shipping Information  --><mtag:message key="WEB.MYACCOUNTINC.BILLING/SHIPPINGINFORMATION" /></span>
			</a></li>
            </c:if>
			<c:if test="${is_KA!='Y' and isVideo!='true'}">
				<c:if test="${org_type=='ENTERPRISE'}">
					<li  id="liBranchesTab" ><a href="${ctx}/M1110action.do?method=listBranch"><!-- Branches --><mtag:message key="WEB.MYACCOUNTINC.BRANCHES" /></a></li>
				</c:if>
	
				<c:if test="${isAdminUser=='1'}">
					<li id="liUsersTab" ><a href="${ctx}/M1110action.do?method=listUser"> <mtag:message key="WEB.M1190GUSAUSERPROFILE.USER_NAME" /><!-- Users --> </a></li>
				</c:if>
			</c:if>
			<li  id="liMyRMAsTab"><a href="${ctx}/m8138MyRMAsAction.do?method=init"> <span class="visible-xs"><i
						class="fa fa-envelope-o"></i></span> <span class="hidden-xs"> <mtag:message key="WEB.M8138MYRMAS.MY_RMA" /><!-- My RMAs --></span>
			</a></li>
			<c:if test="${is_KA!='Y' and isVideo!='true'}">
			<li  id="liMyQuotesTab"><a href="${ctx}/m6755MyQuotesAction.do?method=init"> <span class="visible-xs"><i
						class="fa fa-envelope-o"></i></span> <span class="hidden-xs"><!--  My Quotes--><mtag:message key="WEB.MYACCOUNTINC.MY_QUOTES" /></span>
			</a></li>
		
			<!--li  id="liMyCurrentStockTab" ><a href="my-current-stock.html"> <span class="visible-xs"><i class="fa fa-cog"></i></span> <span
					class="hidden-xs">My Current Stock</span>
			</a></li-->
		
			<li id="liUploadSNTab" ><a href="${ctx}/m3230RegisterProductAction.do?method=init"> <span class="visible-xs"><i class="fa fa-cog"></i></span> <span
					class="hidden-xs"><!-- Product Registration --><mtag:message key="WEB.WEBLEFTNAV.PRODUCT_REGISTRATION" /></span>
			</a></li>
			<li  id="liDownloadTab"><a href="${ctx}/biosDriverAction.do?method=init"><!-- Download --><mtag:message key="WEB.M3230REGISTERPRODUCT.DOWNLOAD" /></a></li>
			<c:if test="${not empty ka_customer_name}">
				<li id="liDashboard"><a href="${ctx}/kaDashboardAction.do?method=initOverview&module=dashboard"><!-- Dashboard --><mtag:message key="WEB.MYACCOUNTINC.DASHBOARD" /></a></li>
			</c:if>
			</c:if>
		
		</ul>
</c:if>		