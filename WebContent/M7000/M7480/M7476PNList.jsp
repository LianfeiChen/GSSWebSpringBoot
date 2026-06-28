<%--
    Document   : M7476
    Created on : 07-Aug-2009, 10:48:59
    Author     : Jaty
--%>

<%@ page contentType = "text/html; charset=UTF-8" %>
<html>
<head>
<title>M7476 SP Sale Quotation</title>
<%@ include file = "/Header.jsp"%>

<script type="text/javascript">

function doAdd(com_part_sys_id,pn,price,item)
{

//		alert("item: "+item);
	var aOrderQty = document.all.ordered_qty;
	
	var sQty = "";
	if(aOrderQty.length==undefined)
	{
		sQty = aOrderQty.value;
		if(!inputInt("Order Qty",sQty))return false;
		nQty = new Number(sQty);
	}else{
		var aRownum = new Number(item);
		sQty = aOrderQty(aRownum).value;
		if(!inputInt("Order Qty",sQty))return false;
		nQty = new Number(sQty);
	}

//	var nQty = new Number(aQty);
	if(nQty=0){
		alert("Order Qty can not be 0!");
		return false;
	}

	document.all.com_part_sys_id.value = com_part_sys_id;
	document.all.pn.value = pn;
	document.all.order_qty.value = sQty;
	document.all.partPrice.value = price;
	document.forms[0].add.disabled=true;
	document.all.sub.value = "doAddWeb";
//	document.forms[0].target="_self";
	document.forms[0].submit();
}
function doAddByModel()
{
	document.all.com_part_sys_id.value = "";
	document.forms[0].add_m.disabled=true;
	document.all.sub.value = "doAddWeb";
//	document.forms[0].target="_self";
	document.forms[0].submit();
}

function IsNumeric(szStr)
{
    var  i, iPtCount, cChar;
    if(szStr.length<=0)
        return false;
    iPtCount=0;
    for(i=0;i<szStr.length;i++)
    {
        cChar = szStr.charAt(i);
        if(cChar=='.')
            iPtCount++;
        else if(cChar>'9'||cChar<'0')
            return false;
    }
    if(iPtCount>1)
        return false;
    else
        return true;
}

//    function doReturn(){
//        document.all.sub.value = "doContinueQuotation";
////        document.forms[0].target="_self";
//        document.forms[0].submit();
//    }

</script>

</head>
<body >

<html:form target="quoteFrame" action = "/m7476Action" method = "post">

<center>

			  	<font color="red"><bean:write property="strMessage" name="m7476ActionForm" filter="false"/></font>
			  <br >
			  <br >
			  <br >
	<table style=" width: 100%; margin-right: auto; margin-left: auto;" border="1"  class="normal">
	<caption  class='label' >SP PN List:</caption>
	<tr class="header">
		<td align="center" width="15%">Part Number </td>
		<td align="center" width="20%">Category </td>
		<td align="center" width="25%">Description </td>
		<td align="center" width="15%">Price </td>
		<td align="center" width="10%">Qty </td>
		<td align="center" width="15%">&nbsp;</td>
    </tr>
<logic:notEmpty property="spPartList" name="m7476ActionForm">
	<logic:iterate id="item"  indexId="itemIndex" property="spPartList" name="m7476ActionForm">
	<tr class="oddfield">
	<td align="center"><bean:write name="item" property="COM_PART_ID"/></td>
    <td align="center"><bean:write name="item" property="CATEGORY_NAME"/></td>
	<td align="center"><bean:write name="item" property="COM_PART_DESC"/></td>
	<td align="center"><bean:write name="item" property="CURRENCY"/>&nbsp;&nbsp;<bean:write name="item" property="STR_PRICE"/></td>
	<td align="center"><input type=text  name="ordered_qty" size="1" value=""/>
	</td>
	<td align="left">
		<input type="button" name="add" class="buttonleg" value="&nbsp;Add to Cart&nbsp;" onclick = "doAdd('<bean:write name="item" property="COM_PART_SYS_ID"/>','<bean:write name="item" property="COM_PART_ID"/>','<bean:write name="item" property="PRICE"/>','<bean:write name="item" property="ITEM"/>')">
	</td>
    </tr>
</logic:iterate>
</logic:notEmpty>
<logic:empty property="spPartList" name="m7476ActionForm">
	<tr>
		<td align="center" width="100%" colspan="6">
	<font color=red>No Result!</font>
	</td>
    </tr>
</logic:empty>
</table>
<br />
<logic:notEmpty property="modelName" name="m7476ActionForm">
	not found in above list?
<table style="width: 75%; margin-right: auto; margin-left: auto;" border="1" class="normal">
	<tr>
	<td class="field" width="30%"><bean:write name="m7476ActionForm" property="partDesc"/></td>
	<td class="field" width="30%"><bean:write name="m7476ActionForm" property="modelName"/></td>
	<td class="field" width="30%">Order Qty = <input type=text  name="order_qty" size="1" value=""/></td>
	<td class="field" width="70%">
		<input type="button" name="add_m" class="buttonleg" value="Add to Cart" onclick = "doAddByModel()">
	</td>
	<tr />
</table>
</logic:notEmpty>
<logic:empty  property="modelName" name="m7476ActionForm">
	<html:hidden property="order_qty" value=""/>
</logic:empty>
		<br>
 
<br>

				<html:hidden property="sub" value="" />
<html:hidden property="customer_id"/>
<html:hidden property="depot_id"/>
<html:hidden property="depotName"/>
<html:hidden property="sp_sale_order_id"/>
<html:hidden property="modelSysId"/>
<html:hidden property="partDesc"/>
<html:hidden property="categorySysId"/>
<html:hidden property="com_part_sys_id"/>
<html:hidden property="partPrice"/>
<html:hidden property="pn"/>

</center>


</html:form>
</body>
</html>
