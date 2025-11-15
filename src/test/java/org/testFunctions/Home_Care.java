package org.testFunctions;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;

import org.common.BaseClass;
import org.page.Additional_Info_Page;
import org.page.Confirmation_Page;
import org.page.Dashbord_Page;
import org.page.Home_Care_page;
import org.page.Travel_Additional_Info_page;
import org.page.Travel_Basic_Info_Page;
import org.page.Travel_Inbound_Page;
import org.testng.annotations.Test;

import com.microsoft.playwright.FileChooser;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.SelectOption;

public class Home_Care extends BaseClass {


	@Test(dataProvider = "Home_Care")
	public void tc_001(String S_No,String Search_Policy,String Policy_Type,String Customer_Type,String Policyholder,String Policy_code,String appx_value_Building,String Goods,String No_of_Children,String No_Of_Domestic_Servants,
			String PO_Box,String City, String Mode_Of_Pay, String Cash_Type, String Ref_Num, String Bank_Name,
			String Account_Number,String Run_Flag) throws InterruptedException, ClassNotFoundException, IOException {

		Dashbord_Page DB = new Dashbord_Page(page);
		Travel_Basic_Info_Page TBI = new Travel_Basic_Info_Page(page);
		Travel_Additional_Info_page TAI = new Travel_Additional_Info_page(page);
		Confirmation_Page confirmation = new Confirmation_Page(page);
		Travel_Inbound_Page TI=new Travel_Inbound_Page(page);
		Home_Care_page HC =new Home_Care_page(page);
		Additional_Info_Page Addition_info = new Additional_Info_Page(page);

		// Click Underwriting menu
		DB.underWritingMenu().click();


		page.waitForTimeout(1000);
		DB.Home_Care().click();		


		// Policyholder: fill with DB data and press Enter
		TBI.Policyholder().click();

		TBI.Policyholder().fill(get_DB_Data(Policyholder, Policy_code));
		System.out.println(Policy_code);
		page.waitForTimeout(1000);
		TBI.Policyholder().press("Enter");
		
		// Enter No_Of_Domestic_Servants
		HC.Appx_value_of_your_Building().fill(appx_value_Building);
		
		
		// Enter Goods
		HC.Goods().fill(Goods);
		
		// select No of children
		
	//	page.selectOption("(//a[@class='select2-choice'])[2]", "2");
		HC.No_of_childrenDropdown().click();
		page.waitForTimeout(1000); // Optional: avoid if using waitFor
		HC.No_of_childrenOption(No_of_Children).click();

       // selecte No. Of Domestic Servants
		
		HC.No_of_childenDropdown().click();
		page.waitForTimeout(1000);
		HC.No_of_childenOption(No_of_Children).click();
		
		
       // click proceed
		HC.basic_of_proceed().click();
		
		page.waitForTimeout(2000);
		page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Proceed")).first().click();
    
		
		
		// Additional Info 
		HC.Address1().fill("Chennai");
		
		HC.PO_Box().fill(PO_Box);
		
		HC.City().fill(City);
		
		page.getByRole(AriaRole.CELL, new Page.GetByRoleOptions().setName("Is the building Location Same")).getByLabel("Yes").check();
		
		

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

		String[] dropdownOptions = {"ID Copy", "Receipt", "Email"};

		for (int i = 0; i < chooseFileDropdowns.size(); i++) {
			chooseFileDropdowns.get(i).waitFor();
			chooseFileDropdowns.get(i).selectOption(new SelectOption().setLabel(dropdownOptions[i]));
		}



		// Click upload file
		TAI.Upload_Btn().click();

		// Proceed Additional page
		Addition_info.proceed_Additional_page().click();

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