	<div class="popup_shadow" id="shade" style="display: none;"></div>

	<div class="popup" id="howtopopup" style="display: none;">
		<a href="javascript:void(0)" onclick="javascript:$('#howtopopup, #shade').fadeOut('fast');" class="btn_close">x</a>
		<h2 class="big_title"><mtag:message key="WEB.DIVFINDSN.WHERE_NUMBER" /><!-- Where to Find your Serial Numbe -->r.</h2>

		<div class="where_serial_block">
			<p>
				<b><mtag:message key="WEB.DIVFINDSN.1_ON_BOX" /><!-- 1. On your Original Getac Box --> </b>
			</p>
			<div class="img_block">
				<img src="${ctx}/GUSAWeb/plugins/images/original_box.png" width="225" height="130" alt="Original Box">
			</div>
			<p><mtag:message key="WEB.DIVFINDSN.THE_LOCATED_BOX" /><!-- The serial number is located on the side of your original Getac product box -->.</p>
		</div>

		<div class="where_serial_block">
			<p>
				<b><mtag:message key="WEB.DIVFINDSN.2_ON_PRODUCT" /><!-- 2. On your Getac Product --> </b>
			</p>
			<div class="img_block">
				<img src="${ctx}/GUSAWeb/plugins/images/original_product.png" width="225" height="130" alt="Original Product">
			</div>
			<p><mtag:message key="WEB.DIVFINDSN.THE_USUALLT_TABLES" /><!-- The serial number is usually located on the bottom or back of Getac notebook and tablets -->.</p>
		</div>

		<div class="clearfix"></div>

		<div class="note">
			<b><mtag:message key="WEB.DIVFINDSN.NOTE_OWNERS" /><!-- Note for handheld owners -->:</b> 
			<br><mtag:message key="WEB.DIVFINDSN.THE_SERIAL_COMPARTMENT" /><!-- The serial number for handheld computers is usually located in the battery compartment -->.
		</div>
	</div>