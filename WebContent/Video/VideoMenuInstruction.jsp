
<%@ include file="/Header/TagHeader.jsp"%>
<html>
<c:if test="${empty com_sys_id}">
<!--  not login yet or session is out -->
 	<c:redirect url="/Video"/>
</c:if>
<%@ include file="/Video/header/WebHead.jsp"%>


<body class="fix-sidebar">
	 
 
	<!-- Preloader -->
	<div class="preloader">
		<div class="cssload-speeding-wheel"></div>
	</div>
	<div id="wrapper">

		<%@ include file="/Video/header/WebTop.jsp"%>
		<%@ include file="/Video/header/WebLeftNav.jsp"%>
		<!-- Page Content -->
		<div id="page-wrapper">
			<div class="container-fluid">
				<br />
				<!-- .row -->
				<div class="row">
					<div class="col-lg-12">
						<div class="panel panel-default">
							<div class="panel-heading">Getac Service Center</div>
							<div class="panel-wrapper p-b-10 collapse in">
								<div id="owl-demo" class="owl-carousel owl-theme">
									<div class="item">
										<a href="#" target="_blank">
											<img src="${ctx}/images/video/Veretos_Mobile_Video_Solution.jpg" style="max-width: 100%;    max-height: 100%;"
											alt="Getac Video Solutions"></a>
									</div>
									 

								</div>
							</div>
						</div>
					</div>
				</div>
				<!-- /.row -->
				<!-- .row -->
				<!-- /.row -->
				<!-- .row -->
				<!-- /.container-fluid -->
				<footer class="footer text-center">Copyright &copy; Getac Inc. All rights reserved. </footer>


			</div>
		</div>

	</div>
	<script type="text/javascript">
		$('#liHome').addClass('active');
	</script>
</body>
</html>
