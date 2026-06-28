// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3)
// Source File Name:   RmaDetailVO.java

package com.mitac.pub.vo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class RmaDetailVO implements Serializable
{

    public RmaDetailVO()
    {
        quotationSysId = "";
        pmPartCategoryEnName = "";
        categorySysId = "";
        returnBy = "";
        issueBy = "";
        repairStatus = "";
        quotStatus = "";
        totalQuantity = "";
        styleClass = "";
        symptomDesc = "";
        type = "";
        customerCategory = "";
        lineNumber = "";
        customerName = "";
        com_part_id = "";
        com_part_name = "";
        legOneSendBy = "";
        country = "";
        addrl1 = "";
        addrl2 = "";
        district = "";
        city = "";
        postcode = "";
        state = "";
        province = "";
        county = "";
        cell_phone = "";
        fax = "";
        linkman = "";
        rma_line_sys_id = "";
        rma_batch_sys_id = "";
        customer_def_rma = "";
        model_sys_id = "";
        part_sys_id = "";
        customer_pn = "";
        customer_part_desc = "";
        serial_number = "";
        date_code = "";
        apply_iow = "";
        approve_iow = "";
        engineer_iow = "";
        warranty_exp_date = "";
        invoice = "";
        invoice_date = "";
        purchase_date = "";
        courier_id = "";
        freight_payment_type = "";
        remark = "";
        system_sn = "";
        req_type = "";
        appr_status = "";
        approve_date = "";
        appr_req_type = "";
        leg_one_num = "";
        leg_one_com = "";
        leg_one_begin_time = "";
        leg_one_end_time = "";
        leg_two_num = "";
        leg_two_com = "";
        leg_two_begin_time = "";
        leg_two_end_time = "";
        leg_thr_num = "";
        leg_thr_com = "";
        leg_thr_begin_time = "";
        leg_thr_end_time = "";
        return_times = "";
        dealer_name = "";
        iqc_condition = "";
        damage_type = "";
        receiving_remark = "";
        rma_status = "";
        customer_sn = "";
        customer_model = "";
        billto_sys_id = "";
        shipto_sys_id = "";
		accessory_name = "";
		errorCode = "";
		box = "";
		receivingRemark = "";
		apply_qty = "";

	}
	private String errorCode;
	private String box;
	private String receivingRemark;
	private String apply_qty;

	public void setApply_qty(String apply_qty)
	{
		this.apply_qty = apply_qty;
	}

	public String getApply_qty()
	{
		return apply_qty;
	}

	public void setErrorCode(String errorCode)
	{
		this.errorCode = errorCode;
	}

	public String getErrorCode()
	{
		return errorCode;
	}

	public void setBox(String box)
	{
		this.box = box;
	}

	public String getBox()
	{
		return box;
	}

	public void setReceivingRemark(String receivingRemark)
	{
		this.receivingRemark = receivingRemark;
	}

	public String getReceivingRemark()
	{
		return receivingRemark;
    }
	private String accessory_name;
	public void setAccessory_name(String accessory_name)
	{
		this.accessory_name = accessory_name;
	}

	public String getAccessory_name()
	{
		return accessory_name;
	}

    public void setRma_line_sys_id(String rma_line_sys_id)
    {
        this.rma_line_sys_id = rma_line_sys_id;
    }

    public String getRma_line_sys_id()
    {
        return rma_line_sys_id;
    }

    public void setRma_batch_sys_id(String rma_batch_sys_id)
    {
        this.rma_batch_sys_id = rma_batch_sys_id;
    }

    public String getRma_batch_sys_id()
    {
        return rma_batch_sys_id;
    }

    public void setCustomer_def_rma(String customer_def_rma)
    {
        this.customer_def_rma = customer_def_rma;
    }

    public String getCustomer_def_rma()
    {
        return customer_def_rma;
    }

    public void setModel_sys_id(String model_sys_id)
    {
        this.model_sys_id = model_sys_id;
    }

    public String getModel_sys_id()
    {
        return model_sys_id;
    }

    public void setPart_sys_id(String part_sys_id)
    {
        this.part_sys_id = part_sys_id;
    }

    public String getPart_sys_id()
    {
        return part_sys_id;
    }

    public void setCustomer_pn(String customer_pn)
    {
        this.customer_pn = customer_pn;
    }

    public String getCustomer_pn()
    {
        return customer_pn;
    }

    public void setCustomer_part_desc(String customer_part_desc)
    {
        this.customer_part_desc = customer_part_desc;
    }

    public String getCustomer_part_desc()
    {
        return customer_part_desc;
    }

    public void setSerial_number(String serial_number)
    {
        this.serial_number = serial_number;
    }

    public String getSerial_number()
    {
        return serial_number;
    }

    public void setDate_code(String date_code)
    {
        this.date_code = date_code;
    }

    public String getDate_code()
    {
        return date_code;
    }

    public void setApply_iow(String apply_iow)
    {
        this.apply_iow = apply_iow;
    }

    public String getApply_iow()
    {
        return apply_iow;
    }

    public void setApprove_iow(String approve_iow)
    {
        this.approve_iow = approve_iow;
    }

    public String getApprove_iow()
    {
        return approve_iow;
    }

    public void setEngineer_iow(String engineer_iow)
    {
        this.engineer_iow = engineer_iow;
    }

    public String getEngineer_iow()
    {
        return engineer_iow;
    }

    public void setWarranty_exp_date(String warranty_exp_date)
    {
        this.warranty_exp_date = warranty_exp_date;
    }

    public String getWarranty_exp_date()
    {
        return warranty_exp_date;
    }

    public void setInvoice(String invoice)
    {
        this.invoice = invoice;
    }

    public String getInvoice()
    {
        return invoice;
    }

    public void setInvoice_date(String invoice_date)
    {
        this.invoice_date = invoice_date;
    }

    public String getInvoice_date()
    {
        return invoice_date;
    }

    public void setPurchase_date(String purchase_date)
    {
        this.purchase_date = purchase_date;
    }

    public String getPurchase_date()
    {
        return purchase_date;
    }

    public void setCourier_id(String courier_id)
    {
        this.courier_id = courier_id;
    }

    public String getCourier_id()
    {
        return courier_id;
    }

    public void setFreight_payment_type(String freight_payment_type)
    {
        this.freight_payment_type = freight_payment_type;
    }

    public String getFreight_payment_type()
    {
        return freight_payment_type;
    }

    public void setRemark(String remark)
    {
        this.remark = remark;
    }

    public String getRemark()
    {
        return remark;
    }

    public void setSystem_sn(String system_sn)
    {
        this.system_sn = system_sn;
    }

    public String getSystem_sn()
    {
        return system_sn;
    }

    public void setReq_type(String req_type)
    {
        this.req_type = req_type;
    }

    public String getReq_type()
    {
        return req_type;
    }

    public void setAppr_status(String appr_status)
    {
        this.appr_status = appr_status;
    }

    public String getAppr_status()
    {
        return appr_status;
    }

    public void setApprove_date(String approve_date)
    {
        this.approve_date = approve_date;
    }

    public String getApprove_date()
    {
        return approve_date;
    }

    public void setAppr_req_type(String appr_req_type)
    {
        this.appr_req_type = appr_req_type;
    }

    public String getAppr_req_type()
    {
        return appr_req_type;
    }

    public void setLeg_one_num(String leg_one_num)
    {
        this.leg_one_num = leg_one_num;
    }

    public String getLeg_one_num()
    {
        return leg_one_num;
    }

    public void setLeg_one_com(String leg_one_com)
    {
        this.leg_one_com = leg_one_com;
    }

    public String getLeg_one_com()
    {
        return leg_one_com;
    }

    public void setLeg_one_begin_time(String leg_one_begin_time)
    {
        this.leg_one_begin_time = leg_one_begin_time;
    }

    public String getLeg_one_begin_time()
    {
        return leg_one_begin_time;
    }

    public void setLeg_one_end_time(String leg_one_end_time)
    {
        this.leg_one_end_time = leg_one_end_time;
    }

    public String getLeg_one_end_time()
    {
        return leg_one_end_time;
    }

    public void setLeg_two_num(String leg_two_num)
    {
        this.leg_two_num = leg_two_num;
    }

    public String getLeg_two_num()
    {
        return leg_two_num;
    }

    public void setLeg_two_com(String leg_two_com)
    {
        this.leg_two_com = leg_two_com;
    }

    public String getLeg_two_com()
    {
        return leg_two_com;
    }

    public void setLeg_two_begin_time(String leg_two_begin_time)
    {
        this.leg_two_begin_time = leg_two_begin_time;
    }

    public String getLeg_two_begin_time()
    {
        return leg_two_begin_time;
    }

    public void setLeg_two_end_time(String leg_two_end_time)
    {
        this.leg_two_end_time = leg_two_end_time;
    }

    public String getLeg_two_end_time()
    {
        return leg_two_end_time;
    }

    public void setLeg_thr_num(String leg_thr_num)
    {
        this.leg_thr_num = leg_thr_num;
    }

    public String getLeg_thr_num()
    {
        return leg_thr_num;
    }

    public void setLeg_thr_com(String leg_thr_com)
    {
        this.leg_thr_com = leg_thr_com;
    }

    public String getLeg_thr_com()
    {
        return leg_thr_com;
    }

    public void setLeg_thr_begin_time(String leg_thr_begin_time)
    {
        this.leg_thr_begin_time = leg_thr_begin_time;
    }

    public String getLeg_thr_begin_time()
    {
        return leg_thr_begin_time;
    }

    public void setLeg_thr_end_time(String leg_thr_end_time)
    {
        this.leg_thr_end_time = leg_thr_end_time;
    }

    public String getLeg_thr_end_time()
    {
        return leg_thr_end_time;
    }

    public void setReturn_times(String return_times)
    {
        this.return_times = return_times;
    }

    public String getReturn_times()
    {
        return return_times;
    }

    public void setDealer_name(String dealer_name)
    {
        this.dealer_name = dealer_name;
    }

    public String getDealer_name()
    {
        return dealer_name;
    }

    public void setIqc_condition(String iqc_condition)
    {
        this.iqc_condition = iqc_condition;
    }

    public String getIqc_condition()
    {
        return iqc_condition;
    }

    public void setDamage_type(String damage_type)
    {
        this.damage_type = damage_type;
    }

    public String getDamage_type()
    {
        return damage_type;
    }

    public void setReceiving_remark(String receiving_remark)
    {
        this.receiving_remark = receiving_remark;
    }

    public String getReceiving_remark()
    {
        return receiving_remark;
    }

    public void setRma_status(String rma_status)
    {
        this.rma_status = rma_status;
    }

    public String getRma_status()
    {
        return rma_status;
    }

    public void setCustomer_sn(String customer_sn)
    {
        this.customer_sn = customer_sn;
    }

    public String getCustomer_sn()
    {
        return customer_sn;
    }

    public void setCustomer_model(String customer_model)
    {
        this.customer_model = customer_model;
    }

    public String getCustomer_model()
    {
        return customer_model;
    }

    public void setBillto_sys_id(String billto_sys_id)
    {
        this.billto_sys_id = billto_sys_id;
    }

    public String getBillto_sys_id()
    {
        return billto_sys_id;
    }

    public void setShipto_sys_id(String shipto_sys_id)
    {
        this.shipto_sys_id = shipto_sys_id;
    }

    public String getShipto_sys_id()
    {
        return shipto_sys_id;
    }

    public void setLineNumber(String lineNumber)
    {
        this.lineNumber = lineNumber;
    }

    public String getLineNumber()
    {
        return lineNumber;
    }

    public void setCom_part_id(String com_part_id)
    {
        this.com_part_id = com_part_id;
    }

    public String getCom_part_id()
    {
        return com_part_id;
    }

    public void setCom_part_name(String com_part_name)
    {
        this.com_part_name = com_part_name;
    }

    public String getCom_part_name()
    {
        return com_part_name;
    }

    public void setCustomerName(String customerName)
    {
        this.customerName = customerName;
    }

    public String getCustomerName()
    {
        return customerName;
    }

    public void setAddrl1(String addrl1)
    {
        this.addrl1 = addrl1;
    }

    public String getAddrl1()
    {
        return addrl1;
    }

    public void setAddrl2(String addrl2)
    {
        this.addrl2 = addrl2;
    }

    public String getAddrl2()
    {
        return addrl2;
    }

    public void setDistrict(String district)
    {
        this.district = district;
    }

    public String getDistrict()
    {
        return district;
    }

    public void setCity(String city)
    {
        this.city = city;
    }

    public String getCity()
    {
        return city;
    }

    public void setPostcode(String postcode)
    {
        this.postcode = postcode;
    }

    public String getPostcode()
    {
        return postcode;
    }

    public void setState(String state)
    {
        this.state = state;
    }

    public String getState()
    {
        return state;
    }

    public void setProvince(String province)
    {
        this.province = province;
    }

    public String getProvince()
    {
        return province;
    }

    public void setCounty(String county)
    {
        this.county = county;
    }

    public String getCounty()
    {
        return county;
    }

    public void setCell_phone(String cell_phone)
    {
        this.cell_phone = cell_phone;
    }

    public String getCell_phone()
    {
        return cell_phone;
    }

    public void setFax(String fax)
    {
        this.fax = fax;
    }

    public String getFax()
    {
        return fax;
    }

    public void setLinkman(String linkman)
    {
        this.linkman = linkman;
    }

    public String getLinkman()
    {
        return linkman;
    }

    public void setLegOneSendBy(String legOneSendBy)
    {
        this.legOneSendBy = legOneSendBy;
    }

    public String getLegOneSendBy()
    {
        return legOneSendBy;
    }

    public void setCountry(String country)
    {
        this.country = country;
    }

    public String getCountry()
    {
        return country;
    }

    public void setType(String type)
    {
        this.type = type;
    }

    public String getType()
    {
        return type;
    }

    public void setCustomerCategory(String customerCategory)
    {
        this.customerCategory = customerCategory;
    }

    public String getCustomerCategory()
    {
        return customerCategory;
    }

    public void setSymptomDesc(String symptomDesc)
    {
        this.symptomDesc = symptomDesc;
    }

    public String getSymptomDesc()
    {
        return symptomDesc;
    }

    public void setTotalQuantity(String totalQuantity)
    {
        this.totalQuantity = totalQuantity;
    }

    public String getTotalQuantity()
    {
        return totalQuantity;
    }

    public void setStyleClass(String styleClass)
    {
        this.styleClass = styleClass;
    }

    public String getStyleClass()
    {
        return styleClass;
    }

    public void setCategorySysId(String categorySysId)
    {
        this.categorySysId = categorySysId;
    }

    public String getCategorySysId()
    {
        return categorySysId;
    }

    public void setPmPartCategoryEnName(String pmPartCategoryEnName)
    {
        this.pmPartCategoryEnName = pmPartCategoryEnName;
    }

    public String getPmPartCategoryEnName()
    {
        return pmPartCategoryEnName;
    }

    public void setReturnBy(String returnBy)
    {
        this.returnBy = returnBy;
    }

    public String getReturnBy()
    {
        return returnBy;
    }

    public void setIssueBy(String issueBy)
    {
        this.issueBy = issueBy;
    }

    public String getIssueBy()
    {
        return issueBy;
    }

    public void setRepairStatus(String repairStatus)
    {
        this.repairStatus = repairStatus;
    }

    public String getRepairStatus()
    {
        return repairStatus;
    }

    public void setQuotationSysId(String quotationSysId)
    {
        this.quotationSysId = quotationSysId;
    }

    public String getQuotationSysId()
    {
        return quotationSysId;
    }

    public void setQuotStatus(String quotStatus)
    {
        this.quotStatus = quotStatus;
    }

    public String getQuotStatus()
    {
        return quotStatus;
    }

    private String quotationSysId;
    private String pmPartCategoryEnName;
    private String categorySysId;
    private String returnBy;
    private String issueBy;
    private String repairStatus;
    private String quotStatus;
    private String totalQuantity;
    private String styleClass;
    private String symptomDesc;
    private String type;
    private String customerCategory;
    private String lineNumber;
    private String customerName;
    private String com_part_id;
    private String com_part_name;
    private String legOneSendBy;
    private String country;
    private String addrl1;
    private String addrl2;
    private String district;
    private String city;
    private String postcode;
    private String state;
    private String province;
    private String county;
    private String cell_phone;
    private String fax;
    private String linkman;
    private String rma_line_sys_id;
    private String rma_batch_sys_id;
    private String customer_def_rma;
    private String model_sys_id;
    private String part_sys_id;
    private String customer_pn;
    private String customer_part_desc;
    private String serial_number;
    private String date_code;
    private String apply_iow;
    private String approve_iow;
    private String engineer_iow;
    private String warranty_exp_date;
    private String invoice;
    private String invoice_date;
    private String purchase_date;
    private String courier_id;
    private String freight_payment_type;
    private String remark;
    private String system_sn;
    private String req_type;
    private String appr_status;
    private String approve_date;
    private String appr_req_type;
    private String leg_one_num;
    private String leg_one_com;
    private String leg_one_begin_time;
    private String leg_one_end_time;
    private String leg_two_num;
    private String leg_two_com;
    private String leg_two_begin_time;
    private String leg_two_end_time;
    private String leg_thr_num;
    private String leg_thr_com;
    private String leg_thr_begin_time;
    private String leg_thr_end_time;
    private String return_times;
    private String dealer_name;
    private String iqc_condition;
    private String damage_type;
    private String receiving_remark;
    private String rma_status;
    private String customer_sn;
    private String customer_model;
    private String billto_sys_id;
    private String shipto_sys_id;
}
