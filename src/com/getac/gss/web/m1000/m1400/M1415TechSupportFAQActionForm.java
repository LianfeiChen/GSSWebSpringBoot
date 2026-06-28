package com.getac.gss.web.m1000.m1400;

import java.util.List;
import java.util.Map;

import com.mitac.struts.GSSActionForm;

@SuppressWarnings("serial")
public class M1415TechSupportFAQActionForm extends GSSActionForm {
	//${m1415TechSupportFAQForm.faqItems}
	private List<Map<String,Object>> faqItems;
	//<input type="text" name="sn" class="faq-serial-box" placeholder="Search by Serial Number" style="width: 100%;">
	private String sn;
	public List<Map<String, Object>> getFaqItems() {
		return faqItems;
	}
	public void setFaqItems(List<Map<String, Object>> faqItems) {
		this.faqItems = faqItems;
	}
	public String getSn() {
		return sn;
	}
	public void setSn(String sn) {
		this.sn = sn;
	}

}
