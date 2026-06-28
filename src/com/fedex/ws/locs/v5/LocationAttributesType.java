
package com.fedex.ws.locs.v5;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for LocationAttributesType.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="LocationAttributesType">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="ACCEPTS_CASH"/>
 *     &lt;enumeration value="ALREADY_OPEN"/>
 *     &lt;enumeration value="CLEARANCE_SERVICES"/>
 *     &lt;enumeration value="COPY_AND_PRINT_SERVICES"/>
 *     &lt;enumeration value="DANGEROUS_GOODS_SERVICES"/>
 *     &lt;enumeration value="DIRECT_MAIL_SERVICES"/>
 *     &lt;enumeration value="DOMESTIC_SHIPPING_SERVICES"/>
 *     &lt;enumeration value="DROP_BOX"/>
 *     &lt;enumeration value="EXPRESS_FREIGHT_DROPOFFS"/>
 *     &lt;enumeration value="EXPRESS_PARCEL_DROPOFFS"/>
 *     &lt;enumeration value="FEDEX_FREIGHT_DROPOFFS"/>
 *     &lt;enumeration value="GROUND_DROPOFFS"/>
 *     &lt;enumeration value="GROUND_HOME_DELIVERY_DROPOFFS"/>
 *     &lt;enumeration value="INTERNATIONAL_SHIPPING_SERVICES"/>
 *     &lt;enumeration value="LOCATION_IS_IN_AIRPORT"/>
 *     &lt;enumeration value="NOTARY_SERVICES"/>
 *     &lt;enumeration value="OBSERVES_DAY_LIGHT_SAVING_TIMES"/>
 *     &lt;enumeration value="OPEN_TWENTY_FOUR_HOURS"/>
 *     &lt;enumeration value="PACKAGING_SUPPLIES"/>
 *     &lt;enumeration value="PACK_AND_SHIP"/>
 *     &lt;enumeration value="PASSPORT_PHOTO_SERVICES"/>
 *     &lt;enumeration value="RETURNS_SERVICES"/>
 *     &lt;enumeration value="SAME_DAY_CITY_DROPOFFS"/>
 *     &lt;enumeration value="SAME_DAY_DROPOFFS"/>
 *     &lt;enumeration value="SATURDAY_DROPOFFS"/>
 *     &lt;enumeration value="SATURDAY_EXPRESS_HOLD_AT_LOCATION"/>
 *     &lt;enumeration value="SHIP_AND_GET"/>
 *     &lt;enumeration value="SIGNS_AND_BANNERS_SERVICE"/>
 *     &lt;enumeration value="SONY_PICTURE_STATION"/>
 *     &lt;enumeration value="VIDEO_CONFERENCING"/>
 *     &lt;enumeration value="WEEKDAY_EXPRESS_HOLD_AT_LOCATION"/>
 *     &lt;enumeration value="WEEKDAY_GROUND_HOLD_AT_LOCATION"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "LocationAttributesType")
@XmlEnum
public enum LocationAttributesType {

    ACCEPTS_CASH,
    ALREADY_OPEN,
    CLEARANCE_SERVICES,
    COPY_AND_PRINT_SERVICES,
    DANGEROUS_GOODS_SERVICES,
    DIRECT_MAIL_SERVICES,
    DOMESTIC_SHIPPING_SERVICES,
    DROP_BOX,
    EXPRESS_FREIGHT_DROPOFFS,
    EXPRESS_PARCEL_DROPOFFS,
    FEDEX_FREIGHT_DROPOFFS,
    GROUND_DROPOFFS,
    GROUND_HOME_DELIVERY_DROPOFFS,
    INTERNATIONAL_SHIPPING_SERVICES,
    LOCATION_IS_IN_AIRPORT,
    NOTARY_SERVICES,
    OBSERVES_DAY_LIGHT_SAVING_TIMES,
    OPEN_TWENTY_FOUR_HOURS,
    PACKAGING_SUPPLIES,
    PACK_AND_SHIP,
    PASSPORT_PHOTO_SERVICES,
    RETURNS_SERVICES,
    SAME_DAY_CITY_DROPOFFS,
    SAME_DAY_DROPOFFS,
    SATURDAY_DROPOFFS,
    SATURDAY_EXPRESS_HOLD_AT_LOCATION,
    SHIP_AND_GET,
    SIGNS_AND_BANNERS_SERVICE,
    SONY_PICTURE_STATION,
    VIDEO_CONFERENCING,
    WEEKDAY_EXPRESS_HOLD_AT_LOCATION,
    WEEKDAY_GROUND_HOLD_AT_LOCATION;

    public String value() {
        return name();
    }

    public static LocationAttributesType fromValue(String v) {
        return valueOf(v);
    }

}
