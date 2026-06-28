/* 作者：韩贺奇                                                                */
/* 日期：2000年05月14日                                                        */
/* 说明：该js文件的功能是用于在client端，对 user的输入进行有效性检查，主要是对字符型、  */
/* 数字型、日期型，包括其长度与精度（与数据库中的字段严格匹配，确保以后的DDL操作的成功   */
/* 概率）进行检查.                                                              */
/* 前5个以"is"开始的function是基础，在实际场合中一般不被用到，它们被后6个重要的function*/
/* 所调用；同时，前5个function之间又有调用关系，非常紧凑与精彩！                      */

function ltrim(instr) {
  var str = instr + "";
  if (str.length==0) {
    return str;
  }
  var i=0;
  while ((i<str.length)&&(str.substring(i,i+1)==" ")&&( i< 2000)) i++;
  return str.substring(i,str.length);
}

function rtrim(str) {
  var instr=str+"";
  var last_space;
  var ret;
  last_space = instr.length;
  var loop = 0;
  while ((instr.charAt( last_space - 1 ) == " " )&&(last_space > 0)&&( loop< 2000)) {
    loop++;
    last_space --;
  }
  if (last_space == 0) {
    return "";
  } else {
    return instr.substring( 0, last_space );
  }
}

function alltrim(str){
  return rtrim(ltrim(str));
}

/*   is empty? */
function isEmpty(value){
	if((value.length==0))	return(true);
	else return(false);
}

/*  at first,check int or real type */
function isBetween(value,lo,hi){
	if((value<lo)||(value>hi))  return(false);
	else return(true);
}

/*  is a digit?  */
function isDigit(value){
	var theMask='0123456789';
	if(isEmpty(value)) return(false);
	else if(theMask.indexOf(value)==-1)
	{
		return(false);
	}
	return(true);
}

/*   is a int number?    */
function isInt(value){
	var flag=true;
	if(isEmpty(value)) flag=false;
	else{
		for(var i=0;i<value.length;i++){
			if(isDigit(value.substring(i,i+1))==false){
				flag=false;
				break;
			}
		}
	}
	return(flag);
}

/*   is a real?   */
function isReal(value,decLen){
	var dot1st=value.indexOf('.');
	var dot2nd=value.lastIndexOf('.');
	var OK=true;
	if(isEmpty(value)) return(false);
	if(dot1st==-1){
		if(!isInt(value)) return(false);
		else return(true);
	}
	else if(dot1st!=dot2nd)
	{
		return(false);
	}
	else{
		var intPart=value.substring(0,dot1st);
		var decPart=value.substring(dot2nd+1);
		if(decPart.length==0)
		{
			return(false);
		}
		else if(decPart.length>decLen)
		{
			return(false);
		}
		else if(!isInt(intPart)||!isInt(decPart)) return(false);
		else return(true);
	}
}

function isCharOrDigit(value){
  var flag=true;
  var value_low=value.toLowerCase();
  var theMask='abcdefghijklmnopqrstuvwxyz0123456789';
  var lendire=value.length;
  for(var i=0;i<lendire;i++){
    var cha=value_low.charAt(i);
    if(theMask.indexOf(cha)==-1){
      flag=false;
      break;
    }
  }
  return(flag);
}



/* 以下6个function会被真正派上用场，它们均带alert信息 */

/* not null string??but its length not limited */
function inputMust(name,value)
{
	if(isEmpty(value))
	{
		alert(name+" can't be empty !");
		return(false);
	}
	else return(true);
}

function inputInt(name,value)
{
	if(!isInt(value))
	{
		alert(name+" Must be numbers !");
		return(false);
	}
	else return(true);
}

/* check mail address's validity? */
function validMail(name,value){
	var atIndex=value.indexOf('@');
	var dotIndex=value.indexOf('.',atIndex);
	var flag=true;
	var theSub=value.substring(0,dotIndex+1);
	if((atIndex<1)||(atIndex!=value.lastIndexOf('@'))||(dotIndex<atIndex+2)
		||(value.length<=theSub.length))
	{
		flag=false;
		alert(name+" isn't a valid email address !");
	}
	else flag=true;
	return(flag);
}

/* check dir validity? */
function validDir(name,value){
	var flag=true;
	if(value.indexOf('\\')!=-1 || value.indexOf('/')!=-1 ||
		value.indexOf(':')!=-1 || value.indexOf('*')!=-1 ||
		value.indexOf('?')!=-1 || value.indexOf('"')!=-1 ||
		value.indexOf('<')!=-1 || value.indexOf('>')!=-1 ||
		value.indexOf('|')!=-1)
	{
		alert(name+" should not be include :  \\ / : * ? \" < > |");
		flag=false;
	}
	return(flag);
}
/* check value is included of defined string    */
function validchar(name,value){
  var flag=true;
  var theMask='0123456789-';
  var lendire=value.length;
  for(var i=0;i<lendire;i++){
    var cha=value.charAt(i);
    if(theMask.indexOf(cha)==-1){
      alert(name+':is not valid int numbers or not separated by "-"!');
      flag=false;
      break;
    }
  }
  return(flag);
}
/* check value is included of defined string    */
function validchar_dig(name,value){
  var flag=true;
  var value_low=value.toLowerCase();
  var theMask='abcdefghijklmnopqrstuvwxyz0123456789';
  var lendire=value.length;
  for(var i=0;i<lendire;i++){
    var cha=value_low.charAt(i);
    if(theMask.indexOf(cha)==-1){
      alert(name+':is not valid numbers or letter!');
      flag=false;
      break;
    }
  }
  return(flag);
}

/*  change string with separated by '-' to date array */
function changetodate(value){
   var n=0;var birthleng=0;
   var charsep=0;
   var birthday=new Array(3);
   var lendire=value.length;
   for(var i=0;i<lendire;i++){
     var cha=value.charAt(i);
     if(cha=='-'){//?ж?cha???-??
       birthday[birthleng]=value.substring(n,i);
       birthleng++;
       n=i+1;
	   charsep=charsep+1;
     }
   }
   if(charsep>=3) {
     birthday=new Array(3);
	 return(birthday);
   }
   else {
     birthday[birthleng]=value.substring(n,lendire);
     return(birthday);
  }
}

/*   is a date type? should be entered seperatedly   */
function validDate(year_name,year_value,month_name,month_value,day_name,day_value){
	var maxDays=31;

	if(!isInt(year_value)||!isInt(month_value)||!isInt(day_value))
	{
		alert(year_name+","+month_name+", or "+day_name+" must be an int number !");
		return(false);
	}

	if(!(isBetween(year_value,1800,3000)))
	{
		alert(year_name+" should be between 1800 and 3000 !");
		return(false);
	}
	if(!(isBetween(month_value,1,12)))
	{
		alert(month_name+" should be between 1 and 12 !");
		return(false);
	}

	if(month_value==4||month_value==6||month_value==9||month_value==11)
	{
		maxDays=30;
	}
	else if(month_value==2)
	{
		if(year_value%4>0)  maxDays=28;
		else if(year_value%100==0&&year_value%400>0)  maxDays=28;
		else  maxDays=29;
	}
	if(!(isBetween(day_value,0,maxDays)))
	{
		alert(day_name+" should be between 0 and "+maxDays+" !");
		return(false);
	}
	return(true);
}

/*  The time is before today*/
function BeforeToday(year_value,month_value,day_value){
  var today=new Date();
  if(year_value>today.getYear()){
    alert("Year should be before today!");
	return false;
  }
  else if(year_value==today.getYear()){
    if(month_value>today.getMonth()+1){
      alert("Month should be before today!");
	  return false;
	}else if(month_value==today.getMonth()+1){
      if(day_value>today.getDate()){
        alert("Day should be before today!");
	    return false;
	  }
	}
  }
  return true;
}
/*  The time is after today*/
function AfterToday(year_value,month_value,day_value){
  var today=new Date();
  if(year_value<today.getYear()){
    alert("Year should be after today!");
	return false;
  }
  else if(year_value==today.getYear()){
    if(month_value<today.getMonth()+1){
      alert("Month should be after today!");
	  return false;
	}else if(month_value==today.getMonth()+1){
      if(day_value<today.getDate()){
        alert("Day should be after today!");
	    return false;
	  }
	}
  }
  return true;
}

/* check a string's length,lowLength can be 0,means this strng can be empty,but when input,its length can't be more than highLength. */
function strLengthBetween(name,value,lowLength,highLength){
	if(lowLength==0)
	{
		if(!isBetween(value.length,lowLength,highLength))
		{
			alert(name+" : number of characters can't be more than "+highLength+".");
			return(false);
		}
	}
	else
	{
		if(!isBetween(value.length,lowLength,highLength))
		{
			alert(name+" : number of characters should be between "+lowLength+" and "+highLength+".");
			return(false);
		}
	}
	return(true);
}

/* check a int number's length */
function intValueBetween(name,value,lowLength,highLength){
	if(!isInt(value))
	{
		alert(name+" is't a valid int number !");
		return(false);
	}
	if(!isBetween(value.length,lowLength,highLength))
	{
		alert(name+" : value should be between "+lowLength+" and "+highLength+".");
		return(false);
	}
	return(true);
}

/* check a real number's length */
function realValueBetween(name,value,lowLength,highLength,decLen){
	if(!isReal(value,decLen))
	{
		alert(name+" is't a valid real number with at most "+decLen+" dicimal bits !");
		return(false);
	}
	if(!isBetween(value,lowLength,highLength))
	{
		alert(name+" : value should be between "+lowLength+" and "+highLength+".");
		return(false);
	}
	return(true);
}

/*  Don't input the char "'"*/
function isSingleQuot(name,value){
   var lendire=value.length;
   for(var i=0;i<lendire;i++){
     var cha=value.charAt(i);
     if(cha=="'"){//?ж?cha???''??
	   alert(name+": shouldn't be included the Single Quot--'!");
       return false;
	 }
   }
  return true;
}

/* Data Change*/
function isDate(name,value,state){
    var year='';var month='';var day1='';
    if(!strLengthBetween(name,value,1,10)) return(false);
    if(!validchar(name,value)) return(false);
    else{
	  if(changetodate(value)[0]==null) {
	    alert("The Date is not right!");
		return(false);}
	  else year=changetodate(value)[0];
      if(changetodate(value)[1]==null) month='01'
      else month=changetodate(value)[1];
      if(changetodate(value)[2]==null) day1='01'
      else day1=changetodate(value)[2];
    }
    if(!validDate('Year',year,'Month',month,'Day',day1)) return(false);
	if(state=="before"){
      if(!BeforeToday(year,month,day1)) return(false);
	}else if(state=="after"){
      if(!AfterToday(year,month,day1)) return(false);
	}else if(state==''){}
    value=year+'-'+month+'-'+day1;
	return true;
}

/*****Julin.Ren--判断小数点后是否保留两位小数--2004-09-24--Start******/
function Round(a_Num , a_Bit)
    {
      return( Math.round(a_Num * Math.pow (10 , a_Bit)) / Math.pow(10 , a_Bit))
    }

function isNumLastTwo(value){
   var dot1st=value.indexOf('.');
	var dot2nd=value.lastIndexOf('.');
	var number=value;
        var number_one=0;
        var number_two=0;
        var number_thr=0;
        number_one=value.substring(0,(value.length-1));
        number_two=value.substring(0,(value.length-2));
        number_thr=value.substring(0,(value.length-3));
          //if (!isReal(value,2))
          {
              if (dot2nd==-1)
               {number=value+".00";
                }
              if (number_one.lastIndexOf('.')!==-1)
                {number=value+"0";
                }
              if (number_two.lastIndexOf('.')!==-1)
                {number=value;
                }
              if (number_thr.lastIndexOf('.')!==-1)
                {number=Round(value,2);
                }
           }
       return number;
}

function textCounter(field, maxlimit) {

if (field.value.length >= maxlimit) // if too long...trim it!
{
//alert("message1:"+field.value.length+" max1:"+maxlimit);
field.value = field.value.substring(0, maxlimit-1);
}
// otherwise, update 'characters left' counter

}

/*****Julin.Ren--判断小数点后时候保留两位小数--2004-09-24--End*****/
