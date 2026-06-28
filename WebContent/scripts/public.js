function fPopUpCalendarDlg(ctrlobj) {
  showx = event.screenX - event.offsetX - 4 - 210 ; // + deltaX;
  showy = event.screenY - event.offsetY + 18; // + deltaY;
  newWINwidth = 210 + 4 + 18;
  var time = "";
  if(ctrlobj.value==""){
    Now = new Date();
    NowDay = Now.getDate();
    NowMonth = Now.getMonth();
    NowYear = Now.getYear();
    if (NowYear < 2000) NowYear += 1900; //for Netscape
    if (NowDay < 10) NowDay = "0"+NowDay;
    if (NowMonth < 9){
        NowMonth = "0"+(NowMonth+1);
    }else{
        NowMonth = NowMonth+1;
    }
    time = NowYear+"-"+NowMonth+"-"+NowDay;
  }else{
    time = ctrlobj.value;
  }
  retval = window.showModalDialog("/WEB/calendar/CalendarDlg.htm", time, "dialogWidth:197px; dialogHeight:210px; dialogLeft:" + showx + "px; dialogTop:" + showy + "px; status:no; directories:yes;scrollbars:no;Resizable=no; help:no;"  );
  if( retval != null ) {
    ctrlobj.value = retval;
  }
}
//add with ivan at 2004-11-11-----start
function fPopUpCalendarDlgText(ctrlobj) {
    var tempdate=new Date();
    var montht=tempdate.getMonth()+1;
    var dayt=tempdate.getDate();
    if(montht<10) montht='0'+montht;
    if(dayt<10) dayt='0'+dayt;
    var date=tempdate.getYear()+"-"+montht+"-"+dayt;
  showx = event.screenX - event.offsetX - 4 - 210 ; // + deltaX;
  showy = event.screenY - event.offsetY + 18; // + deltaY;
  newWINwidth = 210 + 4 + 18;

  retval = window.showModalDialog("/WEB/scripts/CalendarDlg.htm", date, "dialogWidth:197px; dialogHeight:210px; dialogLeft:" + showx + "px; dialogTop:" + showy + "px; status:no; directories:yes;scrollbars:no;Resizable=no; help:no;"  );
  if( retval != null ) {
    ctrlobj.value = retval;
  } else {
    //alert("canceled");
  }
}
//----end

function validMail(name,value,version)
{
	var atIndex=value.indexOf('@');
	var dotIndex=value.indexOf('.',atIndex);
	var flag=true;
	var theSub=value.substring(0,dotIndex+1);
	if((atIndex<1)||(atIndex!=value.lastIndexOf('@'))||(dotIndex<atIndex+2)
		||(value.length<=theSub.length))
	{
		flag=false;
		if(version==0)
			alert(name+" isn't a valid email address!");
		else//区别在哪里？
			alert(name+" isn't a valid email address!");
	}
	else flag=true;
	return(flag);
}
function checkLength(object,length,name){
  if (object.value.length>length){
     alert(name+" is too long then 200");
  }
  object.focus();
}
function validMail(name,value)
{
	var atIndex=value.indexOf('@');
	var dotIndex=value.indexOf('.',atIndex);
	var flag=true;
	var theSub=value.substring(0,dotIndex+1);
	if((atIndex<1)||(atIndex!=value.lastIndexOf('@'))||(dotIndex<atIndex+2)
		||(value.length<=theSub.length))
	{
		flag=false;
		alert(name+" isn't a valid email address!");
	}
	else flag=true;
	return(flag);
}
function isDigits(TheText,TheMessage)
{
  var checkOK = "0123456789";
  var allValid = true;
  var validGroups = true;
  var decPoints = 0;
  var allNum = "";
  for (i = 0;i < TheText.length;i++)
  {
    ch = TheText.charAt(i);
    for (j = 0;  j < checkOK.length;  j++)
      if (ch == checkOK.charAt(j))
        break;
    if (j == checkOK.length)
    {
      allValid = false;
      break;
    }
    allNum += ch;
  }
  if (!allValid){
    alert(TheMessage);
  }
  return allValid;
}
