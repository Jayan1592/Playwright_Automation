package org.page;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class Home_Care_page {
	
	   private final Page page;

	    // Constructor to initialize Playwright Page object
	    public Home_Care_page(Page page) {
	        this.page = page;
	    }
	    
	    
	    
	    public Locator policyholder () {
	        return page.locator("#AS_CUST_CODE_NEW");
	    }
	    
	    
	    
	    public Locator Appx_value_of_your_Building() {
	        return page.locator("#sumInsured1_id");
	    }
	    
	    
	    public Locator Goods() {
	        return page.locator("#sumInsured2_id");
	    }
	    
	    
	    
	    public Locator No_of_childrenDropdown() {
	        return page.locator("xpath=(//a[contains(@class,'select2-choice')])[2]");
	    }

	    public Locator No_of_childrenOption(String value) {
	        return page.locator("//ul[contains(@class,'select2-results')]//div[text()='" + value + "']");
	    }

	    
	    public Locator No_of_childenDropdown() {
	        return page.locator("//a[contains(@class,'select2-choice') and .//span[text()='0']]");
	    }

	    public Locator No_of_childenOption(String value) {
	        return page.locator("//ul[contains(@class,'select2-results')]//div[text()='" + value + "']");
	    }

	    
	    
	    public Locator basic_of_proceed() {
	        return page.locator("#proceedBtn");
	    }
	    
	    
	    public Locator basic_cover() {
	        return page.locator("(//input[@name='scheme2Buy'])[1]");
	    }
	    
	    public Locator Address1() {
	        return page.locator("#EmployeeHomeAdditionalInfo_address1");
	    }
	    
	    
	    
	    public Locator PO_Box() {
	        return page.locator("#pobox");
	    }
	    
	    
	    
	    public Locator City() {
	        return page.locator("#city");
	    }
	    
	    
	    public Locator Street() {
	        return page.locator("#street");
	    }
	    
	    
	    public Locator Addition_info_proceed() {
	        return page.locator("//input[@value='Proceed']");
	    }
	    
	    /*
	    public Locator () {
	        return page.locator("");
	    }
	    
	    public Locator () {
	        return page.locator("");
	    }
	    
	    
	    
	    
	    public Locator () {
	        return page.locator("");
	    }
	    
	    
	    public Locator () {
	        return page.locator("");
	    }
	    
	    
	    public Locator () {
	        return page.locator("");
	    }
	    
	    */
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
}
