function gBS(){//&#33719;&#21462;&#31383;&#21475;&#25991;&#26412;&#22823;&#23567;
    BSW=document.body.clientWidth ;
	BSH=document.body.clientHeight ;
    BSHs=document.body.scrollHeight;
    BSHt=document.body.scrollTop;
}
function sW(width,height,html,isshadow,wbg,wnbg,overflow){

//	alert("width    "+width);
    gBS();
    this.winW=width;        //&#31383;&#21475;&#23485;&#24230;
    this.winH=height;        //&#31383;&#21475;&#39640;&#24230;
    this.winHtml=html;        //&#31383;&#21475;&#20869;&#23481;
    this.winS=isshadow;        //&#26159;&#21542;&#26377;&#36974;&#32617;&#23618;
    this.winBg=wbg;      //&#36974;&#32617;&#23618;&#32972;&#26223;
    this.winBn=wnbg;      //&#20869;&#23481;&#23618;&#32972;&#26223;
    this.bgn=null;            //&#36974;&#32617;&#23618;ID
    this.cn=null;            //&#20869;&#23481;&#23618;ID
    var relTop=(BSH-this.winH)/2 > 0 ? (BSH-this.winH)/2:0;
    var objTop = parseInt(BSHt+relTop)+"px";
    var objTop = "40px";
    this.clDiv=function clDiv(){
        if(this.winS==1){
            getObject(this.bgn).style.display="none";
        }
        getObject(this.cn).style.display="none";
    };
    this.crDiv=function crDiv(){

        var doc=document;
        var docB=doc.body;
        if( getObject(this.cn)){
            if(this.winS==1){
                getObject(this.bgn).style.display="block";
            }
            getObject(this.cn).style.display="block";
            getObject(this.cn).style.top = objTop;
            return;
        }
        if(this.winS==1){
            var gD=doc.createElement("div");
            gD.setAttribute("id",this.bgn);
            gD.style.zIndex="98";
            gD.style.top = "0";
            gD.style.left = "0";
            gD.style.width = BSW+"px";
            gD.style.height = BSHs+"px";
            gD.style.position = "absolute";
            gD.style.background = this.winBg;
            gD.style.filter="alpha(opacity=60)";
            gD.style.opacity="0.4";
            gD.innerHTML="<!--[if lte IE 6.5]><iframe></iframe><![endif]-->"
            docB.appendChild(gD);
        }
        var objLeft = parseInt(docB.scrollLeft+(BSW - this.winW)/2)+"px";

        var nD=doc.createElement("div");
        nD.setAttribute("id",this.cn);
        nD.style.top = objTop;
        nD.style.left = objLeft;
        nD.style.position = "absolute";
        nD.style.width= this.winW+"px";
        nD.style.height= this.winH+"px";
//		nD.style.overflow="scroll";
		nD.style.overflow=overflow;
        nD.style.border = "1px #000 solid";
//		nD.style.-moz-border-radius = "8px";
//		nD.style.-webkit-border-radius= "8px";
        nD.style.zIndex="99";
        nD.style.background = this.winBn;
        nD.innerHTML =this.winHtml;
        docB.appendChild(nD);
    };
}
function getObject() {
  var elements = new Array();
  for (var i = 0; i < arguments.length; i++) {
    var element = arguments[i];
    if (typeof element == 'string')
      element = document.getElementById(element);

    if (arguments.length == 1)
      return element;

    elements.push(element);
  }

  return elements;
}

//--cookie functions
//set cookie, c_name is cookie name, value is cookie value, exdays is expire
//days from now
function setCookie(c_name, value, exdays)
{
	var exdate = new Date();
	exdate.setDate(exdate.getDate() + exdays);
	var c_value = escape(value)
			+ ((exdays == null) ? "" : "; path=/WEB;expires=" + exdate.toUTCString());
	document.cookie = c_name + "=" + c_value;
}
function removeCookie(cookieName)
{
	document.cookie = cookieName + '=;path=/WEB;expires=Thu, 01 Jan 1970 00:00:01 GMT;';
}
//get cookie value by cookie name
function getCookie(c_name) {
	var i, x, y, ARRcookies = document.cookie.split(";");
	for (i = 0; i < ARRcookies.length; i++) {
		x = ARRcookies[i].substr(0, ARRcookies[i].indexOf("="));
		y = ARRcookies[i].substr(ARRcookies[i].indexOf("=") + 1);
		x = x.replace(/^\s+|\s+$/g, "");
		if (x == c_name) {
			return unescape(y);
		}
	}
}


//disable all buttons in the page
function disableAllButtons()
{
	var aButton = document.getElementsByTagName("INPUT");
	var iPtr;
	for(iPtr=0;iPtr<aButton.length;iPtr++)
	{
		if(aButton[iPtr].type=="button" || aButton[iPtr].type=="submit")
		{
			aButton[iPtr].disabled = true;
		}
	}
	aButton = document.getElementsByTagName("BUTTON");
	for(iPtr=0;iPtr<aButton.length;iPtr++)
	{
		aButton[iPtr].disabled = true;
	}
}
//enable all the buttons in the page
function enableAllButtons()
{
	var aButton = document.getElementsByTagName("INPUT");
	var iPtr;
	for(iPtr=0;iPtr<aButton.length;iPtr++)
	{
		if(aButton[iPtr].type=="button" || aButton[iPtr].type=="submit")
		{
			aButton[iPtr].disabled = false;
		}
	}
	aButton = document.getElementsByTagName("BUTTON");
	for(iPtr=0;iPtr<aButton.length;iPtr++)
	{
		aButton[iPtr].disabled = false;
	}
}

//jquery must  be ready 
function trimAllTextBoxes(form)
{
	$('form input[type="text"],form textarea').each(function(index, element){
		element.value = $.trim(element.value);
	});
}

//update state or province controls
//FOR USA customer, show states listbox, else show province textbox
function switchStateProvince(countryVal, stateCtrlId, provinceCtrlId)
{
	if("USA"== countryVal||"CANADA"== countryVal){
		//show state list
		$('#'+stateCtrlId).show();
		//$('#'+stateCtrlId).val('');
		$('#'+provinceCtrlId).hide();
	}
	else{
		//show province text
		$('#'+stateCtrlId).hide();
		$('#'+provinceCtrlId).show();
		$('#'+provinceCtrlId).val('');
	}
}
//format date object with default browser setting
//showTime is boolean: true means show both date and time, else only show date
function formatDateObject(dateObj, showTime)
{
	if(!dateObj)
		return "";
	var date = new Date(dateObj);
	if(dateObj.time)
		date = new Date(dateObj.time);
	if(showTime)
		return date.toLocaleString();
	else
		return date.toLocaleDateString();
}

//date utils
//jsonObj is a json object which contains date info (year, month[0-11], date, hours, minuts, seconds, time[miliseconds])
function jsonObject2Date(jsonObj)
{
	if(jsonObj){
		return new Date(jsonObj.time);
	}
	return null;
}

//define jquery common ajax call interface
function callJQueryAjax(sURL, oData, callBackFunc, errorMsg, timeout)
{
	$.ajax({
        url: sURL,
        type: "post",
        dataType: "json",
        data: oData,
        timeout: timeout||20000,
        error: function(data) {
        	if(errorMsg)
        		alert(errorMsg)
        	else
        		alert("ERROR:" + data);
        }, 
        success: function(data, status) {
        	callBackFunc(data);
        }
    });
}

//
/**
 * define jquery ajax upload call interface
 * param data is FormData
 */
function callJQueryAjaxUpload(sURL, data, callBackFunc, errorMsg, timeout, errorCallBack, isSync)
{
	$.ajax({
		  url: sURL,
		  type: "post",
		  data: data,
		  timeout: timeout||20000,
		  enctype: 'multipart/form-data',
		  traditional: true,
		  processData: false,  // tell jQuery not to process the data
		  contentType: false,   // tell jQuery not to set contentType
		  async: !isSync,
		  error: function(data) {
	        	if(errorCallBack)
	        		errorCallBack();
	        	if(errorMsg)
	        		alert(errorMsg);
	        },
	        success: function(data, status) {
	        	data = jQuery.parseJSON( data );//convert string to json
	    		callBackFunc(data);
	        }
		});
}
/**
*  define a Popup window, this function should be placed at the bottom of HTML page
*/
function PopupWin(popupWinID, htmlContent)
{
	this.popWinID = popupWinID;
	var sWinHTML = "<div class=\"popup_shadow\" id=\"shade\" style=\"display:none;\"></div>  \r\n" +
		"<div class=\"popup\" id=\""+popupWinID+"\" style=\"display:none;\">  \r\n" +
		" <a href=\"javascript:void(0)\" onclick=\"javascript:$('#"+popupWinID+", #shade').fadeOut('fast');\" class=\"btn_close\">x</a>  \r\n" +
		"    <div class=\"need_account_text\">  " +htmlContent+"\r\n"+
		"    </div>     " +
		"</div> " ;
	//document.write(sWinHTML);
	$('body').append(sWinHTML);
}
//define method PopupWin.updateContent
PopupWin.prototype.showContent = function(htmlContent) 
{
	if(htmlContent)
		$('#'+this.popWinID+' div').html(htmlContent);
	$(document).find('#'+this.popWinID+', #shade').fadeIn('slow');
};
PopupWin.prototype.show = function() 
{
	this.showContent(null);
};

PopupWin.prototype.hide = function() 
{
	$("#"+this.popWinID+", #shade").fadeOut('fast'); 
};


/**
 * define download controller
 * usage in JS: 
 * var dc = new DownloadController(url,form);
 * dc.downloadByIFrame();
 * 
 * and in Java Action, (normally, it is implemented in MSSAction or GSSDispatchAction)
 * //add cookie
 * 	Cookie cookie=new Cookie("DownloadID", "1");
 * 	httpServletResponse.addCookie(cookie);
 */
function DownloadController(url, form)
{
	//init members
	//downloadByIFrame(url, data);
	this.downloadByIFrame=function() {
		//clear cookie
		disableAllButtons();
		//start to build object to get all elements data
		var data = new Object();
		if (null != form) 
		{
			for (var iPtr = 0; iPtr < form.elements.length; iPtr++) 
			{
				data[form.elements[iPtr].name] = form.elements[iPtr].value;
			}
		}

		//build html iframe
		var $iframe, iframe_doc, iframe_html;

		//create iframe if not exists
		if (($iframe = $('#downloadFrame')).length === 0) {
			$iframe = $(
					"<iframe id='downloadFrame'  style='display: none' src='about:blank'></iframe>")
					.appendTo("body");
		}

		//get document of iframe
		iframe_doc = $iframe[0].contentWindow || $iframe[0].contentDocument;
		if (iframe_doc.document) {
			iframe_doc = iframe_doc.document;
		}

		//build iframe html
		iframe_html = "<html><head></head><body><form method='POST' action='" +url +"'>";
		Object.keys(data).forEach(
			function(key) {
				iframe_html += "<input type='hidden' name='"+key+"' value='"+data[key]+"'>";
			});
		iframe_html += "</form></body></html>";

		iframe_doc.open();
		iframe_doc.write(iframe_html);
		$(iframe_doc).find('form').submit();

		DownloadController.prototype.downloadTimerFunc = function () {
			var cookie = getCookie("DownloadID")  ;
			if (cookie!=undefined && DownloadController.prototype.downloadCheckTimer!=undefined)//cookie found
			{
				clearInterval(DownloadController.prototype.downloadCheckTimer);
				enableAllButtons();
			}
			return;
		};
		
		//set timer to check status by cookie
		removeCookie("DownloadID");		
		DownloadController.prototype.downloadCheckTimer = setInterval ('DownloadController.prototype.downloadTimerFunc();', 1000);
	};
	 
}

//show loading, based on jquery
function showLoading(){
	var loadingHTML = '<!--popup--><div class="popup_shadow" id="shade" style="display:none;"></div> '+
		'<div class="popup" id="howtopopup" style="display:none; background: rgba( 255, 255, 255, 1 ) '+ 
        '        url(\'http://tpm.getacuk.com/MSS/images/loading.gif\')  '+
        '        50% 50%  '+
        '        no-repeat; width:150px; height:80px"> '+
		' Loading... '+
		'</div>';
	if(!$('#howtopopup').length){
		$('body').append(loadingHTML);
	}
	$('#howtopopup, #shade').fadeIn('slow');
}
function hideLoading(){
	$('#howtopopup, #shade').fadeOut('slow');
}

//auto uppercase textboxes
if("undefined"!=typeof(jQuery)){
	$(document).on('blur', "input[type=text].AUTO_UPPERCASE", function () {
	    $(this).val(function (_, val) {
	        return val.toUpperCase().trim();
	    });
	});
}