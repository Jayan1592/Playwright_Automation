package org.page;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class Vehicle_Info_Page {

    private final Page page;

    public Vehicle_Info_Page(Page page) {
        this.page = page;
    }
    
    public Locator chassis_number() {
        return page.locator("//input[@id='xaChassisNo']");
    }
    public Locator without_chassis_number() {
        return page.locator("//a[normalize-space()='click here']");
    }

    public Locator chassis_Search_Btn() {
        return page.locator("//*[@onclick='fetchChasisNo()']");
    }

    public Locator Customer_Type() {
        return page.locator("(//*[@class='select2-choice'])[7]");
    }

    public Locator policyholder() {
        return page.locator("//input[@name='oldCodeName']");
    }

    public Locator Update_KYC_puls_Btn() {
        return page.locator("//*[@class='plus-symbol']");
    }

    public Locator First_name() {
        return page.locator("//input[@name='firstName']");
    }

    public Locator Middlename() {
        return page.locator("//input[@name='middleName']");
    }

    public Locator last_name() {
        return page.locator("//input[@name='lastName']");
    }

    public Locator E_mail() {
        return page.locator("//input[@name='emailId']");
    }

    public Locator Mobile_Number() {
        return page.locator("//input[@name='mobileNo']");
    }

    public Locator National_Id() {
        return page.locator("//input[@name='civilId']");
    }

    public Locator Make() {
        return page.locator("//select[@id='vehicleMake']");
    }

    public Locator MakeSearchField() {
        return page.locator("(//input[@type='text'])[83]");
    }

    public Locator Model() {
        return page.locator("//select[@id='vehicleModel']");
    }

    public Locator Modelsearchfield() {
        return page.locator("(//span[@class='select2-chosen'])[9]");
    }

    public Locator Year_of_Manufacture() {
        return page.locator("//input[@name='mfgYear']");
    }

    public Locator Sum_insured() {
        return page.locator("//input[@name='sumInsured']");
    }

    public Locator Body_type() {
        return page.locator("//select[@id='bodyType']");
    }

    public Locator Body_type_Search() {
        return page.locator("//div[@id='select2-drop']//input[@type='text']");
    }

    public Locator Vehicle_usage() {
        return page.locator("//select[@id='usageCode']");
    }

    public Locator Vehicle_usage_Search() {
        return page.locator("//div[@id='select2-drop']//input[@type='text']");
    }

    public Locator No_of_Cyliders() {
        return page.locator("(//a[@class='select2-choice'])[12]");
    }

    public Locator No_of_Cyliders_search() {
        return page.locator("//div[@id='select2-drop']//input[@type='text']");
    }

    public Locator Geographical_Area() {
        return page.locator("//select[@id='preInfo_geoArea']");
    }

    public Locator Geographical_Area_search() {
        return page.locator("(//input[@class='select2-input'])[17]");
    }

    public Locator Geographical_Area_Search() {
        return page.locator("(//div[@id='select2-drop'])[1]");
    }

    public Locator Seating_Capacity() {
        return page.locator("//*[@id='seatingCapacity']");
    }

    public Locator Passenger_PAB_No() {
        return page.locator("//*[@id='otherCapacityId']");
    }

    public Locator Original_Vehicle_Value() {
        return page.locator("//*[@id='preInfo_orgVehicleValue']");
    }

    public Locator Driver_DOB() {
        return page.locator("//input[@name='insuredDOB']");
    }

    public Locator First_Registration_Year() {
        return page.locator("//input[@name='regYear']");
    }

    public Locator Club_Membership_Promo_Code() {
        return page.locator("//input[@name='promoCode']");
    }

    public Locator Promo_Code() {
        return page.locator("//input[@name='onlinePromoCode']");
    }

    public Locator Policy_Start_Date() {
        return page.locator("//input[@name='policyStartDate']");
    }

    public Locator Policy_End_Date() {
        return page.locator("//input[@name='policyEndDate']");
    }

    public Locator Business_Source() {
        return page.locator("//select[@id='custType']");
    }

    public Locator Referred_By() {
        return page.locator("(//span[@class='select2-chosen'])[15]");
    }

    public Locator Remarks() {
        return page.locator("//textarea[@name='txnRemarks']");
    }

    public Locator Interest_Schedule() {
        return page.locator("//textarea[@name='interest']");
    }

    public Locator Package_product_yes() {
        return page.locator("(//*[text()='Yes'])[1]");
    }

    public Locator Fac_Yes() {
        return page.locator("(//*[text()='Yes'])[2]");
    }

    public Locator Package_product_No() {
        return page.locator("(//*[text()='No'])[1]");
    }

    public Locator Fac_pools() {
        return page.locator("//select[@name='facOption']");
    }

    public Locator Vehicle_info_Proceed() {
        return page.locator("//input[@class='btn_next pull-right']");
    }
}
