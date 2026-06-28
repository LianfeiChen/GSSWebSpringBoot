
package com.dhl.prg_dc.czcholsint080.eudcgframework.bookingelp.services.bookingelpprovider;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;
import com.dhl.da.elpprocess.TypeElpProcessResponse;


/**
 * <p>Java class for BookingElpEntryResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="BookingElpEntryResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element ref="{http://www.dhl.com/DHLExpressEurope/ELP/ElpProcessing.wsdl}ElpProcessResponse" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "BookingElpEntryResponse", propOrder = {
    "elpProcessResponse"
})
public class BookingElpEntryResponse {

    @XmlElement(name = "ElpProcessResponse", namespace = "http://www.dhl.com/DHLExpressEurope/ELP/ElpProcessing.wsdl")
    protected TypeElpProcessResponse elpProcessResponse;

    /**
     * Gets the value of the elpProcessResponse property.
     * 
     * @return
     *     possible object is
     *     {@link TypeElpProcessResponse }
     *     
     */
    public TypeElpProcessResponse getElpProcessResponse() {
        return elpProcessResponse;
    }

    /**
     * Sets the value of the elpProcessResponse property.
     * 
     * @param value
     *     allowed object is
     *     {@link TypeElpProcessResponse }
     *     
     */
    public void setElpProcessResponse(TypeElpProcessResponse value) {
        this.elpProcessResponse = value;
    }

}
