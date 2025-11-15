package org.page;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class Claim_Dashboard {

    private final Page page;

    public Claim_Dashboard(Page page) {
        this.page = page;
    }

    // Claims Menu
    public Locator Claims_Menu() {
        return page.locator("(//ul[@id='navigationUl'])[1], //body/div[@class='wrapper']/nav[@id='sidebar']/div[@id='leftMenuBar']/div[@class='sidebar-navigation']/ul[1]");
    }

    // Motor Claims Menu
    public Locator Motor_Claims_Menu() {
        return page.locator("//a[normalize-space()='Motor Claims'], (//a[normalize-space()='Motor Claims'])[1]");
    }

    // Claims Valid Check Menu
    public Locator Claims_Valid_Check_Menu() {
        return page.locator("//a[normalize-space()='Claims Valid Check'], (//a[normalize-space()='Claims Valid Check'])[1]");
    }

    // Claim Intimation Tracking Menu
    public Locator Claim_Intimation_Tracking_Menu() {
        return page.locator("//a[normalize-space()='Claim Intimation Tracking'], (//a[normalize-space()='Claim Intimation Tracking'])[1]");
    }

    // Outgoing Recovery Dashboard
    public Locator Outgoing_recovery_Dashboard() {
        return page.locator("//a[normalize-space()='Outgoing Recovery Dashboard'], (//a[normalize-space()='Outgoing Recovery Dashboard'])[1]");
    }

    // Master Menu
    public Locator Master_Menu() {
        return page.locator("//a[normalize-space()='Masters'], (//a[normalize-space()='Masters'])[1]");
    }

    // Report Menu
    public Locator Report_Menu() {
        return page.locator("//a[normalize-space()='Reports'], (//a[normalize-space()='Reports'])[1]");
    }

    // Policy Search Radio Button
    public Locator Policy_Search_Radio_Btn() {
        return page.locator("//input[@id='policySearch']");
    }

    // Vehicle Search Radio Button
    public Locator Vehicle_Search_Radio_Btn() {
        return page.locator("//input[@id='vehicleSearch'], (//input[@id='vehicleSearch'])[1]");
    }

    // Global Search Dropdown
    public Locator Global_Search() {
        return page.locator("//select[@id='categoryPolicy']");
    }

    // Search Value TextBox
    public Locator Search_value_TextBox() {
        return page.locator("//input[@id='searchValuePolicy']");
    }

    // Search Icon
    public Locator Search_Icon() {
        return page.locator("//a[@onclick=\"Search('Policy');\"]");
    }

    // Get Claim User Name
    public Locator Get_Claim_User_Name() {
        return page.locator("//span[@class='hidden-xs dotted-end']");
    }

    // Logout Button
    public Locator Logout() {
        return page.locator("//i[@title='Logout']");
    }

    // Policy From Date
    public Locator Policy_From_Date() {
        return page.locator("(//div[@col-id='policyFromDate'])[2] or (//div[@role='gridcell'])[3]");
    }

    // Policy To Date
    public Locator Policy_To_Date() {
        return page.locator("(//div[@col-id='policyToDate'])[2], (//div[@role='gridcell'])[4]");
    }

    // Three Dot Button
    public Locator Three_Dot_Btn() {
        return page.locator("//span[@id='dropdownMenuButton'], (//span[@id='dropdownMenuButton'])[1]");
    }

    // Endorsement Button
    public Locator Endrosment_Btn() {
        return page.locator("//img[@id='Endorsement'], (//img[@id='Endorsement'])[1]");
    }

    // History Button
    public Locator History_Btn() {
        return page.locator("//img[@title='history'], (//img[@title='history'])[1]");
    }

    // Documents Button
    public Locator Documents_Btn() {
        return page.locator("//img[@src='/anoudplus/images/Document.svg'], (//img[@src='/anoudplus/images/Document.svg'])[1]");
    }

    // View Claim Button
    public Locator View_Claim_Btn() {
        return page.locator("//img[@id='viewclaim'], (//img[@id='viewclaim'])[1]");
    }

    // Register Claim Button
    public Locator Register_Claim_Btn() {
        return page.locator("//a[@onclick='claim();']//img[@id='ClaimIntimationId'], (//img[@id='ClaimIntimationId'])[1]");
    }

    // FAC Button
    public Locator FAC_Btn() {
        return page.locator("//a[@onclick='openIndividualFacPlacement();']//img[@id='ClaimIntimationId'], (//img[@id='ClaimIntimationId'])[2]");
    }

    // Copy Policy Button
    public Locator Copy_Policy_Btn() {
        return page.locator("//img[@id='btn_copyPolicy'], (//img[@id='btn_copyPolicy'])[1]");
    }

    // Upload Documents Button
    public Locator Upload_Documents_Btn() {
        return page.locator("//img[@id='cancelEndtDocuments'], (//img[@id='cancelEndtDocuments'])[1]");
    }

    // Notify Claim Button
    public Locator Notify_Claim_Btn() {
        return page.locator("//img[@id='claimInt'], (//img[@id='claimInt'])[1]");
    }

    // Bundle Product Button
    public Locator Bundle_product_Btn() {
        return page.locator("//img[@id='bundleproduct'], (//img[@id='bundleproduct'])[1]");
    }

    // RI Allocation Button
    public Locator Ri_Allocation_Btn() {
        return page.locator("//img[@id='riAllocation'], (//img[@id='riAllocation'])[1]");
    }

    // Add Notes Diary Button
    public Locator Add_Notes_Diary_Btn() {
        return page.locator("//img[@id='btn_Add_Diary'], (//img[@id='btn_Add_Diary'])[1]");
    }

    // Send Mail Button
    public Locator Send_Mail_Btn() {
        return page.locator("//img[@id='sendEMailId'], (//img[@id='sendEMailId'])[1]");
    }

    // Remark Tracker Button
    public Locator Remark_Tracker_Btn() {
        return page.locator("//img[@id='remarkTracker'], (//img[@id='remarkTracker'])[1]");
    }
}

