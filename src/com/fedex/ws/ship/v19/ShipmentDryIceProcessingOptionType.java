
package com.fedex.ws.ship.v19;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ShipmentDryIceProcessingOptionType.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="ShipmentDryIceProcessingOptionType">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="SHIPMENT_LEVEL_DRY_ICE_ONLY"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "ShipmentDryIceProcessingOptionType")
@XmlEnum
public enum ShipmentDryIceProcessingOptionType {

    SHIPMENT_LEVEL_DRY_ICE_ONLY;

    public String value() {
        return name();
    }

    public static ShipmentDryIceProcessingOptionType fromValue(String v) {
        return valueOf(v);
    }

}
