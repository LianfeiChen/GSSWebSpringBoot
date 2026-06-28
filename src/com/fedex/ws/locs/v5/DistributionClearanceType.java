
package com.fedex.ws.locs.v5;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for DistributionClearanceType.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="DistributionClearanceType">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="DESTINATION_COUNTRY_CLEARANCE"/>
 *     &lt;enumeration value="SINGLE_POINT_OF_CLEARANCE"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "DistributionClearanceType")
@XmlEnum
public enum DistributionClearanceType {

    DESTINATION_COUNTRY_CLEARANCE,
    SINGLE_POINT_OF_CLEARANCE;

    public String value() {
        return name();
    }

    public static DistributionClearanceType fromValue(String v) {
        return valueOf(v);
    }

}
