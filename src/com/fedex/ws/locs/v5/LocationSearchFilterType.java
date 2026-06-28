
package com.fedex.ws.locs.v5;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for LocationSearchFilterType.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="LocationSearchFilterType">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="EXCLUDE_LOCATIONS_OUTSIDE_COUNTRY"/>
 *     &lt;enumeration value="EXCLUDE_LOCATIONS_OUTSIDE_STATE_OR_PROVINCE"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "LocationSearchFilterType")
@XmlEnum
public enum LocationSearchFilterType {

    EXCLUDE_LOCATIONS_OUTSIDE_COUNTRY,
    EXCLUDE_LOCATIONS_OUTSIDE_STATE_OR_PROVINCE;

    public String value() {
        return name();
    }

    public static LocationSearchFilterType fromValue(String v) {
        return valueOf(v);
    }

}
