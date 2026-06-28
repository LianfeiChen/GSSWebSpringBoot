
package com.fedex.ws.cnty.v5;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ShipmentSpecialServiceType.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="ShipmentSpecialServiceType">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="BLIND_SHIPMENT"/>
 *     &lt;enumeration value="BROKER_SELECT_OPTION"/>
 *     &lt;enumeration value="CALL_BEFORE_DELIVERY"/>
 *     &lt;enumeration value="COD"/>
 *     &lt;enumeration value="COD_REMITTANCE"/>
 *     &lt;enumeration value="CUSTOM_DELIVERY_WINDOW"/>
 *     &lt;enumeration value="CUT_FLOWERS"/>
 *     &lt;enumeration value="DANGEROUS_GOODS"/>
 *     &lt;enumeration value="DELIVERY_ON_INVOICE_ACCEPTANCE"/>
 *     &lt;enumeration value="DETENTION"/>
 *     &lt;enumeration value="DO_NOT_BREAK_DOWN_PALLETS"/>
 *     &lt;enumeration value="DO_NOT_STACK_PALLETS"/>
 *     &lt;enumeration value="DRY_ICE"/>
 *     &lt;enumeration value="EAST_COAST_SPECIAL"/>
 *     &lt;enumeration value="ELECTRONIC_TRADE_DOCUMENTS"/>
 *     &lt;enumeration value="EVENT_NOTIFICATION"/>
 *     &lt;enumeration value="EXCLUSIVE_USE"/>
 *     &lt;enumeration value="EXHIBITION_DELIVERY"/>
 *     &lt;enumeration value="EXHIBITION_PICKUP"/>
 *     &lt;enumeration value="EXPEDITED_ALTERNATE_DELIVERY_ROUTE"/>
 *     &lt;enumeration value="EXPEDITED_ONE_DAY_EARLIER"/>
 *     &lt;enumeration value="EXPEDITED_SERVICE_MONITORING_AND_DELIVERY"/>
 *     &lt;enumeration value="EXPEDITED_STANDARD_DAY_EARLY_DELIVERY"/>
 *     &lt;enumeration value="EXTRA_LABOR"/>
 *     &lt;enumeration value="EXTREME_LENGTH"/>
 *     &lt;enumeration value="FEDEX_ONE_RATE"/>
 *     &lt;enumeration value="FLATBED_TRAILER"/>
 *     &lt;enumeration value="FOOD"/>
 *     &lt;enumeration value="FREIGHT_GUARANTEE"/>
 *     &lt;enumeration value="FREIGHT_TO_COLLECT"/>
 *     &lt;enumeration value="FUTURE_DAY_SHIPMENT"/>
 *     &lt;enumeration value="HOLD_AT_LOCATION"/>
 *     &lt;enumeration value="HOLIDAY_DELIVERY"/>
 *     &lt;enumeration value="HOLIDAY_GUARANTEE"/>
 *     &lt;enumeration value="HOME_DELIVERY_PREMIUM"/>
 *     &lt;enumeration value="INSIDE_DELIVERY"/>
 *     &lt;enumeration value="INSIDE_PICKUP"/>
 *     &lt;enumeration value="INTERNATIONAL_CONTROLLED_EXPORT_SERVICE"/>
 *     &lt;enumeration value="INTERNATIONAL_MAIL_SERVICE"/>
 *     &lt;enumeration value="INTERNATIONAL_TRAFFIC_IN_ARMS_REGULATIONS"/>
 *     &lt;enumeration value="LIFTGATE_DELIVERY"/>
 *     &lt;enumeration value="LIFTGATE_PICKUP"/>
 *     &lt;enumeration value="LIMITED_ACCESS_DELIVERY"/>
 *     &lt;enumeration value="LIMITED_ACCESS_PICKUP"/>
 *     &lt;enumeration value="MARKING_OR_TAGGING"/>
 *     &lt;enumeration value="NON_BUSINESS_TIME"/>
 *     &lt;enumeration value="PALLETS_PROVIDED"/>
 *     &lt;enumeration value="PALLET_SHRINKWRAP"/>
 *     &lt;enumeration value="PALLET_WEIGHT_ALLOWANCE"/>
 *     &lt;enumeration value="PENDING_COMPLETE"/>
 *     &lt;enumeration value="PENDING_SHIPMENT"/>
 *     &lt;enumeration value="PERMIT"/>
 *     &lt;enumeration value="PHARMACY_DELIVERY"/>
 *     &lt;enumeration value="POISON"/>
 *     &lt;enumeration value="PORT_DELIVERY"/>
 *     &lt;enumeration value="PORT_PICKUP"/>
 *     &lt;enumeration value="PRE_DELIVERY_NOTIFICATION"/>
 *     &lt;enumeration value="PRE_EIG_PROCESSING"/>
 *     &lt;enumeration value="PRE_MULTIPLIER_PROCESSING"/>
 *     &lt;enumeration value="PROTECTION_FROM_FREEZING"/>
 *     &lt;enumeration value="REGIONAL_MALL_DELIVERY"/>
 *     &lt;enumeration value="REGIONAL_MALL_PICKUP"/>
 *     &lt;enumeration value="RETURNS_CLEARANCE"/>
 *     &lt;enumeration value="RETURNS_CLEARANCE_SPECIAL_ROUTING_REQUIRED"/>
 *     &lt;enumeration value="RETURN_SHIPMENT"/>
 *     &lt;enumeration value="SATURDAY_DELIVERY"/>
 *     &lt;enumeration value="SATURDAY_PICKUP"/>
 *     &lt;enumeration value="SHIPMENT_ASSEMBLY"/>
 *     &lt;enumeration value="SORT_AND_SEGREGATE"/>
 *     &lt;enumeration value="SPECIAL_DELIVERY"/>
 *     &lt;enumeration value="SPECIAL_EQUIPMENT"/>
 *     &lt;enumeration value="STORAGE"/>
 *     &lt;enumeration value="SUNDAY_DELIVERY"/>
 *     &lt;enumeration value="THIRD_PARTY_CONSIGNEE"/>
 *     &lt;enumeration value="TOP_LOAD"/>
 *     &lt;enumeration value="USPS_DELIVERY"/>
 *     &lt;enumeration value="USPS_PICKUP"/>
 *     &lt;enumeration value="WEIGHING"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "ShipmentSpecialServiceType")
@XmlEnum
public enum ShipmentSpecialServiceType {

    BLIND_SHIPMENT,
    BROKER_SELECT_OPTION,
    CALL_BEFORE_DELIVERY,
    COD,
    COD_REMITTANCE,
    CUSTOM_DELIVERY_WINDOW,
    CUT_FLOWERS,
    DANGEROUS_GOODS,
    DELIVERY_ON_INVOICE_ACCEPTANCE,
    DETENTION,
    DO_NOT_BREAK_DOWN_PALLETS,
    DO_NOT_STACK_PALLETS,
    DRY_ICE,
    EAST_COAST_SPECIAL,
    ELECTRONIC_TRADE_DOCUMENTS,
    EVENT_NOTIFICATION,
    EXCLUSIVE_USE,
    EXHIBITION_DELIVERY,
    EXHIBITION_PICKUP,
    EXPEDITED_ALTERNATE_DELIVERY_ROUTE,
    EXPEDITED_ONE_DAY_EARLIER,
    EXPEDITED_SERVICE_MONITORING_AND_DELIVERY,
    EXPEDITED_STANDARD_DAY_EARLY_DELIVERY,
    EXTRA_LABOR,
    EXTREME_LENGTH,
    FEDEX_ONE_RATE,
    FLATBED_TRAILER,
    FOOD,
    FREIGHT_GUARANTEE,
    FREIGHT_TO_COLLECT,
    FUTURE_DAY_SHIPMENT,
    HOLD_AT_LOCATION,
    HOLIDAY_DELIVERY,
    HOLIDAY_GUARANTEE,
    HOME_DELIVERY_PREMIUM,
    INSIDE_DELIVERY,
    INSIDE_PICKUP,
    INTERNATIONAL_CONTROLLED_EXPORT_SERVICE,
    INTERNATIONAL_MAIL_SERVICE,
    INTERNATIONAL_TRAFFIC_IN_ARMS_REGULATIONS,
    LIFTGATE_DELIVERY,
    LIFTGATE_PICKUP,
    LIMITED_ACCESS_DELIVERY,
    LIMITED_ACCESS_PICKUP,
    MARKING_OR_TAGGING,
    NON_BUSINESS_TIME,
    PALLETS_PROVIDED,
    PALLET_SHRINKWRAP,
    PALLET_WEIGHT_ALLOWANCE,
    PENDING_COMPLETE,
    PENDING_SHIPMENT,
    PERMIT,
    PHARMACY_DELIVERY,
    POISON,
    PORT_DELIVERY,
    PORT_PICKUP,
    PRE_DELIVERY_NOTIFICATION,
    PRE_EIG_PROCESSING,
    PRE_MULTIPLIER_PROCESSING,
    PROTECTION_FROM_FREEZING,
    REGIONAL_MALL_DELIVERY,
    REGIONAL_MALL_PICKUP,
    RETURNS_CLEARANCE,
    RETURNS_CLEARANCE_SPECIAL_ROUTING_REQUIRED,
    RETURN_SHIPMENT,
    SATURDAY_DELIVERY,
    SATURDAY_PICKUP,
    SHIPMENT_ASSEMBLY,
    SORT_AND_SEGREGATE,
    SPECIAL_DELIVERY,
    SPECIAL_EQUIPMENT,
    STORAGE,
    SUNDAY_DELIVERY,
    THIRD_PARTY_CONSIGNEE,
    TOP_LOAD,
    USPS_DELIVERY,
    USPS_PICKUP,
    WEIGHING;

    public String value() {
        return name();
    }

    public static ShipmentSpecialServiceType fromValue(String v) {
        return valueOf(v);
    }

}
