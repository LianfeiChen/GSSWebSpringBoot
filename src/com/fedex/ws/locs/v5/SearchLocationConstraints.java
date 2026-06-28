
package com.fedex.ws.locs.v5;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;


/**
 * Specifies additional constraints on the attributes of the locations being searched.
 * 
 * <p>Java class for SearchLocationConstraints complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="SearchLocationConstraints">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="RadiusDistance" type="{http://fedex.com/ws/locs/v5}Distance" minOccurs="0"/>
 *         &lt;element name="ExpressDropOffTimeNeeded" type="{http://www.w3.org/2001/XMLSchema}time" minOccurs="0"/>
 *         &lt;element name="ResultsFilters" type="{http://fedex.com/ws/locs/v5}LocationSearchFilterType" maxOccurs="unbounded" minOccurs="0"/>
 *         &lt;element name="SupportedRedirectToHoldServices" type="{http://fedex.com/ws/locs/v5}SupportedRedirectToHoldServiceType" maxOccurs="unbounded" minOccurs="0"/>
 *         &lt;element name="RequiredLocationAttributes" type="{http://fedex.com/ws/locs/v5}LocationAttributesType" maxOccurs="unbounded" minOccurs="0"/>
 *         &lt;element name="ResultsToSkip" type="{http://www.w3.org/2001/XMLSchema}nonNegativeInteger" minOccurs="0"/>
 *         &lt;element name="ResultsRequested" type="{http://www.w3.org/2001/XMLSchema}nonNegativeInteger" minOccurs="0"/>
 *         &lt;element name="LocationContentOptions" type="{http://fedex.com/ws/locs/v5}LocationContentOptionType" maxOccurs="unbounded" minOccurs="0"/>
 *         &lt;element name="LocationTypesToInclude" type="{http://fedex.com/ws/locs/v5}FedExLocationType" maxOccurs="unbounded" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "SearchLocationConstraints", propOrder = {
    "radiusDistance",
    "expressDropOffTimeNeeded",
    "resultsFilters",
    "supportedRedirectToHoldServices",
    "requiredLocationAttributes",
    "resultsToSkip",
    "resultsRequested",
    "locationContentOptions",
    "locationTypesToInclude"
})
public class SearchLocationConstraints {

    @XmlElement(name = "RadiusDistance")
    protected Distance radiusDistance;
    @XmlElement(name = "ExpressDropOffTimeNeeded")
    @XmlSchemaType(name = "time")
    protected XMLGregorianCalendar expressDropOffTimeNeeded;
    @XmlElement(name = "ResultsFilters")
    protected List<LocationSearchFilterType> resultsFilters;
    @XmlElement(name = "SupportedRedirectToHoldServices")
    protected List<SupportedRedirectToHoldServiceType> supportedRedirectToHoldServices;
    @XmlElement(name = "RequiredLocationAttributes")
    protected List<LocationAttributesType> requiredLocationAttributes;
    @XmlElement(name = "ResultsToSkip")
    @XmlSchemaType(name = "nonNegativeInteger")
    protected BigInteger resultsToSkip;
    @XmlElement(name = "ResultsRequested")
    @XmlSchemaType(name = "nonNegativeInteger")
    protected BigInteger resultsRequested;
    @XmlElement(name = "LocationContentOptions")
    protected List<LocationContentOptionType> locationContentOptions;
    @XmlElement(name = "LocationTypesToInclude")
    protected List<FedExLocationType> locationTypesToInclude;

    /**
     * Gets the value of the radiusDistance property.
     * 
     * @return
     *     possible object is
     *     {@link Distance }
     *     
     */
    public Distance getRadiusDistance() {
        return radiusDistance;
    }

    /**
     * Sets the value of the radiusDistance property.
     * 
     * @param value
     *     allowed object is
     *     {@link Distance }
     *     
     */
    public void setRadiusDistance(Distance value) {
        this.radiusDistance = value;
    }

    /**
     * Gets the value of the expressDropOffTimeNeeded property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getExpressDropOffTimeNeeded() {
        return expressDropOffTimeNeeded;
    }

    /**
     * Sets the value of the expressDropOffTimeNeeded property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setExpressDropOffTimeNeeded(XMLGregorianCalendar value) {
        this.expressDropOffTimeNeeded = value;
    }

    /**
     * Gets the value of the resultsFilters property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the resultsFilters property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getResultsFilters().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link LocationSearchFilterType }
     * 
     * 
     */
    public List<LocationSearchFilterType> getResultsFilters() {
        if (resultsFilters == null) {
            resultsFilters = new ArrayList<LocationSearchFilterType>();
        }
        return this.resultsFilters;
    }

    /**
     * Gets the value of the supportedRedirectToHoldServices property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the supportedRedirectToHoldServices property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getSupportedRedirectToHoldServices().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link SupportedRedirectToHoldServiceType }
     * 
     * 
     */
    public List<SupportedRedirectToHoldServiceType> getSupportedRedirectToHoldServices() {
        if (supportedRedirectToHoldServices == null) {
            supportedRedirectToHoldServices = new ArrayList<SupportedRedirectToHoldServiceType>();
        }
        return this.supportedRedirectToHoldServices;
    }

    /**
     * Gets the value of the requiredLocationAttributes property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the requiredLocationAttributes property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getRequiredLocationAttributes().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link LocationAttributesType }
     * 
     * 
     */
    public List<LocationAttributesType> getRequiredLocationAttributes() {
        if (requiredLocationAttributes == null) {
            requiredLocationAttributes = new ArrayList<LocationAttributesType>();
        }
        return this.requiredLocationAttributes;
    }

    /**
     * Gets the value of the resultsToSkip property.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getResultsToSkip() {
        return resultsToSkip;
    }

    /**
     * Sets the value of the resultsToSkip property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setResultsToSkip(BigInteger value) {
        this.resultsToSkip = value;
    }

    /**
     * Gets the value of the resultsRequested property.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getResultsRequested() {
        return resultsRequested;
    }

    /**
     * Sets the value of the resultsRequested property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setResultsRequested(BigInteger value) {
        this.resultsRequested = value;
    }

    /**
     * Gets the value of the locationContentOptions property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the locationContentOptions property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getLocationContentOptions().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link LocationContentOptionType }
     * 
     * 
     */
    public List<LocationContentOptionType> getLocationContentOptions() {
        if (locationContentOptions == null) {
            locationContentOptions = new ArrayList<LocationContentOptionType>();
        }
        return this.locationContentOptions;
    }

    /**
     * Gets the value of the locationTypesToInclude property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the locationTypesToInclude property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getLocationTypesToInclude().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link FedExLocationType }
     * 
     * 
     */
    public List<FedExLocationType> getLocationTypesToInclude() {
        if (locationTypesToInclude == null) {
            locationTypesToInclude = new ArrayList<FedExLocationType>();
        }
        return this.locationTypesToInclude;
    }

}
