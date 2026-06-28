
package com.fedex.ws.locs.v5;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for LocationsSearchCriteriaType.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="LocationsSearchCriteriaType">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="ADDRESS"/>
 *     &lt;enumeration value="GEOGRAPHIC_COORDINATES"/>
 *     &lt;enumeration value="PHONE_NUMBER"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "LocationsSearchCriteriaType")
@XmlEnum
public enum LocationsSearchCriteriaType {

    ADDRESS,
    GEOGRAPHIC_COORDINATES,
    PHONE_NUMBER;

    public String value() {
        return name();
    }

    public static LocationsSearchCriteriaType fromValue(String v) {
        return valueOf(v);
    }

}
