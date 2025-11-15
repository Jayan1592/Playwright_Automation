package org.page;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class Claim_Information_Page {

    private final Page page;

    public Claim_Information_Page(Page page) {
        this.page = page;
    }

    // Policy Number Field
    public Locator Policy_No_Field() {
        return page.locator("//input[@id='policyNo'], (//input[@id='policyNo'])[1]");
    }

    // Intimation Date Field
    public Locator Intimation_Date_Field() {
        return page.locator("//input[@id='intimationDate'], (//input[@id='intimationDate'])[1]");
    }

    // Enter Accident Date Field
    public Locator Enter_Accident_Date_Field() {
        return page.locator("//input[@id='accDateId'], (//input[@id='accDateId'])[1]");
    }

    // Accident Hours Field
    public Locator Accident_Hours_Field() {
        return page.locator("//select[@id='directClaims_hour'], (//select[@id='directClaims_hour'])[1]");
    }

    // Accident Minutes Field
    public Locator Accident_Mins_Field() {
        return page.locator("//select[@id='directClaims_min'], (//select[@id='directClaims_min'])[1]");
    }

    // Accident Type Dropdown
    public Locator Accident_Type_Dropdown() {
        return page.locator("//select[@id='directClaims_accidentCausedBy'], (//select[@id='directClaims_accidentCausedBy'])[1]");
    }

    // Vehicle ID
    public Locator Vehicle_ID() {
        return page.locator("(//*[@class='propertyField'])[4]");
    }

    // Proceed Claim Information Page
    public Locator Procced_Claim_Information_page() {
        return page.locator("//input[@value='Proceed'], (//input[@value='Proceed'])[1]");
    }

    // Nature of Loss Dropdown
    public Locator Nature_Of_loss_dropdown() {
        return page.locator("//select[@id='ClaimInfo_natureOfLoss'], (//select[@id='ClaimInfo_natureOfLoss'])[1]");
    }

    // Cause of Loss Dropdown
    public Locator Cause_Of_Loss_Dropdown() {
        return page.locator("//select[@id='ClaimInfo_causeOfLoss'], (//select[@id='ClaimInfo_causeOfLoss'])[1]");
    }

    // Policy Reference Number First
    public Locator Policy_Ref_No_First() {
        return page.locator("//input[@id='ClaimInfo_policeRefNo1'], (//input[@id='ClaimInfo_policeRefNo1'])[1]");
    }

    // Policy Reference Number Second
    public Locator Policy_Ref_No_Second() {
        return page.locator("//input[@id='ClaimInfo_policeRefNo2'], (//input[@id='ClaimInfo_policeRefNo2'])[1]");
    }

    // Location Dropdown
    public Locator Location_Dropdown() {
        return page.locator("//select[@id='ClaimInfo_emirates'], (//select[@id='ClaimInfo_emirates'])[1]");
    }

    // Indimate Button
    public Locator Indimate_Btn() {
        return page.locator("//input[@id='intimateId'], (//input[@id='intimateId'])[1]");
    }
}
