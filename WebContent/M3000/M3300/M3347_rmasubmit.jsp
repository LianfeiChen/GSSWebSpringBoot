<%@ include file="/Header/TagHeader.jsp"%>
<html>
<head>
<title>
M3347_rmasubmit
</title>
</head>
<body bgcolor="#ffffff">
<br>
<div align="center">
<table style="border: 0px; border-spacing: 0px; width: 500px; margin-right: auto; margin-left: auto;" >
<tr>
  <td><div align="left"><font face="Arial" size=2>
       Dear Customer, your new RMA application has been successfully registered.</font>.
      <!--An email has been sent to your email address, please refer to it for more details.-->
      </div></td></tr>
</table>
<br>
<input type="button" name="upload photos" value="UploadPhotos" onClick="UploadPhotos('${rmaid}')">&nbsp;&nbsp;
<input type="button" name="back" value="Back" onClick="JavaScript:Back()">
</div>
<script type="text/javascript">
  function UploadPhotos(rmaid)
 {
   window.open("/MSS/M7000/upload.jsp?id="+rmaid+"&category=w&rep=aaa","Index","height=300,width=500,left=250,top=120,resizable=yes,scrollbars=yes");
 }
  function Back()
  {
    window.location="${ctx}/M3347Action.do?sub=INIT";
  }
</script>
</body>
</html>

