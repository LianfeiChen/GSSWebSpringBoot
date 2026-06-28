<%@ include file="/Header/TagHeader.jsp"%>
<html>
<head>
<title>M7476 SP Sale Order Detail</title>
<%@ include file="/Header/StyleJSHeader.jsp"%>
    </head>

    <body >
       <div style="text-align:center;width: 760px;margin:  auto;">
		<div style="text-align:left">
		
 		Dear Customer,
 		<br>  <br>
 		<c:if test="${m7476ActionForm.spSaleOrderStatus!='3'}">
 		Your request <b>[${m7476ActionForm.sp_sale_order_id}]</b> has been recorded in the system and will provide you the quote with all item price.  <br>
 		</c:if>
 		
 		<c:if test="${m7476ActionForm.spSaleOrderStatus=='3'}">
		Your order  <b>${m7476ActionForm.sp_sale_order_id}</b> has been booked into system and will provide lead time as soon as possible.<br>
		</c:if>   
		</div>	 
    <table style="width: 800px; margin-right: auto; margin-left: auto;"   border="1" class="normal" >

     <c:if test="${not empty m7476ActionForm.spOrderList}">
       <tr class="header">
        <td nowrap align="left">PN</td>
        <td nowrap align="left">PN Desc</td>
        <!-- td nowrap align="left">Actual Price</td-->
        <td nowrap align="left">Order Qty</td>
       </tr>
      <c:forEach items="${m7476ActionForm.spOrderList}" var="item_list" varStatus="itemIndex">
       <tr class="oddfield">
        <td align="left" nowrap>${item_list.PN}</td>
        <td align="left" nowrap>${item_list.PN_DESC}</td>
        <!-- td align="left" nowrap>${item_list.CURRENCY} ${item_list.ACTUAL_PRICE}</td-->
        <td align="left" nowrap>${item_list.ORDER_QTY}</td>
       </tr>

      </c:forEach>
      <!-- 
      <c:if test="${strMessage!='email' and (not empty m7476ActionForm.spOrderList[0].DELIVERY_FEE)}">
      	<c:set var="deliveryItem" value="${m7476ActionForm.spOrderList[0]}" />
	      <tr class="oddfield">
	        <td align="left" nowrap>${deliveryItem.DELIVERY_OPTION} </td>
	        <td align="left" nowrap>${deliveryItem.DELIVERY_OPTION} </td>
	        <td align="left" nowrap>${deliveryItem.CURRENCY} $ { deliveryItem.DELIVERY_FEE } </td>
	        <td align="left" nowrap>1</td>
	       </tr>
      </c:if>
       -->
     </c:if>
    </table>
		<br> <br> <br>=====================================
		<br> <a href='http://tpm.getacuk.com/'>http://tpm.getacuk.com/</a> 
		<br>===================================== <br />
	</div>
</body>
</html>
