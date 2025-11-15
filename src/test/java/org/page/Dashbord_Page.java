package org.page;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class Dashbord_Page {

    private final Page page;

    public Dashbord_Page(Page page) {
        this.page = page;
    }

    // Underwriting Menu (Valid XPath using union)
    public Locator underWritingMenu() {
        return page.locator("//a[contains(text(),'Underwriting')] | //a[@class='menuButton'][1]");
    }

    // Motor Individual
    public Locator Motor_individual() {
        return page.locator("(//*[contains(@class,'subMenuColor')])[1]");
    }

    // Home Care
    public Locator Home_Care() {
        return page.locator("(//*[contains(@class,'subMenuColor')])[2]");
    }

    // Travel Care Outbound
    public Locator Travel_care_outbound() {
        return page.locator("(//*[contains(@class,'subMenuColor')])[3]");
    }

    // Travel Care Inbound
    public Locator Travel_care_inbound() {
        return page.locator("(//*[contains(@class,'subMenuColor')])[4]");
    }
    
    // PAB
    public Locator PAB() {
        return page.locator("//a[normalize-space()='Personal Accident Benfits']");
    }

    // My Request Button — replaced with class check instead of complex XPath
    public Locator My_Request_Btn() {
        return page.locator("//i[contains(@class,'bx-user') and contains(@class,'bx-sm-settings')]");
    }

    // My Action Button — original XPath was invalid; replaced with better selector
    public Locator My_Action_Btn() {
        return page.locator("//i[contains(@class,'bx-task') or @title='My Action']");
    }

    // Switch Department Button
    public Locator Switch_Department_Btn() {
        return page.locator("//i[@title='Switch Division/Department']");
    }

    // Get User Name
    public Locator get_user_Name() {
        return page.locator("//span[contains(@class,'hidden-xs')]");
    }

    // Logout Button
    public Locator Logout_Btn() {
        return page.locator("//i[@title='Logout']");
    }

    // Global Search Button — more specific and valid
    public Locator Global_Search_Btn() {
        return page.locator("//li[contains(@class,'parent') and contains(@class,'active')]//span[1]");
    }

    // Quotation Enquiry Log Button
    public Locator Quotation_Enquiry_Log_Btn() {
        return page.locator("(//li[contains(@class,'parent')])[1]");
    }

    // Due Policy for Renewal Log Button
    public Locator Due_Policy_for_renewal_Log_Btn() {
        return page.locator("(//li[contains(@class,'parent')])[2]");
    }

    // Quote Ratio Button
    public Locator Quote_Ratio_Btn() {
        return page.locator("//input[@id='quoteSearch']");
    }

    // Policy Ratio Button
    public Locator Policy_Ratio_Btn() {
        return page.locator("//input[@id='policySearch']");
    }
}
