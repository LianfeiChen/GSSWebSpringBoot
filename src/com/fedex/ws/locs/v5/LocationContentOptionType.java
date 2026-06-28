
package com.fedex.ws.locs.v5;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for LocationContentOptionType.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="LocationContentOptionType">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="HOLIDAYS"/>
 *     &lt;enumeration value="LOCATION_DROPOFF_TIMES"/>
 *     &lt;enumeration value="MAP_URL"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "LocationContentOptionType")
@XmlEnum
public enum LocationContentOptionType {

    HOLIDAYS,
    LOCATION_DROPOFF_TIMES,
    MAP_URL;

    public String value() {
        return name();
    }

    public static LocationContentOptionType fromValue(String v) {
        return valueOf(v);
    }

}
