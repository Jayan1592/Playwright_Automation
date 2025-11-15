package org.page;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.Locator;

public class Travel_Basic_Info_Page {
    
    private final Page page;

    // Constructor to initialize Playwright Page object
    public Travel_Basic_Info_Page(Page page) {
        this.page = page;
    }

    // Locators defined inside methods
    public Locator Coustomer_Type() {
        return page.locator("//select[@id='customerTypeId']");
    }

    public Locator Policyholder() {
        return page.locator("//input[@id='AS_CUST_CODE_NEW']");
    }

    public Locator First_name() {
        return page.locator("//input[@id='firstName']");
    }

    public Locator Middle_Name() {
        return page.locator("//input[@id='middleName']");
    }

    public Locator Last_Name() {
        return page.locator("//input[@id='lastName']");
    }

    public Locator National_Id() {
        return page.locator("//input[@id='civilId']");
    }

    public Locator Mobile_number() {
        return page.locator("//input[@id='mobile']");
    }

    public Locator email() {
        return page.locator("//input[@id='email']");
    }

    public Locator Country_Of_Residence() {
        return page.locator("//select[@id='TravelQuote_residenceCountry']");
    }

    public Locator Trip_Type() {
        return page.locator("//select[@id='travelType']");
    }

    public Locator Travel_plan() {
        return page.locator("//select[@id='travelDestination']");
    }

    public Locator Club_Membership_promo_code() {
        return page.locator("//input[@id='promoCode']");
    }

    public Locator Departure_Date() {
        return page.locator("//input[@id='travalPolicyFmDt']");
    }

    public Locator Arrivel_In_day() {
        return page.locator("//input[@id='totalDays']");
    }

    public Locator End_Date() {
        return page.locator("//div[@class='disable-fild']");
    }

    public Locator Travelers_Adults() {
        return page.locator("//select[@id='adultCountId']");
    }

    public Locator Travelers_Children() {
        return page.locator("//select[@id='childCountId']");
    }

    public Locator Travelers_seniors() {
        return page.locator("//select[@id='seniorCountId']");
    }

    public Locator Business_Source() {
        return page.locator("//select[@id='businessSource']");
    }

    public Locator package_Product_Yes() {
        return page.locator("//input[@id='TravelQuote_pkgProduct1']");
    }

    public Locator Package_product_No() {
        return page.locator("//input[@id='TravelQuote_pkgProduct0']");
    }

    public Locator Existing_Policy_No() {
        return page.locator("//select[@id='referenceNo']");
    }

    public Locator Fac_Yes() {
        return page.locator("//input[@id='TravelQuote_facYn1']");
    }

    public Locator FAC_No() {
        return page.locator("//input[@id='TravelQuote_facYn0']");
    }

    public Locator Fac_Pools() {
        return page.locator("//select[@id='facOption']");
    }

    public Locator Premium_Ac_Doc_Addressed_To() {
        return page.locator("//select[@id='TravelQuote_premAccDocAddress']");
    }

    public Locator Promo_Code() {
        return page.locator("//input[@id='onlinePromoCode']");
    }

    public Locator Remarks() {
        return page.locator("//textarea[@id='TravelQuote_remarks']");
    }

    public Locator Intrest() {
        return page.locator("//textarea[@id='TravelQuote_polInterest']");
    }

    public Locator Basic_Info_Proceed() {
        return page.locator("//input[@id='proceedBtn']");
    }

    public Locator Get_quote_Number() {
        return page.locator("(//td[text()='Quote No']/following-sibling::td)[1]");
    }

    public Locator Scheme_Back_Btn() {
        return page.locator("//input[@value='Back']");
    }

    public Locator Regional_Cover_proceed() {
        return page.locator("(//input[@name='scheme2Buy'])[1]");
    }
}
