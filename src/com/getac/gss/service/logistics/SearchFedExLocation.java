package com.getac.gss.service.logistics;

/**
*
* @author LianFei
*/
import com.fedex.ws.locs.v5.*;
import com.mitac.utils.DateUtils;
import com.mitac.utils.NullTranslator;

import java.text.DecimalFormat;
import java.math.BigDecimal;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Map;
import javax.xml.ws.BindingProvider;

import org.apache.commons.collections4.CollectionUtils;
/**
 * Sample code to call the FedEx Locator service with Axis
 * <p>
 * com.fedex.dropoff.stub is generated via WSDL2Java, like this:<br>
 * <pre>
 * java org.apache.axis.wsdl.WSDL2Java -w -p com.fedex.location.stub http://www.fedex.com/...../LocactionsService?wsdl
 * </pre>
 *
 * This sample code has been tested with JDK 5 and Apache Axis 1.4
 */
public class SearchFedExLocation {



    private Address createAddress(Map<String, Object> addrContactMap) {

        Address address = new Address();
        List<String> streetLines = address.getStreetLines();
        streetLines.add(NullTranslator.avoidNull(addrContactMap.get("ADDRL1")));
        //if (StringUtils.isNotBlank(NullTranslator.avoidNull(addrContactMap.get("ADDRL2")))) {
        //    streetLines.add(NullTranslator.avoidNull(addrContactMap.get("ADDRL2")));
        //}
        address.setCity(NullTranslator.avoidNull(addrContactMap.get("CITY")));
        address.setStateOrProvinceCode(NullTranslator.avoidNull(addrContactMap.get("STATE")));
        address.setCountryCode(NullTranslator.avoidNull(addrContactMap.get("AREA_ABBR_NAME")));
        address.setPostalCode(NullTranslator.avoidNull(addrContactMap.get("POSTCODE")));

        return address;
    }

    private SearchLocationsRequest buildRequest(Map<String, Object> recepientAddrMap) {
        SearchLocationsRequest request = new SearchLocationsRequest(); // Build a request object

        request.setClientDetail(createClientDetail(FedExConstants.FEDEX_ACCOUNT_NUMBER, FedExConstants.FEDEX_METER_NUMBER));
        request.setWebAuthenticationDetail(createWebAuthenticationDetail(FedExConstants.FEDEX_DEVELOPER_KEY, FedExConstants.FEDEX_DEVELOPER_PASSWORD));
        // set transction id
        TransactionDetail transactionDetail = new TransactionDetail();
        transactionDetail.setCustomerTransactionId("Query location"); // The client will get the same value back in the response
        request.setTransactionDetail(transactionDetail);

        //set version Id
        VersionId versionId = new VersionId(FedExConstants.FEDEX_LOCS_SERVICE_ID, 5, 0, 0);
        request.setVersion(versionId);

        //set phone
        //request.setPhoneNumber(recepientAddrMap.get("PHONE"));
        //set address
        Address nearToAddress = createAddress(recepientAddrMap);
        request.setAddress(nearToAddress);

        GregorianCalendar gcal = new GregorianCalendar();
        request.setEffectiveDate(DateUtils.convert2XMLCalendar(gcal));
        //set criteria
        request.setLocationsSearchCriterion(LocationsSearchCriteriaType.ADDRESS);
        request.setMultipleMatchesAction(MultipleMatchesActionType.RETURN_ALL);
        LocationSortDetail locationSortDetail = new LocationSortDetail();
        locationSortDetail.setCriterion(LocationSortCriteriaType.DISTANCE);
        locationSortDetail.setOrder(LocationSortOrderType.LOWEST_TO_HIGHEST);
        request.setSortDetail(locationSortDetail);
        SearchLocationConstraints constraints = new SearchLocationConstraints();
        Distance radiusDistance = new Distance();
        radiusDistance.setUnits(DistanceUnits.MI);
        radiusDistance.setValue(new BigDecimal(10));
        constraints.setRadiusDistance(radiusDistance);

        CollectionUtils.addIgnoreNull(constraints.getResultsFilters(), LocationSearchFilterType.EXCLUDE_LOCATIONS_OUTSIDE_STATE_OR_PROVINCE);
        //JavaLangUtil.addListItems(constraints.getResultsFilters(), LocationSearchFilterType.EXCLUDE_LOCATIONS_OUTSIDE_STATE_OR_PROVINCE);
        //JavaLangUtil.addListItems(constraints.getSupportedRedirectToHoldServices(), SupportedRedirectToHoldServiceType.FEDEX_EXPRESS);
        //JavaLangUtil.addListItems(constraints.getRequiredLocationAttributes(), LocationAttributesType.ACCEPTS_CASH);

        //constraints.setResultsToSkip(BigInteger.ONE);
        //JavaLangUtil.addListItems(constraints.getLocationContentOptions(), LocationContentOptionType.HOLIDAYS);
        //JavaLangUtil.addListItems(constraints.getLocationTypesToInclude(), FedExLocationType.FEDEX_OFFICE);
        request.setConstraints(constraints);

        return request;
    }

    //
    public SearchLocationsReply queryLocations(Map<String, Object> recepientAddrMap) {
        // Initialize the service

        LocationsService service = new LocationsService();
        LocationsPortType port = service.getLocationsServicePort();
        BindingProvider bp = (BindingProvider) port;
        bp.getRequestContext().put(
                BindingProvider.ENDPOINT_ADDRESS_PROPERTY, FedExConstants.FEDEX_URL+FedExConstants.FEDEX_LOCS_SERVICE_ID);

        SearchLocationsRequest request = buildRequest(recepientAddrMap);

        // This is the call to the web service passing in a SearchLocationsRequest and returning a SearchLocationsReply
        SearchLocationsReply reply = port.searchLocations(request);
        //
        if (isResponseOk(reply.getHighestSeverity())) {
            printString(reply.getTotalResultsAvailable().toString(), "Total Results Available");
            printString(reply.getResultsReturned().toString(), "Results Returned");
            List<AddressToLocationRelationshipDetail> addressToLocationRelationship = reply.getAddressToLocationRelationships();
            for (int i = 0; i < addressToLocationRelationship.size(); i++) {
                printMatchedAddress(addressToLocationRelationship.get(i).getMatchedAddress());
                System.out.println();
                System.out.println();
                printDistanceAndLocationDetail(addressToLocationRelationship.get(i).getDistanceAndLocationDetails());
            }

        }

        printNotifications(reply.getNotifications());
        return reply;
    }

//    public static void main(String[] args) {
//        //
//        // Build a DropoffLocatorRequest object
//
//        try {
//            String rmaNo = "R1012A4790";
//            String sql = "select oa.*, area.area_abbr_name from RMA_DETAIL rd, org_address oa, area  "
//                    + " where rd.rma_line_sys_id='" + rmaNo + "' and oa.addr_sys_id=rd.shipto_sys_id  "
//                    + " and area.area_en_name=oa.country ";
//            DBBean db = DBBean.createInstance();
//            db.getConnection();
//            List<Map<String, Object>> rmaData = db.getQueryByNamedParam(sql, null);
//            db.closeConnection();
//            SearchFedExLocation loc = new SearchFedExLocation();
//            loc.queryLocations(rmaData.get(0));
//
//        } catch (Exception e) {
//            System.out.println(e.getMessage());
//        }
//    }

    private  void printMatchedAddress(Address matchAddress) {
        if (matchAddress != null) {
            System.out.println("Matched Address");
            List<String> streetLine = matchAddress.getStreetLines();
            if (streetLine != null) {
                for (int j = 0; j < streetLine.size(); j++) {
                    printString("", streetLine.get(j), " ");
                }
            }
            printString(matchAddress.getCity(), "City", " ");
            printString(matchAddress.getStateOrProvinceCode(), "State/Province", " ");
            printString(matchAddress.getPostalCode(), "Postal Code", " ");
            printString(matchAddress.getCountryCode(), "Country", " ");
        }
    }

    private  void printLocationContactAndAddress(LocationContactAndAddress locationContactAndAddress) {
        if (locationContactAndAddress != null) {
            Contact locationContact = locationContactAndAddress.getContact();
            if (locationContact != null) {
                System.out.println("Location Contact");
                printString(locationContact.getCompanyName(), "Company", "  ");
                printString(locationContact.getPersonName(), "Contact", "  ");
                printString(locationContact.getPhoneNumber(), "Phone Number", "  ");
                printString(locationContact.getPhoneExtension(), "Phone Ext", "  ");
            }
            Address locationAddress = locationContactAndAddress.getAddress();
            if (locationAddress != null) {
                System.out.println("Location Address");
                List<String> streetLine = locationAddress.getStreetLines();
                if (streetLine != null) {
                    for (int i = 0; i < streetLine.size(); i++) {
                        printString(streetLine.get(i), "Streetline", "  ");
                    }
                }
                printString(locationAddress.getCity(), "City", "  ");
                printString(locationAddress.getStateOrProvinceCode(), "State or Province", "  ");
                printString(locationAddress.getPostalCode(), "Postal Code", "  ");
                printString(locationAddress.getCountryCode(), "Country Code", "  ");
            }
        }
    }

//    private  void printLocationAttibutes(List<LocationAttributesType> locationAttributesType) {
//        if (locationAttributesType != null) {
//            System.out.println("Location Attributes");
//            for (int m = 0; m < locationAttributesType.size(); m++) {
//                printString(locationAttributesType.get(m).value(), "", " ");
//            }
//        }
//    }

    private  void printLocationDetail(LocationDetail locationDetail) {
        if (locationDetail != null) {
            printString(locationDetail.getLocationId(), "Location Id", "");
            printString(locationDetail.getStoreNumber().toString(), "Store Number", " ");
            printString(locationDetail.getLocationType().value(), "Location Type", " ");
            printString(locationDetail.getGeographicCoordinates(), "Geographic Coordinates", " ");
            printLocationContactAndAddress(locationDetail.getLocationContactAndAddress());
            //printLocationAttibutes(locationDetail.getAttributes());
            //printCarrierDetails(locationDetail.getCarrierDetails());
            if (!locationDetail.getLocationType().equals(FedExLocationType.FEDEX_SELF_SERVICE_LOCATION)) {
                printLocationHours(locationDetail.getNormalHours(), "Location Normal Hours");
                printLocationHours(locationDetail.getHoursForEffectiveDate(), "Hours based on the Effective Date");
                printLocationHours(locationDetail.getExceptionalHours(), "Location Exceptional Hours");
            }
        }
    }

    private  void printLocationHours(List<LocationHours> locationHours, String description) {
        if (locationHours != null) {
            System.out.println(description);
            for (int i = 0; i < locationHours.size(); i++) {
                if (locationHours.get(i).getOperationalHours().equals(OperationalHoursType.OPEN_BY_HOURS)) {
                    printTimeRange(locationHours.get(i).getDayofWeek().toString(),
                            locationHours.get(i).getHours());
                } else {
                    printString(locationHours.get(i).getOperationalHours().toString(), locationHours.get(i).getDayofWeek().toString(), " ");
                }
            }
        }
    }

    private  void printTimeRange(String day, List<TimeRange> timeRange) {
        if (timeRange != null) {
            for (int i = 0; i < timeRange.size(); i++) {
                String open = timeRange.get(i).getBegins().toString();
                String close = timeRange.get(i).getEnds().toString();
                System.out.println(" " + day + ": " + open + "-" + close);
            }
        }
    }

//    private  void printCarrierDetails(List<CarrierDetail> carrierDetail) {
//        if (carrierDetail != null) {
//            for (int i = 0; i < carrierDetail.size(); i++) {
//                printString(carrierDetail.get(i).getCarrier().toString(), "Carrier Detail", "");
//                printLatestDropOffDetails(carrierDetail.get(i).getNormalLatestDropOffDetails(), "Normal Last DropOff");
//                System.out.println("Last DropOff based on Effective Date");
//                printLatestDropOffDetail(carrierDetail.get(i).getEffectiveLatestDropOffDetails());
//                printLatestDropOffDetails(carrierDetail.get(i).getExceptionalLatestDropOffDetails(), "Last Dropoff Exceptional");
//                printShippingHolidays(carrierDetail.get(i).getShippingHolidays());
//                System.out.println();
//            }
//        }
//    }

//    private  void printShippingHolidays(List<ShippingHoliday> shippingHoliday) {
//        if (shippingHoliday != null) {
//            System.out.println("Shipping Holidays");
//            for (int i = 0; i < shippingHoliday.size(); i++) {
//                printString(shippingHoliday.get(i).getHoliday().getName(), "Holiday Name", " ");
//                printString(shippingHoliday.get(i).getHoliday().getDate().toString(), "Date", " ");
//            }
//        }
//    }
//
//    private  void printLatestDropOffDetails(List<LatestDropOffDetail> latestDropOffDetails, String description) {
//        if (latestDropOffDetails != null) {
//            System.out.println(description);
//            for (int i = 0; i < latestDropOffDetails.size(); i++) {
//                printLatestDropOffDetail(latestDropOffDetails.get(i));
//            }
//        }
//    }

//    private  void printLatestDropOffDetail(LatestDropOffDetail latestDropOffDetail) {
//        printString(latestDropOffDetail.getTime().toString(), latestDropOffDetail.getDayOfWeek().toString(), " ");
//    }

    private  void printDistanceAndLocationDetail(List<DistanceAndLocationDetail> distanceAndLocationDetail) {
        if (distanceAndLocationDetail != null) {
            for (int i = 0; i < distanceAndLocationDetail.size(); i++) {
                printDistance(distanceAndLocationDetail.get(i).getDistance(), "Distance", "");
                printLocationDetail(distanceAndLocationDetail.get(i).getLocationDetail());
                System.out.println();
            }
        }
    }

    private  boolean isResponseOk(NotificationSeverityType notificationSeverityType) {
        if (notificationSeverityType == null) {
            return false;
        }
        return notificationSeverityType.equals(NotificationSeverityType.WARNING)
                || notificationSeverityType.equals(NotificationSeverityType.NOTE)
                || notificationSeverityType.equals(NotificationSeverityType.SUCCESS);
    }

    private ClientDetail createClientDetail(String accountNumber, String meterNumber) {
        ClientDetail clientDetail = new ClientDetail();
        clientDetail.setAccountNumber(accountNumber);
        clientDetail.setMeterNumber(meterNumber);
        return clientDetail;
    }

    private WebAuthenticationDetail createWebAuthenticationDetail(String key, String password) {

        WebAuthenticationDetail waDetail = new WebAuthenticationDetail();
        WebAuthenticationCredential waCredential = new WebAuthenticationCredential();
        waCredential.setKey(key);
        waCredential.setPassword(password);
        waDetail.setUserCredential(waCredential);
        return waDetail;
    }

    private  void printNotifications(List<Notification> notifications) {
        System.out.println("*************************************************************");
        System.out.println("Notifications:");
        if (notifications == null || notifications.isEmpty()) {
            System.out.println("  No notifications returned");
            return;
        }
        for (int i = 0; i < notifications.size(); i++) {
            Notification n = notifications.get(i);
            System.out.print("  Notification no. " + i + ": ");
            if (n == null) {
                System.out.println("null");
                continue;
            } else {
                System.out.println("");
            }
            NotificationSeverityType nst = n.getSeverity();

            System.out.println("    Severity: " + (nst == null ? "null" : nst.value()));
            System.out.println("    Code: " + n.getCode());
            System.out.println("    Message: " + n.getMessage());
            System.out.println("    Source: " + n.getSource());
        }
    }

    private  void printString(String value, String description, String space) {
        if (value != null) {
            System.out.println(space + description + ": " + value);
        }
    }

    private  void printString(String value, String description) {
        printString(value, description, "");
    }

    private  void printDistance(Distance distance, String description, String space) {
        if (distance != null) {
            DecimalFormat decimalFormat = new DecimalFormat("#.##");
            String units = distance.getUnits().toString();
            String value = decimalFormat.format(distance.getValue().doubleValue());
            distance.getValue().doubleValue();
            System.out.println(space + description + ": " + value + " " + units);
        }
    }

     

}
