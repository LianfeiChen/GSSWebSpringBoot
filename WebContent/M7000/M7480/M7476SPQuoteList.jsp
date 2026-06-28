<%@ include file="/Header/TagHeader.jsp"%>
<html>
<head>
<title>M7476 SP Sale Quote</title>
<%@ include file="/Header/StyleJSHeader.jsp"%>
<%@ include file="/Header/CalendarHeader.jsp"%>
<%@ include file="/Header/JQueryValidationHeader.jsp"%>


<script type="text/javascript">
	function on_load() {
		refreshCompleteQuoteButtonStatus();
		window.parent.qtyFrame.location.reload();
	}
	jQuery(document).ready(
			function() {
				// binds form submission and fields to the validation engine
				jQuery("#m7476ActionForm").validationEngine();
				//add trigger when validation succeed: disable all buttons
				$("#m7476ActionForm").bind("jqv.form.result",
						function(event, errorFound) {
							if (!errorFound) {
								disableAllButtons();
							}
							;
						});
			});

	//when confirm button is clicked
	function doConfirm() {
		if(!jQuery('#m7476ActionForm').validationEngine('validate'))
			return;
		var deliFee = $('input[name="radDeliveryOption"]:checked').data('price');		
		deliFee = new Number(deliFee).toFixed(2);
		$('#deliveryFee').val(deliFee);
		document.all.po_number.value = document.all.po_number_t.value;
		document.all.poDate.value = document.all.poDate_t.value;

		document.all.strRemark.value = document.all.strRemark_t.value;
		document.all.shipCompany.value = document.all.shipCompany_t.value;
		document.all.shipContactName.value = document.all.shipContactName_t.value;
		document.all.shipContactTel.value = document.all.shipContactTel_t.value;
		document.all.shipEmail.value = document.all.shipEmail_t.value;
		document.all.shipAddress1.value = document.all.shipAddress1_t.value;
		document.all.shipAddress2.value = document.all.shipAddress2_t.value;
		document.all.shipTown.value = document.all.shipTown_t.value;
		document.all.shipPostcode.value = document.all.shipPostcode_t.value;

		document.all.confirm.disabled = true;
		document.all.sub.value = "doConfirm";
		document.forms[0].target = "_self";
		document.forms[0].submit();

	}
	function changeAddr() {
		document.all.shipAddrId.value = "";
	}
</script>




<script type="text/javascript">
	var divLoaderId;
	function addSpPart(com_part_sys_id, partNumber, part_price, item) {

		//validate qty
		var sQty = $('#ordered_qty_pn'+item).val();
		if (!inputInt("Order Qty", sQty))
			return false;
		nQty = new Number(sQty);
		if (nQty <= 0) {
			alert("Order Qty should be >=1!");
			return false;
		}

		//init loader div
		$('#load').show();
		divLoaderId = setInterval(setDivLoadingOff, 1000);
		
		//init date for validate and insert sp order detail
		var customer_id = document.all.customer_id.value;
		var spOrderID = document.all.sp_sale_order_id.value;
		var pn = partNumber;
		var comPartSysId = com_part_sys_id;

		var partPrice = part_price;
		

		var param = {
				sub : "addSpPn",
				sp_sale_order_id: spOrderID,
				sp_pn: pn,
				customer_id: customer_id,
				com_part_sys_id: comPartSysId,
				order_qty: nQty,
				partPrice: partPrice 
			};		
		callJQueryAjax("m7476Action.do", param,
				updateSpOrderDetailCallBack, "Fail to Add Part!" );
	}
	 
	//refresh list of SP Order Parts List
	function setOrderedList(vResult) {
		$('#tbItemList').html('');
		if ( vResult) {
			//delSpOrderTableRow();//remove table rows.

			var totalPrice = 0.00;
			var currency = "";
			var tbodyHtml = "";
			var rowHtml;
			
			for (var i = 0; i < vResult.length; i++) {
				totalPrice += parseFloat(vResult[i].UNIT_PRICE) * parseFloat(vResult[i].ORDER_QTY);
				currency = vResult[i].CURRENCY;
				//init tr.
				rowHtml='<tr class="label2">  '
					+ '     <td nowrap="">   '
					+ '    <a href="#" title="Show Picture" onclick="showPic(\''+vResult[i].PN+'\')"> '+vResult[i].PN+' </a>  '
					+ '   </td>  '
					+ '  <td >'+vResult[i].PN_DESC+'</td>  '
					+ '  <td nowrap="">'+vResult[i].MODEL_NAME+'  '
					+ '  </td><td nowrap="nowrap">'+vResult[i].CURRENCY+'&nbsp;&nbsp;&nbsp;'+vResult[i].UNIT_PRICE+'</td>  '
					+ '  <td align="left" nowrap=""><input type="text" name="ordered_qty" id="ordered_qty'+ vResult[i].SP_SALE_ORDER_LINE_ID+'" size="3" value="'+vResult[i].ORDER_QTY+'"> ' 
					+ '	<input type="button" name="modify" class="minibuttonleg" value="&nbsp;Update&nbsp;" onclick="updateSPOrderdetail(\''+ vResult[i].SP_SALE_ORDER_LINE_ID+'\')"></td>  '
					+ '  <td align="left" nowrap="nowrap"> '+vResult[i].SUBTOTAL+'</td>  '
					+ '  <td  nowrap=""><input type="button" name="remove" class="minibuttonleg" value="Remove" onclick="removeSpOrderDetail(\''+ vResult[i].SP_SALE_ORDER_LINE_ID+'\')"></td>  '
					+ ' </tr> ';

				// append row to table
				tbodyHtml += rowHtml;
			}
			//add subtotal
			totalPrice = Math.round(totalPrice * 100) / 100;
			rowHtml = "<tr>  "
				+ "     <td colspan=\"5\"></td>  "
				+ "     <td><b>Total Price</b></td>  "
				+ "     <td id=\"tdTotalPrice\" nowrap=\"\"><b>"+currency + totalPrice +"</b></td>  "
				+ "    </tr> ";
			tbodyHtml +=rowHtml;	
			$('#tbItemList').html(tbodyHtml);
		}

		refreshCompleteQuoteButtonStatus();
	}
	//refresh complete quote button status
	function refreshCompleteQuoteButtonStatus() {
		
		var iRowCount = $('#tbItemList tr').length;
		var checkOutDisabled = iRowCount<2;
		$('#checkout').prop('disabled',checkOutDisabled);
	}
	var partsTotalPrice=${m7476ActionForm.totalPrice};
	//update item and qty and subtotal
	function setItemAndQtyDisplay(vResult) {
		var item = 0;
		var qty = new Number(0);
		partsTotalPrice = 0.0;
		var currency = "";
		if (vResult) {
			item = vResult.length;
			currency = vResult[0].CURRENCY;
			for (var i = 0; i < vResult.length; i++) {
				qty += new Number(vResult[i].ORDER_QTY);
				partsTotalPrice += parseFloat(vResult[i].UNIT_PRICE)
						* parseFloat(vResult[i].ORDER_QTY);
			}
			partsTotalPrice = Math.round(partsTotalPrice * 100) / 100;
		}

		parent.frames["qtyFrame"].document.getElementById("testDiv").innerHTML = 
			" <table align='right'  border='0' cellpadding='2'><tr><td><font size='+0.5'><b> Total Item:"
				+ item
				+ ", Total Qty: "
				+ qty
				+ " </b></font></td><tr><td><font size='+0.5'><b> Total Price: "
				+ currency + " " + partsTotalPrice + "</b></font></td></tr></table>";
		window.document.getElementById("tdTotalPrice").innerHTML = "<b>"
				+ currency + " " + partsTotalPrice + "</b>";
		//update parts subtotal in confirm page		
		$('#tdSubTotalPrice').text(currency + " " + partsTotalPrice);
		//and update total if delivery fee is checked
		updateTotalPrice(); 
	}
	
	function updateTotalPrice(){
		//and update total if delivery fee is checked
		var deliveryFee = $('input[name="radDeliveryOption"]:checked').data('price');
		if(deliveryFee){
			var sum = new Number(deliveryFee) + new Number(partsTotalPrice);
			sum = sum.toFixed(2);
			$('#tdNetTotalPrice').text("${m7476ActionForm.currencyName} " + sum);
		}
	}
	
	//update price and qty if qty of a line is updated
	function updateSPOrderdetail(order_line_id) {
		$('#load').show();
		divLoaderId = setInterval(setDivLoadingOff, 1000);

		//validate qty
		document.all.sp_sale_order_line_id.value = order_line_id;
		var sQty = $('#ordered_qty'+order_line_id).val();
		if (!inputInt("Order Qty", sQty))
			return false;
		nQty = new Number(sQty);
		if (nQty <= 0) {
			alert("Quantity is 0, Please use Remove Button");
			return false;
		}
		
		var param ={
				sub : "updateSpQty",
				sp_sale_order_line_id: order_line_id,
				order_qty: nQty
			};		
		callJQueryAjax("m7476Action.do", param,
				updateSpOrderDetailCallBack, "Fail to Update Qty" );
	}
	 
	function removeSpOrderDetail(spOrderLineId) {
		$('#load').show();
		divLoaderId = setInterval(setDivLoadingOff, 1000);
		
		var param = {
				sp_sale_order_line_id : spOrderLineId,
				sub : 'deleteSPorderLine'
			};
		callJQueryAjax("m7476Action.do", param,
				updateSpOrderDetailCallBack, "Unable to find line:" + spOrderLineId);

		 

	}
	function updateSpOrderDetailCallBack(data) {
		if (data.success) {

			setOrderedList(data.orderLineList);
			setItemAndQtyDisplay(data.orderLineList);

		} else {
			alert(data.message);
		}

	}

	function setDivLoadingOff() {
		clearInterval(divLoaderId);
		$('#load').hide();
	}
	function showPic(comPartId) {
		window.open("${ctx}/showPNPictureAction.do?pn=" + comPartId);
	}
	
	function checkDeliveryFee(){
		if( $('input[name="radDeliveryOption"]:checked').length<=0){
			alert("Please select a delivery type!");
			return;
		}
		$('#feePopup, #shade').fadeOut('fast');
		$(document).find('#howtopopup, #shade').fadeIn('slow');
	}
</script>
</head>

<body onload="on_load()">

	<html:form target="quoteFrame" styleId="m7476ActionForm" action="/m7476Action" method="post">

		<center>
			<table style="border-spacing: 0px; width: 90%; margin-right: auto; margin-left: auto;" border="1" class="normal">
				<caption class='subheading'>SP PN List:</caption>
				<tr class="label2">
					<td align="center" width="15%">Part Number</td>
					<td align="center" width="20%">Category</td>
					<td align="center" width="25%">Description</td>
					<td align="center">Price</td>
					<td align="center" width="10%">Qty</td>
					<td align="center" width="15%">&nbsp;</td>
				</tr>
				<c:if test="${not empty m7476ActionForm.spPartList}">
					<c:forEach items="${m7476ActionForm.spPartList}" var="item" varStatus="itemIndex">
						<tr class="label2">
							<td align="center">
							<c:if test="${item.PICTURE_CHOOSE=='N'}">
				         		${item.COM_PART_ID}
				        	</c:if> 
        					<c:if test="${item.PICTURE_CHOOSE=='Y'}">
									<a href="#" title="Show Picture" onclick="showPic('${item.COM_PART_ID}')">${item.COM_PART_ID}</a>
							</c:if>
							</td>
							<td align="center">${item.CATEGORY_NAME}</td>
							<td align="center">${item.COM_PART_DESC}</td>
							<td align="center" nowrap="nowrap">${item.CURRENCY}&nbsp;&nbsp;${item.STR_PRICE}</td>
							<td align="center"><input type=text id="ordered_qty_pn${itemIndex.index}" name="ordered_qty_pn" size="1" value="" /></td>
							<td align="left"><input type="button" name="add" class="minibuttonleg" value="&nbsp;Add to Cart&nbsp;"
								onclick="addSpPart('${item.COM_PART_SYS_ID}','${item.COM_PART_ID}','${item.PRICE}','${item.ITEM}')"></td>
						</tr>
					</c:forEach>
				</c:if>
				<c:if test="${empty m7476ActionForm.spPartList}">
					<tr>
						<td align="center" width="100%" colspan="6"><font color=red>No Result!</font></td>
					</tr>
				</c:if>
			</table>
			<br /> <br> <br>
			<hr />
			<br>
			<table style="border-spacing: 0px; width: 90%; margin-right: auto; margin-left: auto;" border="1" class="normal" id="spOrderedTable">
				<caption class="subheading">
					<font size="+1">SP Order Parts List </font>
				</caption>
				<tr class="label2">
					<td align="center" width="12%">Part Number</td>
					<td align="center" width="25%">Description</td>
					<td align="center" width="12%">Model</td>
					<td align="center">Price</td>
					<td align="center" width="13%">Quantity</td>
					<td align="center">Subtotal</td>
					<td align="center" width="8%">&nbsp;</td>
				</tr>
				<tbody id="tbItemList">
				<c:if test="${not empty m7476ActionForm.spOrderList}">
					<c:forEach items="${m7476ActionForm.spOrderList}" var="item" varStatus="itemIndex">
						<tr class="label2">
							<td align="center" nowrap><c:if test="${item.PICTURE_CHOOSE=='N'}">  ${item.PN} </c:if> 
								<c:if test="${item.PICTURE_CHOOSE=='Y'}">
									<a href="#" title="Show Picture" onclick="showPic('${item.PN}')"> ${item.PN} </a>
								</c:if></td>
							<td align="center">${item.PN_DESC}</td>
							<td align="center" nowrap>${item.MODEL_NAME}
							<td align="center" nowrap="nowrap">${item.CURRENCY}&nbsp;&nbsp;&nbsp;${item.UNIT_PRICE}</td>
							<td align="left" nowrap><input type=text name="ordered_qty"  id="ordered_qty${item.SP_SALE_ORDER_LINE_ID}" size="1" value="${item.ORDER_QTY}" /> 
								<input type="button" name="modify" class="minibuttonleg" value="&nbsp;Update&nbsp;"
								onclick="updateSPOrderdetail('${item.SP_SALE_ORDER_LINE_ID}')"></td>
							<td align="left" nowrap="nowrap">${item.SUBTOTAL}</td>
							<td align="center" nowrap><input type="button" name="remove" class="minibuttonleg" value="Remove" onclick="removeSpOrderDetail('${item.SP_SALE_ORDER_LINE_ID}')"></td>
						</tr>
					</c:forEach>
				</c:if>
				<tr>
					<td colspan="5"></td>
					<td><b>Total Price</b></td>
					<td id="tdTotalPrice" nowrap><b> ${m7476ActionForm.totalPrice}</b></td>
				</tr>
				</tbody>
			</table>
			<br />
			<div align="center">
				<input type="button" name="checkout" id="checkout" class="buttonleg" value="&nbsp;&nbsp;&nbsp;Complete Quote&nbsp;&nbsp;&nbsp;"
					onclick="jQuery(document).find('#feePopup, #shade').fadeIn('slow');">
			</div>
			<br>

			<div class="popup_shadow" id="shade" style="display: none;"></div>
			<div class="popup" id="feePopup" style="display: none; top: 50px; width: 700px; margin-left: -400px; padding: 20px 20px;">
				<a href="javascript:void(0)" onclick="javascript:$('#feePopup, #shade').fadeOut('fast');" class="btn_close">x</a> <br>
				<table style="border-spacing: 0px; width: 700px; margin-right: auto; margin-left: auto;" class="normal">
					<tr>
						<td>Parts Sub Total (Ex VAT):</td>
						<td id="tdSubTotalPrice">${m7476ActionForm.totalPrice}</td>
					</tr>
					<tr>
						<td>Delivery Fee (Ex VAT)</td>
						<td>
							<c:if test="${not empty  m7476ActionForm.deliveryOptionList}">
							<c:forEach items="${m7476ActionForm.deliveryOptionList}" var="item">
							<input name="radDeliveryOption" data-price="${item.CHARGE_PRICE}" onclick="updateTotalPrice()" type="radio" value="${item.DELIVERY_TYPE_ID}"/>${item.DELIVERY_TYPE_NAME} : <fmt:formatNumber type="number"  maxFractionDigits="2" value="${item.CHARGE_PRICE}" /><br />
							</c:forEach> 
							</c:if>
					</tr>
					<tr>
						<td>Total (Ex VAT):</td>
						<td id="tdNetTotalPrice">&nbsp;</td>
					</tr>
					<tr>
						<td colspan="2" ><div style="text-align:center"><input type="button" name="btnNext" id="checkout0" class="buttonleg" value="  Next " 
						onclick="checkDeliveryFee();"/></div></td>
					</tr>
				</table>
			</div>

			<div class="popup" id="howtopopup" style="display: none; top: 50px; width: 700px; margin-left: -400px; padding: 20px 20px;">
				<a href="javascript:void(0)" onclick="javascript:$('#howtopopup, #shade').fadeOut('fast');" class="btn_close">x</a> <br>
				<table style="border-spacing: 0px; width: 700px; margin-right: auto; margin-left: auto;" class="normal">
					<tr>
						<td class="label2" width="50%" colspan="2"><font size="+2"><b>Shipping Address</b></font></td>
						<td class="label2" width="50%" colspan="2"><font size="+2"><b>Billing Address </b></font></td>
					<tr />
					<tr>
						<td class="label2" width="20%">Company:</td>
						<td class="label2" width="30%"><input type="text" name="shipCompany_t" value="${m7476ActionForm.shipCompany}" onchange="changeAddr()" /></td>
						<td class="label2" width="50%" colspan="2">${m7476ActionForm.billCompany}</td>
					<tr />
					<tr>
						<td class="label2">Contact Name:</td>
						<td class="label2"><input type="text" name="shipContactName_t" value="${m7476ActionForm.shipContactName}" onchange="changeAddr()" /></td>
						<td class="label2" colspan="2">${m7476ActionForm.billContactName}</td>
					<tr />
					<tr>
						<td class="label2">Contact Tel:<font class="warning">*</font></td>
						<td class="label2"><input type="text" name="shipContactTel_t" value="${m7476ActionForm.shipContactTel}" class="validate[required]" onchange="changeAddr()" /></td>
						<td class="label2" colspan="2">${m7476ActionForm.billContactTel}</td>
					<tr />
					<tr>
						<td class="label2">Contact Email:</td>
						<td class="label2"><input type="text" name="shipEmail_t" value="${m7476ActionForm.shipEmail}" onchange="changeAddr()" /></td>
						<td class="label2" colspan="2">${m7476ActionForm.billEmail}</td>
					<tr />
					<tr>
						<td class="label2">Address Line 1:<font class="warning">*</font></td>
						<td class="label2"><input type="text" name="shipAddress1_t" value="${m7476ActionForm.shipAddress1}" class="validate[required]" onchange="changeAddr()" /></td>
						<td class="label2" colspan="2">${m7476ActionForm.billAddress1}</td>
					<tr />
					<tr>
						<td class="label2">Address Line 2:</td>
						<td class="label2"><input type="text" name="shipAddress2_t" value="${m7476ActionForm.shipAddress2}" onchange="changeAddr()" /></td>
						<td class="label2" colspan="2">${m7476ActionForm.billAddress2}</td>
					<tr />
					<tr>
						<td class="label2">City:<font class="warning">*</font></td>
						<td class="label2"><input type="text" name="shipTown_t" value="${m7476ActionForm.shipTown}" class="validate[required]" onchange="changeAddr()" /></td>
						<td class="label2" colspan="2">${m7476ActionForm.billTown}</td>
					<tr />
					<tr>
						<td class="label2">Postcode:<font class="warning">*</font></td>
						<td class="label2"><input type="text" name="shipPostcode_t" value="${m7476ActionForm.shipPostcode}" class="validate[required]"  onchange="changeAddr()" /></td>
						<td class="label2" colspan="2">${m7476ActionForm.billPostcode}</td>
					<tr />
					<tr>
						<td class="label2">Country:</td>
						<td class="label2">${m7476ActionForm.shipCountry}</td>
						<td class="label2" colspan="2">${m7476ActionForm.billCountry}</td>
					<tr />
					<tr>
						<td colspan="2" valign="top" align="left">
							<table style="border-spacing: 0px; width: 100%; margin-right: auto; margin-left: auto;">
								<tr>
									<td class="label2" width="40%" nowrap align="left">Remark:</td>
									<td><textarea name="strRemark_t" id="strRemark_t" rows="4" cols="30"></textarea></td>
								</tr>
							</table>
						</td>
						<td colspan="2">
							<table style="border-spacing: 0px; width: 100%; margin-right: auto; margin-left: auto;">
								<tr>
									<td class="label2" align="left">Delivery Depot:</td>
									<td>${m7476ActionForm.depotName}</td>
								<tr />
								<tr id="trPoNumber">
									<td class="label2" nowrap="nowrap" align="left">PO/Ref Number<font class="warning">*</font>:
									</td>
									<td class="label2"><input type="text" name="po_number_t"  class="validate[required]" /></td>
								<tr />
								<tr id="trPoDate">
									<td class="label2" align="left">PO/Ref Date<font class="warning">*</font>:
									</td>
									<td class="label2" nowrap="nowrap"><input type="text" name="poDate_t" class="validate[required]"  id="poDate_t" readonly="readonly" /> <a href="#" onClick="showCalendar('poDate_t', '%d-%m-%Y', null, true);"> <img
											src="${ctx}/images/date.gif" width="19" height="19" border="0">
									</a></td>
								<tr />
								<tr>
									<td></td>
									<td align="right"><input type="button" name="confirm" class="buttonleg" value="Confirm Quotation" onclick="doConfirm();"></td>
								<tr />
							</table>
						</td>
					<tr />

				</table>
			</div>
			<html:hidden property="sub" value="" />
			<html:hidden property="customer_id" />
			<html:hidden property="depot_id" />
			<html:hidden property="depotName" />
			<html:hidden property="sp_sale_order_id" />
			<html:hidden property="sp_sale_order_line_id" />
			<html:hidden property="com_part_sys_id" />
			<html:hidden property="partPrice" />
			<html:hidden property="strRemark" value="" />
			<html:hidden property="order_qty_m" />
			<html:hidden property="vatRate" />
			<html:hidden property="shipCountry" />
			<html:hidden property="shipAddrId" />
			<html:hidden property="discountRate" />

			<html:hidden property="po_number" value="" />
			<html:hidden property="poDate" value="" />

			<html:hidden property="modelSysId" />
			<html:hidden property="partDesc" />
			<html:hidden property="categorySysId" />
			<html:hidden property="pn" />
			<html:hidden property="order_qty" value="" />
			<html:hidden property="currencyName" />
			<html:hidden property="deliveryFee"  styleId="deliveryFee"/>


			<html:hidden property="shipCompany" />
			<html:hidden property="shipContactName" />
			<html:hidden property="shipContactTel" />
			<html:hidden property="shipEmail" />
			<html:hidden property="shipAddress1" />
			<html:hidden property="shipAddress2" />
			<html:hidden property="shipTown" />
			<html:hidden property="shipPostcode" />

		</center>
		<%@include file="../../loader.jsp"%>

	</html:form>
</body>
</html>
