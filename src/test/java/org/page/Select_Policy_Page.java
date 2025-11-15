package org.page;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class Select_Policy_Page {

	Page page;

	public Select_Policy_Page(Page page) {
		this.page = page;
	}

	public Locator get_Quote_Number() {
		return page.locator("tbody tr:nth-child(2) td:nth-child(2)");
	}

	public Locator road_side_cover_radio_Btn_silver() {
		return page.locator("(//img[@id='rateChk'])[1]");
	}

	public Locator Road_side_cover_radio_Btn_Gold() {
		return page.locator("(//img[@id='rateChk'])[2]");
	}

	public Locator personal_accident_benefit_cover_radio_Btn() {
		return page.locator("(//img[@id='rateChk'])[3]");
	}

	public Locator Riot_Strike_Storms_Flood_radio_Btn_silver() {
		return page.locator("(//img[@id='rateChk'])[4]");
	}

	public Locator Riot_Strike_Storms_Flood_radio_Btn_Gold() {
		return page.locator("(//img[@id='rateChk'])[5]");
	}

	public Locator Riot_Strike_Storms_Flood_radio_Btn_platinum() {
		return page.locator("(//img[@id='rateChk'])[6]");
	}

	public Locator Replacement_Hire_Car_Radio_Btn_Silver() {
		return page.locator("(//img[@id='rateChk'])[7]");
	}

	public Locator Replacement_Hire_Car_Radio_Btn_Gold() {
		return page.locator("(//img[@id='rateChk'])[8]");
	}

	public Locator Replacement_Hire_Car_Radio_Btn_platinum() {
		return page.locator("(//img[@id='rateChk'])[9]");
	}

	public Locator Windshield_Damage_radio_Btn_Silver() {
		return page.locator("(//img[@id='rateChk'])[10]");
	}

	public Locator Windshield_Damage_radio_Btn_Gold() {
		return page.locator("(//img[@id='rateChk'])[11]");
	}

	public Locator Windshield_Damage_radio_Btn_platinum() {
		return page.locator("(//img[@id='rateChk'])[12]");
	}

	public Locator Elite_Roadside_Assistance_raio_Btn_TP() {
		return page.locator("(//img[@id='rateChk'])[13]");
	}

	public Locator Comprehensive_Insurance_radio_Btn_Silver() {
		return page.locator("(//img[@id='rateChk'])[14]");
	}

	public Locator Comprehensive_Insurance_radio_Btn_Gold() {
		return page.locator("(//img[@id='rateChk'])[15]");
	}

	public Locator Comprehensive_Insurance_radio_Btn_Platinum() {
		return page.locator("(//img[@id='rateChk'])[16]");
	}

	public Locator Add_discount_loading_silver() {
		return page.locator("(//input[@name='additionalCharges'])[1]");
	}

	public Locator Add_discount_loading_Gold() {
		return page.locator("(//input[@name='additionalCharges'])[2]");
	}

	public Locator Add_discount_loading_Platinum() {
		return page.locator("(//input[@name='additionalCharges'])[3]");
	}

	public Locator Add_discount_loading_TP() {
		return page.locator("(//input[@name='additionalCharges'])[4]");
	}

	public Locator Get_Net_Premium_silver() {
		return page.locator("//*[text()='Net Premium']//following::div[1]");
	}

	public Locator Back_Btn() {
		return page.locator("//input[@value='Back']");
	}

	public Locator Proceed_Btn_Silver() {
		return page.locator("(//input[@value='Proceed'])[1]");
	}

	public Locator Proceed_Btn_Gold() {
		return page.locator("(//input[@value='Proceed'])[2]");
	}

	public Locator Proceed_Btn_Platinum() {
		return page.locator("(//input[@value='Proceed'])[3]");
	}

	public Locator Proceed_Btn_TP() {
		return page.locator("(//input[@value='Proceed'])[3]");
	}
} 
