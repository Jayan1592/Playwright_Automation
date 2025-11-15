package org.testFunctions;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;

import org.common.BaseClass;
import org.page.Confirmation_Page;
import org.page.Dashbord_Page;
import org.page.PAB_Page;
import org.page.Travel_Additional_Info_page;
import org.page.Travel_Basic_Info_Page;
import org.testng.annotations.Test;

import com.microsoft.playwright.FileChooser;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.SelectOption;
import com.microsoft.playwright.options.WaitForSelectorState;

public class PAB extends BaseClass{

	@Test(dataProvider = "PAB")
	public void tc_001(String S_No, String Policy_Type, String Customer_Type, String Policyholder,String Policy_code, String Mobile_Number,
			String Insurance_Type,String No_of_Adult,String Business_source,String City, String PoBox, String Mode_Of_Pay, String Cash_Type, String Ref_Num, String Bank_Name,
			String Account_Number,String Run_Flag) throws InterruptedException, ClassNotFoundException, IOException {

		Dashbord_Page DB = new Dashbord_Page(page);
		Travel_Basic_Info_Page TBI = new Travel_Basic_Info_Page(page);
		Travel_Additional_Info_page TAI = new Travel_Additional_Info_page(page);
		Confirmation_Page confirmation = new Confirmation_Page(page);
		
		
		
		PAB_Page PAB=new PAB_Page(page);

		// Click Underwriting menu
		DB.underWritingMenu().click();


		// Slecte PAB
		DB.PAB().waitFor();
		DB.PAB().click();

		// Get and print customer type text
		String customer = PAB.Customer_Type().innerText();
		System.out.println("Customer Type is: " + customer);

		// Policyholder: fill with DB data and press Enter
		TBI.Policyholder().click();

		TBI.Policyholder().fill(get_DB_Data(Policyholder, Policy_code));
		System.out.println(Policy_code);
		page.waitForTimeout(1000);
		TBI.Policyholder().press("Enter");
        
		
		//Enter Mobile NUmber
        PAB.MobileNo().type(Mobile_Number);
        
        
        // select by Insurance type  

        PAB.Insurance_type().selectOption(new SelectOption().setLabel(Insurance_Type));
        
        // select by No of Adults
        PAB.No_Of_adult().selectOption(new SelectOption().setLabel(No_of_Adult));
        
        
        // select by Business Source
        PAB.Business_Source().scrollIntoViewIfNeeded();
        PAB.Business_Source().selectOption(new SelectOption().setLabel(Business_source));
        
        // click Proceed
        PAB.Basic_info_proceed().scrollIntoViewIfNeeded();
        PAB.Basic_info_proceed().click();
        
        // select Cover
        
        page.waitForTimeout(4000);
        PAB.Basic_Cover_proceed().scrollIntoViewIfNeeded();
        PAB.Basic_Cover_proceed().click();
    
        page.waitForTimeout(3000);
        int adult = Integer.parseInt(No_of_Adult);
        

		// === ADULTS ===
		int fieldIndex = 0;

		for (int i = 1; i <= adult; i++) {
		    TAI.Adults_List().get(fieldIndex).fill("Adults" + i);

		    TAI.adults_Relation_List().get(fieldIndex).click();
		    TAI.adults_Relation_List().get(fieldIndex).type("Spouse");
		    TAI.adults_Relation_List().get(fieldIndex).press("Enter");

		    TAI.Adults_Gender_List().get(fieldIndex).click();
		    TAI.Adults_Gender_List().get(fieldIndex).type("Female");
		    TAI.Adults_Gender_List().get(fieldIndex).press("Enter");

		    TAI.adults_Dob_List().get(fieldIndex).fill("01/01/1990");

		    TAI.Adults_Nationlity_List().get(fieldIndex).click();
		    TAI.Adults_Nationlity_List().get(fieldIndex).type("Australia");
		    TAI.Adults_Nationlity_List().get(fieldIndex).press("Enter");

		    TAI.Adults_passport().get(fieldIndex).fill("A12345" + i);

		   

		    fieldIndex++;
		}
		
		
		TAI.Address1().waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
		TAI.Address1().scrollIntoViewIfNeeded();
		TAI.Address1().type(City);
		
		// Select City
		TAI.City().waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
		TAI.City().scrollIntoViewIfNeeded();
		TAI.City().selectOption(new SelectOption().setLabel(City));

		// Fill PoBox if not empty
		if (PoBox != null && !PoBox.trim().isEmpty()) {
		    TAI.Pobox().waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.ATTACHED));
		    TAI.Pobox().fill(""); // clear existing
		    TAI.Pobox().fill(PoBox);
		}
		 page.locator("#TravelEmployeeAdditionalInfo_geoArea").selectOption("1001");
		
        page.waitForTimeout(2000);
		// Scroll and Click the Drop Zone
		TAI.Drop_and_drop_Btn().scrollIntoViewIfNeeded();

		// Click the upload button and handle file chooser
		FileChooser fileChooser = page.waitForFileChooser(() -> page.locator("button[title='Upload file']").click());
        
		// Correct file paths using project directory (cross-platform safe)
		Path[] filesToUpload = {
				Paths.get(System.getProperty("user.dir"), "Upload_Files", "Civil ID.png"),
			
		};
		
		

		// Set the files to upload
		fileChooser.setFiles(filesToUpload);

		// List of dropdown Locators
		List<Locator> chooseFileDropdowns = Arrays.asList(
		    TAI.chooseFile1()
		   
		);

		// Select "National ID" in each dropdown
		for (Locator dropdown : chooseFileDropdowns) {
		    dropdown.waitFor(new Locator.WaitForOptions().setTimeout(10000)); // wait up to 10 sec
		    dropdown.selectOption(new SelectOption().setLabel("National ID"));
		}

		// Click the Upload button
		TAI.Upload_Btn().waitFor(new Locator.WaitForOptions().setTimeout(10000));
		TAI.Upload_Btn().click();

		
	
		
		// Click Proceed
		TAI.Additional_proceed().waitFor();
		TAI.Additional_proceed().click();
		

		// Gross Premium Amount
		String gross = confirmation.Gross_Premium_amount().innerText().replaceAll("\\s+", " ").trim();
		System.out.println("Gross Premium     : " + gross);

		String discount = confirmation.Discounts_amount().innerText().replaceAll("\\s+", " ").trim();
		System.out.println("Discount          : " + discount);

		String loading = confirmation.Loading_amount().innerText().replaceAll("\\s+", " ").trim();
		System.out.println("Loading           : " + loading);

		String fee = confirmation.Fees_Charges_amount().innerText().replaceAll("\\s+", " ").trim();
		System.out.println("Fees/Charges      : " + fee);

		String tax = confirmation.Taxes_amount().innerText().replaceAll("\\s+", " ").trim();
		System.out.println("Taxes             : " + tax);

		String total = confirmation.Total_Premium_amount().innerText().replaceAll("\\s+", " ").trim();
		System.out.println("Total Premium     : " + total);

		String net = confirmation.Net_Premium_amount().innerText().replaceAll("\\s+", " ").trim();
		System.out.println("Net Premium       : " + net);

		confirmation.Finalize_Quote_Btn().waitFor();
		confirmation.Finalize_Quote_Btn().click();

		// Handle new tab
		//    Page newPage = context.pages().get(1);
		// Replace with your real selector
		page.waitForTimeout(2000);
		confirmation.Continue_Btn().click();



		// Switch back to parent tab
		page.bringToFront();
		String quote = confirmation.Quote_No().innerText().replaceAll("\\s+", " ").trim();
		System.out.println("Quotation Number: " + quote);

		String assured = confirmation.Assured_Name().innerText().replaceAll("\\s+", " ").trim();
		System.out.println("Assured Name: " + assured);

		String quoteFrom = confirmation.Quote_From_Date().innerText().replaceAll("\\s+", " ").trim();
		System.out.println("Quote From Date: " + quoteFrom);

		String quoteTo = confirmation.Quote_To_Date().innerText().replaceAll("\\s+", " ").trim();
		System.out.println("Quote To Date: " + quoteTo);

		page.waitForTimeout(2000);
		Locator modeOfPayDropdown = confirmation.Mode_of_Pay();
		modeOfPayDropdown.selectOption(new SelectOption().setLabel(Mode_Of_Pay));



		if (Mode_Of_Pay.equalsIgnoreCase("Cash")) {
		    // Select Mode of Pay
		    confirmation.Mode_of_Pay().selectOption(new SelectOption().setLabel(Mode_Of_Pay));
		    page.waitForTimeout(1000); // small delay for UI transition

		    // Open popup and handle new Page
		    Page cashPage = page.waitForPopup(() -> confirmation.cash_Analysis_Button().click());

		    // Wait and click Add button in popup
		    Locator addButton = cashPage.locator("//input[@id='addBtn'] | //input[@name='add']");
		    addButton.waitFor(new Locator.WaitForOptions().setTimeout(10000));
		    addButton.click();

		    // Wait and select Cash Type
		    Locator cashTypeDropdown = cashPage.locator("#cashType1");
		    cashTypeDropdown.waitFor(new Locator.WaitForOptions().setTimeout(10000));
		    cashTypeDropdown.selectOption(new SelectOption().setLabel(Cash_Type));

		    // Fill Cash/Cheque details
		    if (Cash_Type.equalsIgnoreCase("CHEQUE")) {
		        confirmation.fillChequeDetails(Ref_Num, Bank_Name, Account_Number, net);
		    } else {
		        cashPage.waitForTimeout(1000); // wait before typing
		        cashPage.locator("//*[contains(@id,'amount1')]").type(total);
		    }

		    // Click Save and capture success message
		    Confirmation_Page confirmation1 = new Confirmation_Page(cashPage);
		    confirmation1.saveButton().click();

		    confirmation1.saveSuccessMessage().waitFor(new Locator.WaitForOptions().setTimeout(10000));
		    String successMessage = confirmation1.saveSuccessMessage().textContent().trim();
		    System.out.println("Success message: " + successMessage);

		    // Close popup and return to parent page
		    cashPage.close();

		} else if (Mode_Of_Pay.equalsIgnoreCase("Credit")) {
		    confirmation.insured_Billing_Account_Dropdown().selectOption(new SelectOption().setIndex(1));
		}

		// Approve Policy
		confirmation.Approve_Policy_Button().click();

		// Retrieve and print Policy Number
		confirmation.get_policy_Number().waitFor(new Locator.WaitForOptions().setTimeout(10000));
		String policyNumber = confirmation.get_policy_Number().textContent().trim();
		System.out.println("Policy Number is: " + policyNumber);

		// Retrieve and verify Assured Customer Name
		confirmation.Get_Assured_Name().waitFor();
		String assuredCustomerName = confirmation.Get_Assured_Name().textContent().trim();
		System.out.println("Assured Customer Name is: " + assuredCustomerName);

		if (assuredCustomerName.equalsIgnoreCase(assured)) {
		    System.out.println("Assured Customer name Verification Passed");
		} else {
		    throw new AssertionError("Assured Customer name Verification Failed");
		}

		// Retrieve and print Policy Period
		confirmation.get_Policy_From_Date().waitFor();
		String policyFromDate = confirmation.get_Policy_From_Date().textContent().trim();
		System.out.println("Policy Start Date is: " + policyFromDate);

		confirmation.get_Policy_To_Date().waitFor();
		String policyToDate = confirmation.get_Policy_To_Date().textContent().trim();
		System.out.println("Policy End Date is: " + policyToDate);
		
		

	}
}