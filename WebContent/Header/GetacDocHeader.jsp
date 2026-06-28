<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
 <style type="text/css">
        @media screen {
            div.divFooter {
                display: none;
            }
            div.divHeader {
                display: none;
            }
        }
        @media print {
            div.divFooter {
                position: fixed;
                bottom: 0;
                width: 100%;
            }
            div.divHeader {
                position: fixed;
                top: 0;
                width: 100%;
            }
        }
        .footer_left_text {
            font-size: 8.0pt;
            line-height: 115%;
            color: #404040;
            white-space: nowrap;
        }
        .footer_right_text {
            font-size: 8.0pt;
            line-height: 115%;
            color: #404040;
            padding: 5px;
        }
</style>

<!--define header-->
<div class="divHeader">
    <div style="width: 100%;"> <img style="width: 100%;height: 30px" src="${ctx}/images/GetacColorBar.png" /> </div>
    <div style="text-align: right"> <img src="${ctx}/images/GetacLogo.png" /> </div>
</div>
<!--define footer-->
<div class="divFooter">
<c:if test="${tpm_id=='com0002884'||tpm_id=='com0021325'}">
<!--  GUK logo -->
    <table style="width: 100%">
        <tr>
            <td><img src="${ctx}/images/VATReg.png"></td>
            <td><b><span style="font-size: 10.0pt; line-height: 115%; color: #404040;padding: 5px;">Getac (UK) Limited</span></b></td>
        </tr>
        <tr>
            <td><span class="footer_left_text">Registered in England No. 4111728</span>
            </td>
            <td><span class="footer_right_text">Mitac House, Nedge Hill, Telford, Shropshire, TF3 3AH. UK &nbsp;  
                T: +44(0) 1952 207 200 &nbsp;												F: +44(0) 1952 207 268</span>
            </td>
        </tr>
        <tr>
            <td><span class="footer_left_text">VAT Registration No. 948 219 103 </span></td>
            <td><span class="footer_right_text">www.getac.com</span></td>
        </tr>
    </table>
</c:if>    
</div>