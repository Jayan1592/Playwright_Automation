package org.testFunctions;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;

import org.common.BaseClass;
import org.page.Confirmation_Page;
import org.page.Dashbord_Page;
import org.page.Travel_Additional_Info_page;
import org.page.Travel_Basic_Info_Page;
import org.page.Travel_Inbound_Page;
import org.testng.annotations.Test;

import com.microsoft.playwright.FileChooser;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.SelectOption;
import com.microsoft.playwright.options.WaitForSelectorState;

public class Travel_Inbound extends BaseClass{
	@Test(dataProvider = "Travel_Inbound")
	public void tc_001(String S_No, String Policy_Type, String Customer_Type, String Policyholder,String Policy_code, String Mobile_Number,
			String Trip_Type, String Arrival_days, String Adult_Count, String Children_Count, String Senior_Count,
			String Business_Source, String FAC, String childrens_Name, String adult_Name, String senior_Name,
			String City, String PoBox, String Mode_Of_Pay, String Cash_Type, String Ref_Num, String Bank_Name,
			String Account_Number, String Run_Flag) throws InterruptedException, ClassNotFoundException, IOException {

		Dashbord_Page DB = new Dashbord_Page(page);
		Travel_Basic_Info_Page TBI = new Travel_Basic_Info_Page(page);
		Travel_Additional_Info_page TAI = new Travel_Additional_Info_page(page);
		Confirmation_Page confirmation = new Confirmation_Page(page);
		Travel_Inbound_Page TI=new Travel_Inbound_Page(page);

		// Click Underwriting menu
		DB.underWritingMenu().click();

		page.waitForTimeout(1000);
		DB.Travel_care_inbound().click();


		// Policyholder: fill with DB data and press Enter
		TBI.Policyholder().click();
		//String dbData = get_DB_Data(Policyholder, Policy_code);  // Make sure this method is available
		TBI.Policyholder().fill(get_DB_Data(Policyholder, Policy_code));
		System.out.println(Policy_code);
		page.waitForTimeout(1000);
		TBI.Policyholder().press("Enter");

		// Select Passport Number
		page.waitForTimeout(2000); // Optional wait, ideally replace with condition
		TI.Passport_Number().waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
		TI.Passport_Number().fill(""); // Clear existing text
		TI.Passport_Number().fill("A1234567"); // Or use a variable

		// Select Traveling From (Dropdown)
		TI.Traveling_From().waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
		TI.Traveling_From().click(); // Optional, not always required before select

		TI.Traveling_From().selectOption(new SelectOption().setLabel("India"));
		


		// Arrival days
		TBI.Arrivel_In_day().fill(Arrival_days);

		// Adults count
		TBI.Travelers_Adults().selectOption(Adult_Count);

		// Children Count
		page.waitForTimeout(1000);
		TBI.Travelers_Children().selectOption(Children_Count);

		// Senior Count
		page.waitForTimeout(1000);
		TBI.Travelers_seniors().selectOption(Senior_Count);

		// Select business source
		page.waitForTimeout(1000);
		TBI.Business_Source().selectOption(Business_Source);

		// Click Proceed
		TBI.Basic_Info_Proceed().click();
		
		page.waitForTimeout(2000);
		
		// Get Quote Number
				page.waitForTimeout(1000);
				String Quotenumber = TBI.Get_quote_Number().textContent();
				System.out.println("Quote Number: " + Quotenumber);
				
				
		 page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Proceed")).click();
		

			int children = Integer.parseInt(Children_Count);
			int adult = Integer.parseInt(Adult_Count);
			int senior = Integer.parseInt(Senior_Count);
			int Total_Traveler = children + adult + senior;
			System.out.println("Total Traveler count: " + Total_Traveler);
			page.waitForSelector("input[name^='childName']");

			int fieldIndex = 0;

			// === CHILDREN ===
			for (int i = 1; i <= children; i++) {
			    TAI.Childname_list().get(fieldIndex).fill("Child");

			    // Select Relation
			    TAI.Child_Relation_List().get(fieldIndex).click();
			    TAI.Child_Relation_List().get(fieldIndex).type("Son");
			    TAI.Child_Relation_List().get(fieldIndex).press("Enter");

			    // Select Gender
			    TAI.Child_Gender_List().get(fieldIndex).click();
			    TAI.Child_Gender_List().get(fieldIndex).type("Male");
			    TAI.Child_Gender_List().get(fieldIndex).press("Enter");

			    // Enter DOB
			    TAI.child_Dob_list().get(fieldIndex).fill("01/01/2010");

			    // Select Nationality
			    TAI.Child_Nationality_list().get(fieldIndex).click();
			    TAI.Child_Nationality_list().get(fieldIndex).type("Australia");
			    TAI.Child_Nationality_list().get(fieldIndex).press("Enter");

			    // Enter Passport Number
			    TAI.child_passport().get(fieldIndex).fill("C12345" + i);

			    

			    fieldIndex++;
			}

			// === ADULTS ===
			fieldIndex = 0;

			for (int i = 1; i <= adult; i++) {
			    TAI.Adults_List().get(fieldIndex).fill(adult_Name + i);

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

			// === SENIORS ===
			fieldIndex = 0;

			for (int i = 1; i <= senior; i++) {
			    TAI.Seniors_List().get(fieldIndex).fill(senior_Name + i);

			    TAI.Seniors_Relation_List().get(fieldIndex).click();
			    TAI.Seniors_Relation_List().get(fieldIndex).type("HUSBAND");
			    TAI.Seniors_Relation_List().get(fieldIndex).press("Enter");

			    TAI.Seniors_Gender_List().get(fieldIndex).click();
			    TAI.Seniors_Gender_List().get(fieldIndex).type("Male");
			    TAI.Seniors_Gender_List().get(fieldIndex).press("Enter");

			    TAI.seniors_Dob_list().get(fieldIndex).fill("01/01/1960");

			    TAI.Seniors_Nationality_List().get(fieldIndex).click();
			    TAI.Seniors_Nationality_List().get(fieldIndex).type("Australia");
			    TAI.Seniors_Nationality_List().get(fieldIndex).press("Enter");

			    TAI.Senior_passport().get(fieldIndex).fill("S12345" + i);

			    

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
	      
			

			// Scroll and Click the Drop Zone
			TAI.Drop_and_drop_Btn().scrollIntoViewIfNeeded();

			// Click the upload button and handle file chooser
			FileChooser fileChooser = page.waitForFileChooser(() -> page.locator("button[title='Upload file']").click());

			// Correct file paths using project directory (cross-platform safe)
			Path[] filesToUpload = {
					Paths.get(System.getProperty("user.dir"), "Upload_Files", "Civil ID.png"),
					Paths.get(System.getProperty("user.dir"), "Upload_Files", "Medical.pdf"),
					Paths.get(System.getProperty("user.dir"), "Upload_Files", "Passport.pdf")
			};

			// Upload the files
			fileChooser.setFiles(filesToUpload);

			List<Locator> chooseFileDropdowns = Arrays.asList(
					TAI.chooseFile1(), TAI.chooseFile2(), TAI.chooseFile3()
					);

			String[] dropdownOptions = {"ID Copy", "Medical Report", "Passport"};

			for (int i = 0; i < chooseFileDropdowns.size(); i++) {
				chooseFileDropdowns.get(i).waitFor();
				chooseFileDropdowns.get(i).selectOption(new SelectOption().setLabel(dropdownOptions[i]));
			}

			// Click upload file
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

       page.pause();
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
