package org.page;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.Locator;
import java.util.List;

public class Travel_Additional_Info_page {
    
    private final Page page;

    // Constructor to initialize Playwright Page object
    public Travel_Additional_Info_page(Page page) {
        this.page = page;
    }

    // Locators defined inside methods
    public List<Locator> Childname_list() {
        return page.locator("input[name^='childName']").all();
    }


    public Locator Child2() {
        return page.locator("//input[@name='childName2']");
    }

    public List<Locator> Adults_List() {
        return page.locator("//input[contains(@name,'adultName')]").all();
    }

    public Locator Adults2() {
        return page.locator("//input[@name='adultName2']");
    }

    public Locator Adults3() {
        return page.locator("//input[@name='adultName3']");
    }

    public List<Locator> Seniors_List() {
        return page.locator("//input[contains(@name,'seniorName')]").all();
    }

    public Locator Seniors2() {
        return page.locator("//input[@name='seniorName2']");
    }

    public Locator Seniors3() {
        return page.locator("//input[@name='seniorName3']");
    }

    public List<Locator> Child_Relation_List() {
        return page.locator("//select[contains(@name,'childRelation')]").all();
    }

    public List<Locator> adults_Relation_List() {
        return page.locator("//select[contains(@name,'adultRelation')]").all();
    }

    public List<Locator> Seniors_Relation_List() {
        return page.locator("//select[contains(@name,'seniorRelation')]").all();
    }

    public List<Locator> Child_Gender_List() {
        return page.locator("//select[contains(@name,'childGender')]").all();
    }

    public List<Locator> Adults_Gender_List() {
        return page.locator("//select[contains(@name,'adultGender')]").all();
    }

    public List<Locator> Seniors_Gender_List() {
        return page.locator("//select[contains(@name,'seniorGender')]").all();
    }

    public List<Locator> child_Dob_list() {
        return page.locator("//input[contains(@name,'childDob')]").all();
    }

    public List<Locator> adults_Dob_List() {
        return page.locator("//input[contains(@name,'adultDob')]").all();
    }

    public List<Locator> seniors_Dob_list() {
        return page.locator("//input[contains(@name,'seniorDob')]").all();
    }

    public List<Locator> Child_Nationality_list() {
        return page.locator("//select[contains(@name,'childNationality')]").all();
    }

    public List<Locator> Adults_Nationlity_List() {
        return page.locator("//select[contains(@name,'adultNationality')]").all();
    }

    public List<Locator> Seniors_Nationality_List() {
        return page.locator("//select[contains(@name,'seniorNationality')]").all();
    }

    public List<Locator> child_passport() {
        return page.locator("//input[contains(@name,'childPassport')]").all();
    }

    public List<Locator> Adults_passport() {
        return page.locator("//input[contains(@name,'adultPassport')]").all();
    }

    public List<Locator> Senior_passport() {
        return page.locator("//input[contains(@name,'seniorPassport')]").all();
    }

    public List<Locator> Child_Winter() {
        return page.locator("//input[contains(@name,'childRecalculate')]").all();
    }

    public List<Locator> Adults_Winter() {
        return page.locator("//input[contains(@name,'adultRecalculate')]").all();
    }

    public List<Locator> Seniors_winter() {
        return page.locator("//input[contains(@name,'seniorRecalculate')]").all();
    }

    public List<Locator> chooseFile() {
        return page.locator("//select[contains(@name,'docType')]").all();
    }

    public Locator chooseFile1() {
        return page.locator("(//select[contains(@name,'docType')])[1]");
    }

    public Locator chooseFile2() {
        return page.locator("(//select[contains(@name,'docType')])[2]");
    }

    public Locator chooseFile3() {
        return page.locator("(//select[contains(@name,'docType')])[3]");
    }

    public Locator Adults3_Winter() {
        return page.locator("//input[@name='adultRecalculate3']");
    }

    public Locator Address1() {
        return page.locator("//input[@id='TravelEmployeeAdditionalInfo_address1']");
    }

    public Locator Po_Box() {
        return page.locator("//input[@id='TravelEmployeeAdditionalInfo_pobox']");
    }

    public Locator City() {
        return page.locator("//select[@name='citytype']");
    }

    public Locator Pobox() {
        return page.locator("//input[@name='pobox']");
    }

    public Locator Cover_Auth_Code() {
        return page.locator("//input[@id='TravelEmployeeAdditionalInfo_covernoteno']");
    }

    public Locator Drop_and_drop_Btn() {
        return page.locator("//i[@class='bx bx-cloud-upload']");
    }

    public Locator dropAndDropBtn_file() {
        return page.locator("input[type='file']");
    }

    public List<Locator> fileTypeDropdowns() {
        return page.locator("select").all();
    }

    public List<Locator> fileInputs() {
        return page.locator("//input[@type='file']").all();
    }

    public Locator Upload_Btn() {
        return page.locator("//input[@value='Upload']");
    }

    public Locator Additional_proceed() {
        return page.locator("//input[@value='Proceed']");
    }
}
