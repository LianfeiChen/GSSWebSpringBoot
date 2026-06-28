
package com.fedex.ws.locs.v5;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ConsolidationType.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="ConsolidationType">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="INTERNATIONAL_DISTRIBUTION_FREIGHT"/>
 *     &lt;enumeration value="INTERNATIONAL_ECONOMY_DISTRIBUTION"/>
 *     &lt;enumeration value="INTERNATIONAL_GROUND_DIRECT_DISTRIBUTION"/>
 *     &lt;enumeration value="INTERNATIONAL_GROUND_DISTRIBUTION"/>
 *     &lt;enumeration value="INTERNATIONAL_PRIORITY_DISTRIBUTION"/>
 *     &lt;enumeration value="TRANSBORDER_DISTRIBUTION"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "ConsolidationType")
@XmlEnum
public enum ConsolidationType {

    INTERNATIONAL_DISTRIBUTION_FREIGHT,
    INTERNATIONAL_ECONOMY_DISTRIBUTION,
    INTERNATIONAL_GROUND_DIRECT_DISTRIBUTION,
    INTERNATIONAL_GROUND_DISTRIBUTION,
    INTERNATIONAL_PRIORITY_DISTRIBUTION,
    TRANSBORDER_DISTRIBUTION;

    public String value() {
        return name();
    }

    public static ConsolidationType fromValue(String v) {
        return valueOf(v);
    }

}
