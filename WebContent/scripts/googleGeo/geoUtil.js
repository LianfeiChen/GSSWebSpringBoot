/**
 * jQuery Geocoding and Places utilities
 *
 * @author Lianfei
 */





//check if an address valid or not. return false if address is empty
//else it will invoke callbackFunc
function validAddressByGeo(currentAddress, callbackFunc) {
	var geocoder = new google.maps.Geocoder();
	this.result=null;

	/* If the address is blank, then this is for the required validator to deal with. */
	if (!currentAddress) {
		return false;
	}


	/* Google Maps doesn't like line-breaks, remove them */
	currentAddress = currentAddress.replace(/\n/g, "");

	geocoder.geocode({'address' : currentAddress}, function(results, status) {

		/* The code below only gets run after a successful Google service call has completed. 
		 * Because this is an asynchronous call, the validator has already returned a 'true' result to supress an error message and then cancelled the form submission.  
		 * The code below needs to fetch the true validation from the Google service and then re-execute the jQuery form validator to display the error message.  
		 * Futhermore, if the form was being submitted, the code below needs to resume that submit. */
		var address;
		// Google reported a valid geocoded address
		if (status == google.maps.GeocoderStatus.OK) {

			// Get the formatted Google result
			address = results[0].formatted_address;

			// Count the commas in the fomatted address. This doesn't look great, but it helps us understand how specific the geocoded address is.  For example, "CA" will geocde to "California, USA". 
			//numCommas = address.match(/,/g).length;
			//numCommas >= 3
			// A full street address will have at least 3 commas.  Alternate techniques involve fetching the address_components returned by Google Maps. That code looked even more ugly.
//			if (numCommas >= 3) {
//				// We have a valid geocoded address
//				isValid = true;
//			} else {
//				/* Google Maps was able to geocode the address, but it wasn't specific enough (not enough commas) to be a valid street address. */
//				isValid = false;
//			}
			
			//check address validation. if it is any of street_address, premise,  subpremise, point_of_interest,store, return true
			var isValid = false;
			var aTypes = results[0].types;
			for(iType=0;iType<aTypes.length;iType++){
				if(aTypes[iType]=='street_address'||
						aTypes[iType]=='premise'||
						aTypes[iType]=='subpremise'||
						aTypes[iType]=='point_of_interest'||
						aTypes[iType]=='store'){
					isValid=true;
					break;
				}
			}
			

			// Otherwise the address is invalid
		} else {
			isValid = false;
		}
		callbackFunc(isValid, address);
	});
	return true;
}


	//-----------------------------------------------------------------------------------------------------
	// GeoAddressWidget Class
	// the parameter refers to html element Ids, they can be <INPUT>, <SELECT>,or <DIV>,<SPAN>,<LABEL> etc
	function GeoAddressWidget (companyNameId ,address1Id ,address2Id ,cityId,stateId ,postalCodeId,countryId) {
		//define fields
	    this.companyNameId = companyNameId;
	    this.address1Id = address1Id;
	    this.address2Id = address2Id;
	    this.cityId = cityId;
	    this.stateId = stateId;
	    this.postalCodeId = postalCodeId;
	    this.countryId = countryId;
	 
	    //define functions
	    //internal functions
	    this.getAddressItemValue= function(addrItemId){
	    	if($('#'+addrItemId).prop('value')!=undefined)
	    		return $('#'+addrItemId).val();
	    	else
	    		return $('#'+addrItemId).text();
	    }
	    
	    this.setAddressItemValue= function(addrItemId, value){
	    	if($('#'+addrItemId).prop('value')!=undefined)
	    		return $('#'+addrItemId).val(value);
	    	else
	    		return $('#'+addrItemId).text(value);
	    }
	    
	    //build an address line by address, city etc
	    this.buildAddressLine= function (companyName ,address1 , address2,	city ,	state ,	postalcode ,country)
	    {
	    	var addrLine ="";
	    	if($.trim(companyName))
	    		addrLine += $.trim(companyName)+", ";
	    	
	    	addrLine += $.trim(address1);
	    	if($.trim(address2))
	    		addrLine += ", "+$.trim(address2);
	    	if($.trim(city))
	    		addrLine += ", "+$.trim(city);
	    	if($.trim(state))
	    		addrLine += ", "+$.trim(state);
	    	if($.trim(postalcode))
	    		addrLine += ", "+$.trim(postalcode);
	    	if($.trim(country))
	    		addrLine += ", "+$.trim(country);
	    	return addrLine;
	    }
	    //if error, return empty object
	    //convert result of geolocation to address object
	    this.convertAddress=function (geoResult){
	    	//convert google geocode result to address object
	    	var addrObj = {
	    			streetNumber:"",
	    			addressLine1:"",
	    			postalCode:"",
	    			city:"",
	    			state:"",
	    			country:"",
	    			stateCode:"",
	    			countryCode:"",
	    			companyName:"",
	    		};
	    	//check input
	    	if(!geoResult)
	    		return addrObj;
	    	//then start to convert
	    	//iterate geoResult.address_components
	    	if(!geoResult.address_components)
	    		return addrObj;
	    	
	    	for (var iPtr = 0; iPtr < geoResult.address_components.length; iPtr++) {
	    		var addrItem= geoResult.address_components[iPtr];
	    		switch(addrItem.types[0]){
	    			case "street_number":
	    				addrObj.streetNumber = addrItem.long_name;
	    				break;
	    			case "route":
	    				addrObj.addressLine1 = addrItem.long_name;
	    				break;
	    			case "postal_code":	
	    				addrObj.postalCode = addrItem.long_name;
	    				break;
	    			case "postal_town":
	    				addrObj.city = addrItem.long_name;
	    				break;
	    			case "locality":
	    				if(!addrObj.city)
	    					addrObj.city = addrItem.long_name;
	    				break;
	    			case "sublocality_level_1":	
	    				if(!addrObj.city)
	    					addrObj.city =addrItem.long_name; 
	    			case "country":
	    				addrObj.country = addrItem.long_name;
	    				addrObj.countryCode = addrItem.short_name;
	    				break;
	    			case "administrative_area_level_1":
	    				addrObj.state = addrItem.long_name;
	    				addrObj.stateCode = addrItem.short_name;
	    				break;
	    		}
	    	}
	    	//check street_address
	    	if(geoResult.adr_address){
	    		var addrLine1=$(geoResult.adr_address).filter('span.street-address').text();
	    		if(addrLine1)
	    			addrObj.addressLine1=addrLine1;
	    	}
	    	if(geoResult.name)
	    		addrObj.companyName = geoResult.name;
	    	addrObj.placeId = geoResult.place_id;
	    	return addrObj;
	    }
	    
	    
	    //create initGeo function
	    this.initGeo=function (addrInputId) {
			var input = document.getElementById(addrInputId);
			var autocomplete = new google.maps.places.Autocomplete(input);
			var widget = this;//save this context
			var placeChangeCallBack = new function(){
				return function(){
					var place = this.getPlace();
					if (place.geometry) {
						//address found, set other controls value or text
						var addrObj=this.convertAddress(place);
						var line1 = addrObj.addressLine1;
						if(addrObj.streetNumber) line1 = addrObj.streetNumber +" "+line1;
						widget.setAddressItemValue()
						
						widget.setAddressItemValue(widget.companyNameId,addrObj.companyName);
						widget.setAddressItemValue(widget.address1Id,line1);
						widget.setAddressItemValue(widget.address2Id,addrObj.addressLine2);
						widget.setAddressItemValue(widget.cityId,addrObj.city);
						widget.setAddressItemValue(widget.stateId,addrObj.state);
						widget.setAddressItemValue(widget.postalCodeId,addrObj.postalCode);
						widget.setAddressItemValue(widget.countryId,addrObj.country);
						 
					}
				};
						
			};
			autocomplete.addListener('place_changed',placeChangeCallBack );
	    };
	    
	    //get address by postal code
	    this.getAddressByPostalCode= function(callbackFunc){
	    	var geocoder = new google.maps.Geocoder();
	    	var postcodeAddress = 
	    		this.getAddressItemValue(this.postalCodeId) +", "+
	    		this.getAddressItemValue(this.countryId);

	    	if (!postcodeAddress) {
	    		return false;
	    	}
	    	geocoder.geocode({'address' : postcodeAddress}, function(results, status) {

	    		/* The code below only gets run after a successful Google service call has completed. 
	    		 * Because this is an asynchronous call, the validator has already returned a 'true' result to supress an error message and then cancelled the form submission.  
	    		 * The code below needs to fetch the true validation from the Google service and then re-execute the jQuery form validator to display the error message.  
	    		 * Futhermore, if the form was being submitted, the code below needs to resume that submit. */
	    		var addressResult=null;
	    		// Google reported a valid geocoded address
	    		if (status == google.maps.GeocoderStatus.OK) {
	    			isValid=true;
	    			// Get the formatted Google result
	    			//address = results[0].formatted_address;
	    			addressResult = results[0];
	    			//check address validation. if it a postal_code or locality, return true
	    			
	    		} else {
	    			isValid = false;
	    		}
	    		callbackFunc(isValid, addressResult);
	    	});
	    }
	    
	    //create validatePostalCode function
	    this.validatePostalCode=function (callbackFunc) {
	    	var geocoder = new google.maps.Geocoder();
	    	var postcodeAddress = this.getAddressItemValue(this.cityId) +", "+
	    		this.getAddressItemValue(this.postalCodeId) +", "+
	    		this.getAddressItemValue(this.countryId);

	    	if (!postcodeAddress) {
	    		return false;
	    	}

 
	    	geocoder.geocode({'address' : postcodeAddress}, function(results, status) {

	    		/* The code below only gets run after a successful Google service call has completed. 
	    		 * Because this is an asynchronous call, the validator has already returned a 'true' result to supress an error message and then cancelled the form submission.  
	    		 * The code below needs to fetch the true validation from the Google service and then re-execute the jQuery form validator to display the error message.  
	    		 * Futhermore, if the form was being submitted, the code below needs to resume that submit. */
	    		var address;
	    		// Google reported a valid geocoded address
	    		if (status == google.maps.GeocoderStatus.OK) {

	    			// Get the formatted Google result
	    			address = results[0].formatted_address;
	    			
	    			//check address validation. if it a postal_code or locality, return true
	    			var isValid = false;
	    			var aTypes = results[0].types;
	    			for(iType=0;iType<aTypes.length;iType++){
	    				if(aTypes[iType]=='postal_code'||
    						aTypes[iType]=='locality'||
    						aTypes[iType]=='establishment'||
    						aTypes[iType]=='point_of_interest'){
	    					isValid=true;
	    					break;
	    				}
	    			}
	    		} else {
	    			isValid = false;
	    		}
	    		callbackFunc(isValid, address);
	    	});
	    }
	    
	    
	    
	}