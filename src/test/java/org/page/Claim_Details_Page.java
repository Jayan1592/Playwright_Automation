package org.page;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class Claim_Details_Page {

    private final Page page;

    public Claim_Details_Page(Page page) {
        this.page = page;
    }

    public Locator Claim_No() {
        return page.locator("//td[normalize-space(text())='Claim No']/following-sibling::td[1], //tr[td[normalize-space(.)='Claim No']]/td[2]");
    }

    public Locator Add_Party_Btn() {
        return page.locator("//img[@data-original-title='Add Party'], (//img[@data-original-title='Add Party'])[1]");
    }

    public Locator Product_Name() {
        return page.locator("//td[normalize-space()='TP+Own Damage'], (//td[normalize-space()='TP+Own Damage'])[1]");
    }

    public Locator Party_Claimed_Yes_Radio_Btn() {
        return page.locator("(//input[@id='partyClaimedYNId1'])[1], //input[@id='partyClaimedYNId1']");
    }

    public Locator Party_Claimed_No_Radio_Btn() {
        return page.locator("(//input[@id='partyClaimedYNId0'])[1], //input[@id='partyClaimedYNId0']");
    }

    public Locator Party_Type_Dropdown() {
        return page.locator("//select[@id='partyType'], (//select[@id='partyType'])[1]");
    }

    public Locator Damage_Dropdown() {
        return page.locator("//select[@id='damageType'], (//select[@id='damageType'])[1]");
    }

    public Locator Cover_Dropdown() {
        return page.locator("//select[@id='partyCover'], (//select[@id='partyCover'])[1]");
    }

    public Locator Deductible_Dropdown() {
        return page.locator("//select[@id='deductibleId'], (//select[@id='deductibleId'])[1]");
    }

    public Locator Owner_name() {
        return page.locator("//input[@id='insuredNameId'], (//input[@id='insuredNameId'])[1]");
    }

    public Locator Owner_national_Id() {
        return page.locator("//input[@id='licenseNoId'], (//input[@id='licenseNoId'])[1]");
    }

    public Locator Driver_Name() {
        return page.locator("//input[@id='driverNameId'], (//input[@id='driverNameId'])[1]");
    }

    public Locator Driver_National_Id() {
        return page.locator("//input[@id='driverLicenseNoId'], (//input[@id='driverLicenseNoId'])[1]");
    }

    public Locator Driver_DOB() {
        return page.locator("//input[@id='driverDOBId'], (//input[@id='driverDOBId'])[1]");
    }

    public Locator Gender() {
        return page.locator("//*[@id='genderId']");
    }

    public Locator Nationality() {
        return page.locator("//select[@id='nationalityId'], (//select[@id='nationalityId'])[1]");
    }

    public Locator Occupation() {
        return page.locator("//select[@id='occupationId'], (//select[@id='occupationId'])[1]");
    }

    public Locator License_Issue_Date() {
        return page.locator("//input[@id='licenseIssueDateId'], (//input[@id='licenseIssueDateId'])[1]");
    }

    public Locator Address1() {
        return page.locator("//input[@id='address1Id'], (//input[@id='address1Id'])[1]");
    }

    public Locator Address2() {
        return page.locator("//input[@id='address2Id'], (//input[@id='address2Id'])[1]");
    }

    public Locator Telephone_No() {
        return page.locator("//input[@id='telephone'], (//input[@id='telephone'])[1]");
    }

    public Locator Mobile_No() {
        return page.locator("//input[@id='mobileNoId'], (//input[@id='mobileNoId'])[1]");
    }

    public Locator Email() {
        return page.locator("//input[@id='emailId'], (//input[@id='emailId'])[1]");
    }

    public Locator Manufactured_Year() {
        return page.locator("//input[@id='mfgYearId'], (//input[@id='mfgYearId'])[1]");
    }

    public Locator Chassis_no() {
        return page.locator("//input[@id='chasisNoId'], (//input[@id='chasisNoId'])[1]");
    }

    public Locator Engine_no() {
        return page.locator("//input[@id='engineNoId'], (//input[@id='engineNoId'])[1]");
    }

    public Locator Registration_No() {
        return page.locator("//input[@id='regNoId'], (//input[@id='regNoId'])[1]");
    }

    public Locator TCF_No() {
        return page.locator("//input[@id='tcfNoId'], (//input[@id='tcfNoId'])[1]");
    }

    public Locator Make() {
        return page.locator("//select[@id='make'], (//select[@id='make'])[1]");
    }

    public Locator Model() {
        return page.locator("//select[@id='modelId'], (//select[@id='modelId'])[1]");
    }

    public Locator Body_Dropdown() {
        return page.locator("//select[@id='bodyId'], (//select[@id='bodyId'])[1]");
    }

    public Locator Usage() {
        return page.locator("//select[@id='usageId'], (//select[@id='usageId'])[1]");
    }

    public Locator Vehicle_Location() {
        return page.locator("//input[@id='vehicleLocationId'], (//input[@id='vehicleLocationId'])[1]");
    }

    public Locator First_Reg_Date() {
        return page.locator("//input[@id='regDateId'], (//input[@id='regDateId'])[1]");
    }

    public Locator Guilty_Yes() {
        return page.locator("//input[@id='guiltyYn1'], (//input[@id='guiltyYn1'])[1]");
    }

    public Locator Guilty_No() {
        return page.locator("(//input[@id='guiltyYn0'])[1], //input[@id='guiltyYn0']");
    }

    public Locator Unkoown_Damage_Yes() {
        return page.locator("(//input[@id='damageYn1'])[1], //input[@id='damageYn1']");
    }

    public Locator UnKnown_Damage_NO() {
        return page.locator("(//input[@id='damageYn0'])[1], //input[@id='damageYn0']");
    }

    public Locator Intial_Estimate_Code() {
        return page.locator("(//select[@id='initialEstimateCodeId'])[1], //select[@id='initialEstimateCodeId']");
    }

    public Locator Billing_Account() {
        return page.locator("//input[@id='OR_CUST_CODE_BILL_ACNT'], (//input[@id='OR_CUST_CODE_BILL_ACNT'])[1]");
    }

    public Locator Intial_Estimate_Amount() {
        return page.locator("//input[@id='initialEstAmountId'], (//input[@id='initialEstAmountId'])[1]");
    }

    public Locator Save_Btn() {
        return page.locator("//input[@id='PartySaveBtn'], (//input[@id='PartySaveBtn'])[1]");
    }

    public Locator Cancel_Btn() {
        return page.locator("//input[@id='PartyCancelBtn'], (//input[@id='PartyCancelBtn'])[1]");
    }

    public Locator Garage_Name() {
        return page.locator("//input[@id='hid_autoAlloc_garage']/following-sibling::b");
    }

    public Locator Confirm_Btn() {
        return page.locator("input[value='Confirm'], (//input[@value='Confirm'])[1]");
    }

    public Locator Logout_Btn() {
        return page.locator("//i[@title='Logout'], (//i[@title='Logout'])[1]");
    }
}
