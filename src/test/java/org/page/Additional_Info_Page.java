package org.page;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import org.common.BasicFunctions;

public class Additional_Info_Page extends BasicFunctions {
    Page page;

    public Additional_Info_Page(Page page) {
        this.page = page;
    }

    public Locator Addition_vehicle_Details_link() {
        return page.locator("(//a[@class='btn btn-header-link'])[1]");
    }

    public Locator Driver_details_link() {
        return page.locator("(//a[@class='btn btn-header-link'])[2]");
    }

    public Locator Discounts_loading_change_link() {
        return page.locator("(//a[@class='btn btn-header-link'])[3]");
    }

    public Locator Term_and_condition_link() {
        return page.locator("(//a[@class='btn btn-header-link'])[4]");
    }

    public Locator Upload_documents_link() {
        return page.locator("(//a[@class='btn btn-header-link'])[5]");
    }

    public Locator Additional_page_Chassis_No() {
        return page.locator("//input[@id='chassisNo']");
    }

    public Locator Engine_No_Field() {
        return page.locator("//input[@id='id_additionalInfo_engineNo']");
    }

    public Locator Plate_No_Field() {
        return page.locator("//input[@id='registrationNoId']");
    }

    public Locator Color_Field() {
        return page.locator("(//a[@class='select2-choice'])[1]");
    }

    public Locator Certificate_No_Filed() {
        return page.locator("//input[@id='id_additionalInfo_certNo']");
    }

    public Locator Financed_Yes_Radio_Btn() {
        return page.locator("(//input[@name='financedStatus'])[1]");
    }

    public Locator Financed_No_Radio_Btn() {
        return page.locator("(//input[@name='financedStatus'])[2]");
    }

    public Locator Tax_VAT_Ref_No_Field() {
        return page.locator("//input[@id='id_additionalInfo_vatRefNo']");
    }

    public Locator Insured_name_field() {
        return page.locator("//input[@name='insuredNameArabic']");
    }

    public Locator Address1_Field() {
        return page.locator("//input[@name='address1']");
    }

    public Locator PO_Box_Field() {
        return page.locator("//input[@name='poBox']");
    }

    public Locator City_Field() {
        return page.locator("//select[@id='id_additionalInfo_city']");
    }

    public Locator Occupation_Field() {
        return page.locator("//select[@name='occupation']");
    }

    public Locator Nationlity_Field() {
        return page.locator("//select[@name='nationality']");
    }

    public Locator Gender_Field() {
        return page.locator("(//a[@class='select2-choice'])[5]");
    }

    public Locator card_auth_code_field() {
        return page.locator("//input[@name='cardRefNo']");
    }

    public Locator Preferred_language_field() {
        return page.locator("(//a[@class='select2-choice'])[6]");
    }

    public Locator Time_Of_Contact_Field() {
        return page.locator("(//a[@class='select2-choice'])[7]");
    }

    public Locator Passport_No_Field() {
        return page.locator("//input[@id='exportUPassportNo']");
    }

    public Locator Driving_exprience_Filed() {
        return page.locator("(//a[@class='select2-choice'])[8]");
    }

    public Locator Add_Btn_Driver_Details() {
        return page.locator("(//*[@id='addBtn'])[1]");
    }

    public Locator Add_Btn_Discount_Loading() {
        return page.locator("(//*[@id='addBtn'])[2]");
    }

    public Locator Add_Btn_Terms_Contact() {
        return page.locator("(//input[@name='add'])[3]");
    }

    public Locator Upload_Btn() {
        return page.locator("//input[@name='idUploadDoc']");
    }

    public Locator Civil_Id1_Choose_File() {
        return page.locator("//input[@name='uploadedFile']");
    }

    public Locator Civil_Id2_Choose_File() {
        return page.locator("(//input[@name='uploadedFile'])[2]");
    }

    public Locator Vehicle_Registration1() {
        return page.locator("(//input[@name='uploadedFile'])[3]");
    }

    public Locator Vehicle_Registration2() {
        return page.locator("(//input[@name='uploadedFile'])[4]");
    }

    public Locator Company_Id_1() {
        return page.locator("(//input[@name='uploadedFile'])[5]");
    }

    public Locator Company_Id_2() {
        return page.locator("(//input[@name='uploadedFile'])[6]");
    }

    public Locator Driving_License() {
        return page.locator("(//input[@name='uploadedFile'])[7]");
    }

    public Locator Back_Btn_Additional_page() {
        return page.locator("//input[@name='back']");
    }

    public Locator proceed_Additional_page() {
        return page.locator("//input[@value='Proceed']");
    }
}
