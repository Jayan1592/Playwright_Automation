package org.page;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class PAB_Page {
	 private final Page page;

	    // Constructor to initialize Playwright Page object
	    public PAB_Page(Page page) {
	        this.page = page;
	    }
	    
	    public Locator  Customer_Type() {
	        return page.locator("//select[@id='customerTypeId']");
	    }
	    
	    public Locator  MobileNo() {
	        return page.locator("#PersonalAccidentBenifits_mobileNo");
	    }
	    
	    
	    

	    public Locator  Insurance_type() {
	        return page.locator("//select[@id='pabPolicyType']");
	    }
	    
	    
	    
	    public Locator No_Of_adult () {
	        return page.locator("//select[@id='adultCountId']");
	    }
	    
	    
	    public Locator  Business_Source() {
	        return page.locator("//select[@id='businessSource']");
	    }
	    
	    
	    
	    
	    public Locator  Package_product_Yes_radio_Btn() {
	        return page.locator("(//input[@id='PersonalAccidentBenifits_pkgProduct1'])[1]");
	    }
	    
	    
	    public Locator  Package_product_No_radio_Btn() {
	        return page.locator("(//input[@id='PersonalAccidentBenifits_pkgProduct0'])[1]");
	    }
	    
	    
	    
	    public Locator  Basic_info_proceed() {
	        return page.locator("#proceedBtn");
	    }
	    
	    
	    public Locator  Basic_Cover_proceed() {
	        return page.locator("(//input[@name='scheme2Buy'])[1]");
	    }
	    
	    /*
	    
	    public Locator  () {
	        return page.locator("");
	    }
	    
	    
	    public Locator  () {
	        return page.locator("");
	    }
	    
	    
	    public Locator  () {
	        return page.locator("");
	    }
	    
	    
	    
	    public Locator  () {
	        return page.locator("");
	    }
	    
	    
	    public Locator  () {
	        return page.locator("");
	    }
	    
	    
	    
	    public Locator  () {
	        return page.locator("");
	    }
	    
	    
	    
	    public Locator  () {
	        return page.locator("");
	    }
	    
	    
	    public Locator  () {
	        return page.locator("");
	    }
	    
	    
	    
	    public Locator  () {
	        return page.locator("");
	    }
	    
	    
	    
	    
	    */
	    
	    
	    

}
