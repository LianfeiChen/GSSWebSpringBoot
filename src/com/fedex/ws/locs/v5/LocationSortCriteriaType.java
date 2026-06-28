
package com.fedex.ws.locs.v5;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for LocationSortCriteriaType.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="LocationSortCriteriaType">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="DISTANCE"/>
 *     &lt;enumeration value="LATEST_EXPRESS_DROPOFF_TIME"/>
 *     &lt;enumeration value="LATEST_GROUND_DROPOFF_TIME"/>
 *     &lt;enumeration value="LOCATION_TYPE"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "LocationSortCriteriaType")
@XmlEnum
public enum LocationSortCriteriaType {

    DISTANCE,
    LATEST_EXPRESS_DROPOFF_TIME,
    LATEST_GROUND_DROPOFF_TIME,
    LOCATION_TYPE;

    public String value() {
        return name();
    }

    public static LocationSortCriteriaType fromValue(String v) {
        return valueOf(v);
    }

}
