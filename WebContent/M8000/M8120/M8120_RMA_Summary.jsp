<%@ include file="/Header/TagHeader.jsp"%>
<html>
<head>
<title>M8120_rmadetail</title>
<script src="${ctx}/GUSAWeb/plugins/bower_components/jquery/dist/jquery.min.js"></script>
<script type="text/javascript">
    var isSRChanged=false;
	//change RMA to Service Request
	$(document).ready(function(){
		if(!isSRChanged){
			isSRChanged=true;
			//change RMA to Service Request or RMAs to Service Requests
			// or change SR to Service Request
			var elements = document.getElementsByTagName('*');
			var strToMatch=/\bRMA([s|S]?)\b/g;
			//var srStr2Match=/\bSR([s|S]?)\b/g;

			for (var i = 0; i < elements.length; i++) {
				var element = elements[i];
				for (var j = 0; j < element.childNodes.length; j++) {
					var node = element.childNodes[j];
					if (node.nodeType === 3) {
						var text = node.nodeValue;
						var replacedText = text.replace(strToMatch, "Service Request$1");
						//replacedText = replacedText.replace(srStr2Match, "Service Request$1");

						if (replacedText !== text) {
							element.replaceChild(document.createTextNode(replacedText), node);
						}
					}
				}
			}

		}
	});
	function printRepairReport(rmaId){
	    var url="/MSS/m4211RMARepairAction.do?method=printRMARepairHTMLReport&rmaNo="+rmaId;
	    window.open(url);
	}
</script>
<style type="text/css">
textarea {margin-left: 10%;
	width: 80%;
	height: 50px;
}
table.normal
{
	width: 900px;
	margin-left: auto;
	margin-right: auto;
	border-collapse: collapse;  	
}
td{
    border-color: #7f7f7f;
}
body
{
	margin-left: auto;
	margin-right: auto;
}
.btn-danger, .btn-danger.disabled {
    background: #D74B00;
    border: 1px solid #D74B00;
    border-radius: 0px;
    color: #fff;
    font-size: larger;
}
.btn {
    border-radius: 0px;
}
</style>
<link href="${ctx}/scripts/epstyle.css" rel="stylesheet" type="text/css">
</head>
<body >

<form:form action="${ctx}/m8138MyRMAsAction.do" method="post" modelAttribute="m8138MyRMAsForm">
	<input type="hidden" name="method" value="init" >
  <table   border="1" class="normal">
    <tr>
      <td class="subheading"><mtag:message key="WEB.RMADetail"/> &nbsp; <button type="submit" name="btnBack" id="btnBack" class="btn btn-danger ">
						&nbsp; <mtag:message key="WEB.M3340CREATERMAPROBLEM.BACK"/> &nbsp; 
					</button>
					<c:if test="${not empty isVWLogin and m8130ActionForm.rmaDetail.RMA_LIVE_ID=='1' and not empty m8130ActionForm.rmaDetail.LEG_THR_BEGIN_TIME}">
					    <button type="button" name="btnRepairReport" id="btnRepairReport" class="btn btn-danger " onclick="printRepairReport('${m8130ActionForm.rmaDetail.RMA_LINE_SYS_ID}')">
                            &nbsp; <mtag:message key="WEB.RepairReport"/> &nbsp;
                        </button>
					</c:if>
					</td>
    </tr>
  </table>
  <c:set var="RMA_STATUS_FIELD" value="RMA_STATUS" />
  <c:if test="${not empty isVWLogin}">
    <c:set var="RMA_STATUS_FIELD" value="VW_RMA_STATUS" />
  </c:if>
  <table  border="1" class="normal">
    <tr>
      <td class="label2" width="22%"><mtag:message key="WEB.RMABatchNo"/></td>
      <td class="field2" width="28%">${m8130ActionForm.rmaDetail.RMA_BATCH_SYS_ID}</td>
      <td class="label2" width="22%"><mtag:message key="WEB.CustomerName"/></td>
      <td class="field2" width="28%">${m8130ActionForm.rmaDetail.CUSTOMER_NAME}</td>

    </tr>
    <tr>
      <td class="label2" width="22%"><mtag:message key="WEB.RMANo"/></td>
      <td class="field2" width="28%">${m8130ActionForm.rmaDetail.RMA_LINE_SYS_ID}</td>
      <td class="label2" width="22%"><mtag:message key="WEB.M3342CREATEVWRMA.CUSTOMER_REF" /></td>
      <td  class="field2" width="28%">${m8130ActionForm.rmaDetail.CUSTOMER_DEF_RMA}</td>
    </tr>
    <tr>
      <td class="label2"><mtag:message key="WEB.RMAStatus"/></td>
      <td class="field2">${m8130ActionForm.rmaDetail[RMA_STATUS_FIELD]}</td>
      <td class="label2"><mtag:message key="WEB.Warranty"/> </td>
      <td class="field2">${m8130ActionForm.rmaDetail.RMA_WARRANTY}</td>
    </tr>
    <tr>
      <td class="label2"><mtag:message key="WEB.RMAType"/></td>
      <td class="field2">${m8130ActionForm.rmaDetail.RMA_TYPE}</td>
      <td class="label2"><mtag:message key="WEB.RMALife"/></td>
      <td class="field2">${m8130ActionForm.rmaDetail.RMA_LIVE}</td>
    </tr>
  </table>
<br/>
 
  <table   border="1" class="normal">
    <tr>
      <td colspan="2" class="subheading"><mtag:message key="WEB.ShippingAddress"/></td>
    </tr>
	
	<tr>
		<td class="label2"><mtag:message key="WEB.ContactPerson"/></td>
		<td class="field2"><b><mtag:message key="WEB.Firstname"/>:</b> ${m8130ActionForm.rmaDetail.CONTACT_FIRNAME} 
		&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<b><mtag:message key="WEB.Surname"/>:</b> ${m8130ActionForm.rmaDetail.CONTACT_SURNAME} </td>
	</tr>
        <tr>
		<td class="label2" width="25%"><mtag:message key="WEB.Company"/></td>
		<td class="field2">${m8130ActionForm.rmaDetail.COMPANY_NAME}</td>
	</tr>
    <tr>
      <td class="label2"><mtag:message key="WEB.AddressLine1"/><br></td>
      <td class="field2">${m8130ActionForm.rmaDetail.ADDRL1}</td>
    </tr>
    <tr>
      <td class="label2"><mtag:message key="WEB.AddressLine2"/><br></td>
      <td class="field2">${m8130ActionForm.rmaDetail.ADDRL2}</td>
    </tr>
 
    <tr>
      <td class="label2"><mtag:message key="WEB.City"/><br></td>
      <td class="field2">${m8130ActionForm.rmaDetail.CITY}</td>
    </tr>
     
    <tr>
      <td class="label2"><mtag:message key="WEB.StateProvince"/><br></td>
      <td class="field2">${m8130ActionForm.rmaDetail.STATE}</td>
    </tr>
    <tr>
      <td class="label2"><mtag:message key="WEB.Postcode"/><br></td>
      <td class="field2"> ${m8130ActionForm.rmaDetail.POSTCODE}</td>
    </tr>
    <tr>
      <td class="label2"><mtag:message key="WEB.Country"/><br></td>
      <td class="field2">${m8130ActionForm.rmaDetail.COUNTRY}</td>
    </tr>
	<tr>
      <td class="label2"><mtag:message key="WEB.Phone"/><br></td>
      <td class="field2">${m8130ActionForm.rmaDetail.TELEPHONE}</td>
    </tr>
    <tr>
      <td class="label2"><mtag:message key="WEB.Mobile"/><br></td>
      <td class="field2">${m8130ActionForm.rmaDetail.CELL_PHONE}</td>
    </tr>
	<tr>
      <td class="label2"><mtag:message key="WEB.EMail"/><br></td>
      <td class="field2">${m8130ActionForm.rmaDetail.E_MAIL}</td>

    </tr>
</table>
 
  <br>

 
  <table   border="1" class="normal">
    <tr>
      <td class="subheading" colspan="2"><mtag:message key="WEB.ProductInfoinRMA"/></td>
    </tr>
    <tr>
		<td class="label2" width="25%"><mtag:message key="WEB.M1110LISTBRANCH.CREATE_DATE"/></td>
		<td class="field2"><fmt:formatDate type="date" value="${m8130ActionForm.rmaDetail.APPLY_DATE}"/></td>
	</tr>

	<tr>
		<td class="label2"><mtag:message key="WEB.Model"/></td>
		<td class="field2">${m8130ActionForm.rmaDetail.APPLY_MODEL_NAME}</td>
	</tr>
	<tr>
		<td class="label2"><mtag:message key="WEB.SN"/></td>
		<td class="field2">${m8130ActionForm.rmaDetail.APPLY_SN}</td>
	</tr>
	<tr>
		<td class="label2"><mtag:message key="WEB.PN"/></td>
		<td class="field2">${m8130ActionForm.rmaDetail.APPLY_PN}</td>
	</tr>
    <tr>
		<td class="label2"><mtag:message key="WEB.SymptomDescription"/></td>
		<td class="field2"> ${m8130ActionForm.rmaDetail.RMA_SYMPTOM}</td>
	</tr>
	   
	<tr>
     <td width="100%" align=left colspan="2" bgcolor=#CC6600>
     <font face=Arial size=2 color=#FFFFFF><mtag:message key="WEB.RMAAPPLICATIONACCESSORY"/>:</font>
     </td>
	<tr>
			<td width="100%" align=left colspan="2">
			<c:if test="${not empty m8130ActionForm.rmaaccessory}">
				<c:forEach items="${m8130ActionForm.rmaaccessory}" var="item" varStatus="itemIndex">
					<c:if test="${item.SELECT_CODE!='8'}">
						<input type="checkbox" name="itemOld" disabled="disabled" ${item.KC_PN!=''? 'checked="checked"':'' } value="${item.SELECT_ID}" />
						 ${item.SELECT_NAME}
	  				</c:if>
					<c:if test="${itemIndex.count%5==0}">
						<br />
					</c:if>
				</c:forEach>
			</c:if>
			<br>
			<font face="Arial" size=2><mtag:message key="WEB.OtherItems"/>:${m8130ActionForm.rmaAccOther}  </font>
			</td>
		</tr>
  </table>
  <br>
  <table border="1" class="normal">
    <tr>
      <td class="subheading" colspan="4"><mtag:message key="WEB.RMAReceivingInfo"/></td>
    </tr>
	<tr>
		<td class="label2" width="25%"><mtag:message key="WEB.RMAReceivingDate"/></td>
		<td class="field2" ><fmt:formatDate type="date" value="${m8130ActionForm.rmaDetail.RECEIVE_DATE}" /></td>
	</tr>
	<tr>
      <td class="label2" width="25%"><mtag:message key="WEB.RMAReceivingRemark"/></td>
      <td class="field2">${m8130ActionForm.rmaDetail.RECEIVING_REMARK}</td>
    </tr>
	<tr>
		<td class="label2"><mtag:message key="WEB.Model"/></td>
		<td class="field2">${m8130ActionForm.rmaDetail.RECEIVE_MODEL_NAME}</td>
	</tr>
	<tr>
		<td class="label2"><mtag:message key="WEB.SN"/></td>
		<td class="field2">${m8130ActionForm.rmaDetail.RECEIVE_SN}</td>
	</tr>
	<tr>
		<td class="label2"><mtag:message key="WEB.PN"/></td>
		<td class="field2" >${m8130ActionForm.rmaDetail.RECEIVE_PN}</td>
	</tr>

	<tr>
     <td width="100%" align=left colspan="2" bgcolor=#CC6600>
     <font face=Arial size=2 color=#FFFFFF><mtag:message key="WEB.RMARECVACCESSORY"/>:</font>
     </td>
     </tr>
	<tr>
			<td width="100%" align=left colspan="2">
			<font face="Arial" size=2>
			 
			 <c:if test="${not empty m8130ActionForm.recvAccessory}">
					<c:forEach items="${m8130ActionForm.recvAccessory}" var="item" varStatus="itemIndex">

						<c:if test="${item.SELECT_CODE!='8'}">
							<input type="checkbox" name="itemOld" disabled="disabled" ${item.KC_PN!=''? 'checked="checked"':'' } value="${item.SELECT_ID}" />
							 ${item.SELECT_NAME}
					   </c:if>
  					    <c:if test="${itemIndex.count%5==0}">
							<br />
						</c:if>
					</c:forEach>
				</c:if>
				</font>
			<br>
			<font face="Arial" size=2><mtag:message key="WEB.OtherItems"/>:${m8130ActionForm.recvAccOther}</font>
			</td>
		</tr>
  </table>
 

<br>
 
	<table   border="1" class="normal">
	  <tr>
		  <td colspan="4" class="subheading"><mtag:message key="WEB.Repair"/></td>
	  </tr>

	  <tr>
		  <td class="label2" width="22%" ><mtag:message key="WEB.RepairTimeFrom"/></td>
		  <td class="field2" width="28%" ><fmt:formatDate type="date" value="${m8130ActionForm.rmaDetail.REPAIR_BEGIN_DATE}" /></td>
		  <td width="22%" class="label2"><mtag:message key="WEB.RepairTimeTo"/></td>
		  <td class="field2" width="22%" ><fmt:formatDate type="date" value="${m8130ActionForm.rmaDetail.REPAIR_END_DATE}" /></td>
	  </tr>
	  <tr>
		  <td class="label2"><mtag:message key="WEB.SystemErrorCode"/></td>
		  <td colspan="3" class="field2">${m8130ActionForm.rmaDetail.ERROR_CODE_DESC}</td>
	  </tr>
	  <tr>
		  <td class="label2"><mtag:message key="WEB.EngineerComments"/></td>
		  <td colspan="3" class="field2">${m8130ActionForm.rmaDetail.COMMENTS}</td>
	  </tr>
	  <c:if test="${not empty m8130ActionForm.rmaDetail.AP_4KHH_FILE_ID}">
	  <tr>
		  <td class="label2">Autopilot 4KHH</td>
		  <td colspan="3" class="field2"><a href="${ctx}/m8138MyRMAsAction.do?method=download4KHH&fileId=${m8130ActionForm.rmaDetail.AP_4KHH_FILE_ID}">
		  	<mtag:message key="WEB.M3230REGISTERPRODUCT.DOWNLOAD"/></a></td>
	  </tr>
	  </c:if>
  </table>
<br>
 
   <table   border="1" class="normal">
    <tr>
      <td colspan="5" class="subheading"><mtag:message key="WEB.Shipping"/></td>
    </tr>
    <tr class="label2">
      <td width="25%"><mtag:message key="WEB.ShippedDate"/></td>
      <td width="25%"><mtag:message key="WEB.TrackingNo"/></td>
    </tr>
    <tr>
      <td class="field2"><fmt:formatDate type="date" value="${m8130ActionForm.rmaDetail.SHIP_DATE}" /></td>
      <td class="field2">${m8130ActionForm.rmaDetail.LEG_THR_NUM}</td>
    </tr>
  </table>

  <br>

<table   border="1" class="normal">
    <tr>
      <td colspan="4" class="subheading"><mtag:message key="WEB.CourierData"/></td>
    </tr>
    <tr class="label2">
      <td width="20%" >&nbsp;</td>
        <c:if test="${not empty isVWLogin}">
            <td width="20%"><mtag:message key="WEB.CourierName"/></td>
        </c:if>
      <td width="20%"><mtag:message key="WEB.TrackingNo"/></td>
      <td width="20%"><mtag:message key="WEB.BeginTime"/></td>
      <td width="20%"><mtag:message key="WEB.ArrivalTime"/></td>
    </tr>
    <c:if test="${m8130ActionForm.rmaDetail.REQ_TYPE=='9' or m8130ActionForm.rmaDetail.REQ_TYPE=='A'}">
    <tr>
      <td class="label2">Outbound</td>
      <c:if test="${not empty isVWLogin}">
          <td width="20%">${m8130ActionForm.rmaDetail.LEG_ONE_COM}</td>
      </c:if>
      <td class="field2">${m8130ActionForm.rmaDetail.LEG_ONE_NUM}</td>
      <td class="field2"><fmt:formatDate type="date" value="${m8130ActionForm.rmaDetail.LEG_ONE_BEGIN_TIME}"/></td>
	  <td class="field2"><fmt:formatDate type="date" value="${m8130ActionForm.rmaDetail.LEG_ONE_END_TIME}"/></td>
    <tr>
    </c:if>
    <c:if test="${m8130ActionForm.rmaDetail.REQ_TYPE!='9' and m8130ActionForm.rmaDetail.REQ_TYPE!='A'}">
    <tr>
      <td class="label2">Inbound</td>
      <c:if test="${not empty isVWLogin}">
          <td width="20%">${m8130ActionForm.rmaDetail.LEG_TWO_COM}</td>
      </c:if>
      <td class="field2">${m8130ActionForm.rmaDetail.LEG_TWO_NUM}</td>
      <td class="field2"><fmt:formatDate type="date" value="${m8130ActionForm.rmaDetail.LEG_TWO_BEGIN_TIME}"/></td>
	  <td class="field2"><fmt:formatDate type="date" value="${m8130ActionForm.rmaDetail.LEG_TWO_END_TIME}"/></td>
    <tr>
    <tr>
      <td class="label2">Outbound</td>
      <c:if test="${not empty isVWLogin}">
          <td width="20%">${m8130ActionForm.rmaDetail.LEG_THR_COM}</td>
      </c:if>
      <td class="field2">${m8130ActionForm.rmaDetail.LEG_THR_NUM}</td>
      <td class="field2"><fmt:formatDate type="date" value="${m8130ActionForm.rmaDetail.LEG_THR_BEGIN_TIME}"/></td>
	  <td class="field2"><fmt:formatDate type="date" value="${m8130ActionForm.rmaDetail.LEG_THR_END_TIME}"/></td>
    <tr>
    </c:if>
  </table>
 
</form:form> 

</body>

</html>
