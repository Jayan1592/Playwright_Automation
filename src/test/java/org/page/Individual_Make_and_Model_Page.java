package org.page;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class Individual_Make_and_Model_Page {
  
  private final Page page;

  public Individual_Make_and_Model_Page(Page page) {
    this.page = page;
  }

  public Locator Do_Not_Have_Chassis_Number_Click_Btn() {
    return page.locator("//div[@id='chassisDiv']//a[text()='click here'], //a[@onclick='handleForgotChassis()']");
  }

  public Locator Choose_Model_Year_option() {
    return page.locator("(//div[@class='nav-btn-section mt-20 mb-20'])[1], //div[@id='div1']//div[@class='nav-btn-section mt-20 mb-20']");
  }

  public Locator Model_More_Year_Arrow_Btn() {
    return page.locator("//*[@id='toggle-btn'], (//button[@id='toggle-btn'])[1]");
  }

  public Locator Choose_Model_Year_Dropdown() {
    return page.locator("//*[@id='inputState'], (//select[@id='inputState'])[1]");
  }

  public Locator Modal_Year_Next_Btn() {
    return page.locator("(//*[normalize-space() ='Next'])[1], (//div[@class='col-md-2 mb-10 pl-0'])[1]");
  }

  public Locator choose_Make_Option() {
    return page.locator("//div[@id='makeButtons'], (//div[@id='makeButtons'])[1]");
  }

  public Locator choose_Make_dropdown() {
    return page.locator("//select[@id='makeDropdown'], (//select[@id='makeDropdown'])[1]");
  }

  public Locator Make_Next_Btn() {
    return page.locator("(//*[normalize-space() ='Next'])[3], (//div[@class='col-md-2 mb-10 pl-0'])[2]");
  }

  public Locator Choose_Model_Option() {
    return page.locator("//div[@id='modelButtons'], (//div[@id='modelButtons'])[1]");
  }

  public Locator Model_arrow_Btn() {
    return page.locator("//span[@id='arrow2']//i[@class='bx bx-chevron-down'], (//i[@class='bx bx-chevron-down'])[1]");
  }

  public Locator Choose_Model_dropdown() {
    return page.locator("//select[@id='modelDropdown'], (//select[@id='modelDropdown'])[1]");
  }

  public Locator Model_Next_Btn() {
    return page.locator("(//*[normalize-space() ='Next'])[5], (//div[@class='col-md-2 mb-10 pl-0'])[3]");
  }

  public Locator Choose_Trim_option() {
    return page.locator("//div[@id='trimButtons'], (//div[@id='trimButtons'])[1]");
  }

  public Locator Trim_arrow_Btn() {
    return page.locator("(//i[@class='bx bx-chevron-down'])[2], //span[@id='arrow3']//i[@class='bx bx-chevron-down']");
  }

  public Locator Trim_dropdown() {
    return page.locator("//select[@id='trimDropdown'], (//select[@id='trimDropdown'])[1]");
  }

  public Locator Trim_Next_Btn() {
    return page.locator("(//*[normalize-space() ='Next'])[7], (//div[@class='col-md-2 mb-10 pl-0'])[4]");
  }

  public Locator choose_Body_Type_Option() {
    return page.locator("//div[@id='bodyTypeButtons'], (//div[@id='bodyTypeButtons'])[1]");
  }

  public Locator Choose_Engine_Size_option() {
    return page.locator("//div[@id='engineSizeButtons'], (//div[@id='engineSizeButtons'])[1]");
  }
}
