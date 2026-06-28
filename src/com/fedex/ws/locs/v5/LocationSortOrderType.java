
package com.fedex.ws.locs.v5;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for LocationSortOrderType.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="LocationSortOrderType">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="HIGHEST_TO_LOWEST"/>
 *     &lt;enumeration value="LOWEST_TO_HIGHEST"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "LocationSortOrderType")
@XmlEnum
public enum LocationSortOrderType {

    HIGHEST_TO_LOWEST,
    LOWEST_TO_HIGHEST;

    public String value() {
        return name();
    }

    public static LocationSortOrderType fromValue(String v) {
        return valueOf(v);
    }

}
