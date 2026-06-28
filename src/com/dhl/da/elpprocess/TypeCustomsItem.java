
package com.dhl.da.elpprocess;

import java.math.BigDecimal;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for TypeCustomsItem complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="TypeCustomsItem">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;attribute name="CntnDsc" type="{http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider}_x0040_CntnDsc" />
 *       &lt;attribute name="PtNo" type="{http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider}_x0040_PtNo" />
 *       &lt;attribute name="CurCd" type="{http://www.dhl.com/DA/ElpProcess}TypeCode3" />
 *       &lt;attribute name="COfManCd" type="{http://www.dhl.com/DA/ElpProcess}TypeCode2" />
 *       &lt;attribute name="CntnVal" type="{http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider}_x0040_CntnVal" />
 *       &lt;attribute name="CntnQnt" type="{http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider}_x0040_CntnQnt" />
 *       &lt;attribute name="CntnNetWgt" type="{http://www.dhl.com/DA/ElpProcess}TypeWeight" />
 *       &lt;attribute name="CmdtCd" type="{http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider}_x0040_CmdtCd" />
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "TypeCustomsItem")
public class TypeCustomsItem {

    @XmlAttribute(name = "CntnDsc")
    protected String cntnDsc;
    @XmlAttribute(name = "PtNo")
    protected String ptNo;
    @XmlAttribute(name = "CurCd")
    protected String curCd;
    @XmlAttribute(name = "COfManCd")
    protected String cOfManCd;
    @XmlAttribute(name = "CntnVal")
    protected BigDecimal cntnVal;
    @XmlAttribute(name = "CntnQnt")
    protected BigDecimal cntnQnt;
    @XmlAttribute(name = "CntnNetWgt")
    protected BigDecimal cntnNetWgt;
    @XmlAttribute(name = "CmdtCd")
    protected String cmdtCd;

    /**
     * Gets the value of the cntnDsc property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCntnDsc() {
        return cntnDsc;
    }

    /**
     * Sets the value of the cntnDsc property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCntnDsc(String value) {
        this.cntnDsc = value;
    }

    /**
     * Gets the value of the ptNo property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPtNo() {
        return ptNo;
    }

    /**
     * Sets the value of the ptNo property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPtNo(String value) {
        this.ptNo = value;
    }

    /**
     * Gets the value of the curCd property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCurCd() {
        return curCd;
    }

    /**
     * Sets the value of the curCd property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCurCd(String value) {
        this.curCd = value;
    }

    /**
     * Gets the value of the cOfManCd property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCOfManCd() {
        return cOfManCd;
    }

    /**
     * Sets the value of the cOfManCd property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCOfManCd(String value) {
        this.cOfManCd = value;
    }

    /**
     * Gets the value of the cntnVal property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getCntnVal() {
        return cntnVal;
    }

    /**
     * Sets the value of the cntnVal property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setCntnVal(BigDecimal value) {
        this.cntnVal = value;
    }

    /**
     * Gets the value of the cntnQnt property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getCntnQnt() {
        return cntnQnt;
    }

    /**
     * Sets the value of the cntnQnt property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setCntnQnt(BigDecimal value) {
        this.cntnQnt = value;
    }

    /**
     * Gets the value of the cntnNetWgt property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getCntnNetWgt() {
        return cntnNetWgt;
    }

    /**
     * Sets the value of the cntnNetWgt property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setCntnNetWgt(BigDecimal value) {
        this.cntnNetWgt = value;
    }

    /**
     * Gets the value of the cmdtCd property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCmdtCd() {
        return cmdtCd;
    }

    /**
     * Sets the value of the cmdtCd property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCmdtCd(String value) {
        this.cmdtCd = value;
    }

}
