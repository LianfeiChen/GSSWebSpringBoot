function isNullOrBlank(stringToValidate)
{
  var nullOrBlank = new Boolean(false);
  if (stringToValidate == null || stringToValidate == "" || stringToValidate == " "){
     nullOrBlank = true;
  }
  return nullOrBlank;
}
function isDigits(TheText,TheMessage)
{
  var checkOK = "0123456789";
  var allValid = true;
  var validGroups = true;
  var decPoints = 0;
  var allNum = "";

  for (i = 0;  i < TheText.length;  i++)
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
function isRightLength(TheText,TheLen,TheMessage)
{
  var allValid = true;
  if (TheText.length!=TheLen) {
    allValid = false;
    alert(TheMessage);
  }
  return allValid;
}
function hasSpacer(findSpacer)
{
  var foundSpace = new Boolean(false);
  var len = findSpacer.length;
  findSpacer = findSpacer.substring(0, len);
  for (var i = 0; i < len; i++){
     var check = findSpacer.charAt(i);
     if (check == " "){
       return true;
     }
  }
  return foundSpace;
}
function maxLength(strVal, max)
{
  var exceedsMaxLength = new Boolean(false);
  if (strVal.length >= max){
    exceedsMaxLength = true;
  }
  return exceedsMaxLength;
}
function hasSingleOrDoubleQuote(varQuoteCheck)
{
 var noQuoteString = new Boolean(false);
  if (varQuoteCheck.search(/["']/)  != -1) {
     noQuoteString = true;
  }
  return noQuoteString;
}
function validateEmailAddress(emailAddress)
{
        var errorMessage = new String();
        var errorFlag    = new Boolean();
        //check that email address is not null or blank

        errorFlag    = true;
        if(isNullOrBlank(emailAddress) == true)
        {
                        errorMessage = "Email isn't available!";
                errorFlag    = false;
        }
        else
        {
                //check the position of the @ symbol
                var firstAtIndex = emailAddress.indexOf("@");
                var lastAtIndex = emailAddress.lastIndexOf("@");

                if(firstAtIndex == -1)
                {
                        //@ symbol is missing
                        errorMessage = "Email isn't available!";
                errorFlag    = false;
                }
                else
                {
                        if(firstAtIndex != lastAtIndex)
                        {
                                //more than one @ symbol is present
                                errorMessage = "Email isn't available!";
                                errorFlag    = false;
                        }
                        if(firstAtIndex == 0)
                        {
                                //@ symbol is first in the address
                                errorMessage = "Email isn't available!";
                                errorFlag    = false;
                        }
                        if(lastAtIndex == (emailAddress.length - 1))
                        {
                                //@ symbol is last in the address
                                errorMessage = "Email isn't available!";
                                errorFlag    = false;
                        }
                }


                //check the position of the "."
                var firstPeriodIndex = emailAddress.indexOf(".");
                var lastPeriodIndex = emailAddress.lastIndexOf(".");

                if(firstPeriodIndex == -1)
                {
                        // '.' symbol is missing
                        errorMessage = "Email isn't available!";
                        errorFlag    = false;
                }
                else
                {
                        if(firstPeriodIndex == 0)
                        {
                                // '.' symbol is first in the address
                        errorMessage = "Email isn't available!";
                                errorFlag    = false;
                        }
                        if(lastPeriodIndex == (emailAddress.length - 1))
                        {
                                // '.' symbol is last in the address
                        errorMessage = "Email isn't available!";
                                errorFlag    = false;
                        }
                }

                // check for a comma or semi-colon
                var commaIndex = emailAddress.indexOf(",");
                var semiIndex = emailAddress.indexOf(";");

                if(commaIndex != -1 || semiIndex != -1)
                {
                        // more than one email address is present
                        errorMessage = "Email isn't available!";
                        errorFlag    = false;
                }

                // check for a space
                if(hasSpacer(emailAddress) == true)
                {
                        errorMessage = "Email isn't available!";
                        errorFlag    = false;
                }

                // check length
                if(maxLength(emailAddress, 80) == true)
                {
                        errorMessage = "Email isn't available!";
                        errorFlag    = false;
                }

                // verify that a period follows @ symbol
                if(lastPeriodIndex != -1 && lastAtIndex != -1 && lastPeriodIndex < lastAtIndex)
                {
                        errorMessage = "Email isn't available!";
                        errorFlag    = false;
                }

                // check that @. does not occur
                if(emailAddress.indexOf("@.") != -1)
                {
                        errorMessage = "Email isn't available!";
                        errorFlag    = false;
                }

                // verify that address does not contain a single or double quote
                if(hasSingleOrDoubleQuote(emailAddress) == true)
                {
                        errorMessage = "Email isn't available!";
                        errorFlag    = false;
                }
        }
    if (errorFlag == false) {
       alert(errorMessage);
    }
    return errorFlag;
}
function validateItem(TheItem,TheMessage) {
  var errorMessage = new String();
  var errorFlag    = new Boolean();
  errorFlag    = true;
  if (isNullOrBlank(TheItem) == true){
     errorMessage = errorMessage.concat(TheMessage);
     errorFlag    = false;
     alert(errorMessage);
  }
  return errorFlag;
}
function checkPwd(Pwd1,Pwd2,TheMessage) {
  var errorMessage = new String();
  var errorFlag    = new Boolean();
  errorFlag    = true;
  if (Pwd1!=Pwd2){
     errorMessage = errorMessage.concat(TheMessage);
     errorFlag    = false;
     alert(errorMessage);
  }
  return errorFlag;
}

