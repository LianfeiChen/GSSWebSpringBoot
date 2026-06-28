
package com.fedex.ws.locs.v5;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * Specifies the details about the countries supported by this location.
 * 
 * <p>Java class for ClearanceLocationDetail complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="ClearanceLocationDetail">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="ServicesSupported" type="{http://fedex.com/ws/locs/v5}ServiceType" maxOccurs="unbounded" minOccurs="0"/>
 *         &lt;element name="ConsolidationType" type="{http://fedex.com/ws/locs/v5}ConsolidationType" minOccurs="0"/>
 *         &lt;element name="ClearanceLocationType" type="{http://fedex.com/ws/locs/v5}DistributionClearanceType" minOccurs="0"/>
 *         &lt;element name="SpecialServicesSupported" type="{http://fedex.com/ws/locs/v5}PackageSpecialServiceType" maxOccurs="unbounded" minOccurs="0"/>
 *         &lt;element name="ClearanceCountries" type="{http://fedex.com/ws/locs/v5}ClearanceCountryDetail" maxOccurs="unbounded" minOccurs="0"/>
 *         &lt;element name="ClearanceRoutingCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ClearanceLocationDetail", propOrder = {
    "servicesSupported",
    "consolidationType",
    "clearanceLocationType",
    "specialServicesSupported",
    "clearanceCountries",
    "clearanceRoutingCode"
})
public class ClearanceLocationDetail {

    @XmlElement(name = "ServicesSupported")
    protected List<ServiceType> servicesSupported;
    @XmlElement(name = "ConsolidationType")
    protected ConsolidationType consolidationType;
    @XmlElement(name = "ClearanceLocationType")
    protected DistributionClearanceType clearanceLocationType;
    @XmlElement(name = "SpecialServicesSupported")
    protected List<PackageSpecialServiceType> specialServicesSupported;
    @XmlElement(name = "ClearanceCountries")
    protected List<ClearanceCountryDetail> clearanceCountries;
    @XmlElement(name = "ClearanceRoutingCode")
    protected String clearanceRoutingCode;

    /**
     * Gets the value of the servicesSupported property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the servicesSupported property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getServicesSupported().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ServiceType }
     * 
     * 
     */
    public List<ServiceType> getServicesSupported() {
        if (servicesSupported == null) {
            servicesSupported = new ArrayList<ServiceType>();
        }
        return this.servicesSupported;
    }

    /**
     * Gets the value of the consolidationType property.
     * 
     * @return
     *     possible object is
     *     {@link ConsolidationType }
     *     
     */
    public ConsolidationType getConsolidationType() {
        return consolidationType;
    }

    /**
     * Sets the value of the consolidationType property.
     * 
     * @param value
     *     allowed object is
     *     {@link ConsolidationType }
     *     
     */
    public void setConsolidationType(ConsolidationType value) {
        this.consolidationType = value;
    }

    /**
     * Gets the value of the clearanceLocationType property.
     * 
     * @return
     *     possible object is
     *     {@link DistributionClearanceType }
     *     
     */
    public DistributionClearanceType getClearanceLocationType() {
        return clearanceLocationType;
    }

    /**
     * Sets the value of the clearanceLocationType property.
     * 
     * @param value
     *     allowed object is
     *     {@link DistributionClearanceType }
     *     
     */
    public void setClearanceLocationType(DistributionClearanceType value) {
        this.clearanceLocationType = value;
    }

    /**
     * Gets the value of the specialServicesSupported property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the specialServicesSupported property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getSpecialServicesSupported().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link PackageSpecialServiceType }
     * 
     * 
     */
    public List<PackageSpecialServiceType> getSpecialServicesSupported() {
        if (specialServicesSupported == null) {
            specialServicesSupported = new ArrayList<PackageSpecialServiceType>();
        }
        return this.specialServicesSupported;
    }

    /**
     * Gets the value of the clearanceCountries property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the clearanceCountries property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getClearanceCountries().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ClearanceCountryDetail }
     * 
     * 
     */
    public List<ClearanceCountryDetail> getClearanceCountries() {
        if (clearanceCountries == null) {
            clearanceCountries = new ArrayList<ClearanceCountryDetail>();
        }
        return this.clearanceCountries;
    }

    /**
     * Gets the value of the clearanceRoutingCode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getClearanceRoutingCode() {
        return clearanceRoutingCode;
    }

    /**
     * Sets the value of the clearanceRoutingCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setClearanceRoutingCode(String value) {
        this.clearanceRoutingCode = value;
    }

}
