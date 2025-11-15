package org.testFunctions;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;

import org.common.BaseClass;
import org.common.BasicFunctions;
import org.page.Additional_Info_Page;
import org.page.Confirmation_Page;
import org.page.Dashbord_Page;
import org.page.Select_Policy_Page;
import org.page.Travel_Additional_Info_page;
import org.page.Vehicle_Info_Page;
import org.testng.annotations.Test;

import com.microsoft.playwright.FileChooser;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.SelectOption;

public class Motor_Individual extends BaseClass {

	@SuppressWarnings("deprecation")
	@Test(dataProvider = "Motor_Individual")
	public void tc_001(String S_No, String Policy_Type, String Chassis_number, String Customer_Type,
			String Policyholder, String Policy_code, String Make, String Model, String Year_of_Manufacture,
			String Sum_Insured, String Body_Type, String Vehicle_Usage, String No_of_Cylinders,
			String Geographical_Area, String Seating_Capacity, String Passenger_PAB_No, String Original_Vehicle_Value,
			String Driver_DOB, String First_Registration_Year, String Business_Source, String Chassis_No,
			String Engine_No, String Plate_No, String PO_Box, String City, String Occupation,
			String Nationality, String Mode_Of_Pay, String Cash_Type, String Ref_Num, String Bank_Name,
			String Account_Number, String Run_Flag) throws InterruptedException, ClassNotFoundException, IOException {

		Dashbord_Page DB = new Dashbord_Page(page);  // Pass Playwright Page objec
		Vehicle_Info_Page vehicle_info = new Vehicle_Info_Page(page);
		Additional_Info_Page Addition_info = new Additional_Info_Page(page);
		Travel_Additional_Info_page TAI = new Travel_Additional_Info_page(page);
		Confirmation_Page confirmation = new Confirmation_Page(page);


		// Click Underwriting menuS
		DB.underWritingMenu().click();

		// Click Motor Individual
		DB.Motor_individual().click();

		// Fill chassis number and click search
		vehicle_info.chassis_number().fill(Chassis_number);
		vehicle_info.chassis_Search_Btn().click();

		// Wait briefly for customer type to update
		page.waitForTimeout(2000);

		// Get and print customer type text
		String customer = vehicle_info.Customer_Type().textContent();
		System.out.println("Customer Type is: " + customer);

		// Policyholder: fill with DB data and press Enter
		vehicle_info.policyholder().click();
		
		//String dbData = get_DB_Data(Policyholder, Policy_code);  // Make sure this method is available
		vehicle_info.policyholder().fill(get_DB_Data(Policyholder, Policy_code));
		System.out.println(Policy_code);
		page.waitForTimeout(2000);
		vehicle_info.policyholder().press("Enter");

		// Select Make from dropdown
		vehicle_info.Make().selectOption(new SelectOption().setLabel(Make));

		// Select Model from dropdown
		page.waitForTimeout(2000);
		vehicle_info.Model().selectOption(new SelectOption().setLabel(Model));

		// Year of Manufacture
		vehicle_info.Year_of_Manufacture().fill(Year_of_Manufacture);

		// Sum Insured - clear field and enter new value
		vehicle_info.Sum_insured().click();
		vehicle_info.Sum_insured().fill("");
		vehicle_info.Sum_insured().type(Sum_Insured);
		vehicle_info.Sum_insured().press("Enter");

		// Body Type selection

		vehicle_info.Body_type().selectOption(new SelectOption().setLabel(Body_Type));
		
		// Vehicle Usage
		page.waitForTimeout(2000);
		vehicle_info.Vehicle_usage().selectOption(new SelectOption().setLabel(Vehicle_Usage));

		// No of Cylinders
		vehicle_info.No_of_Cyliders().click();
		page.waitForTimeout(1000);
		vehicle_info.No_of_Cyliders_search().fill(No_of_Cylinders);
		vehicle_info.No_of_Cyliders_search().press("Enter");


		// Geographical Area select by visible text (label)
		page.waitForTimeout(2000);
		vehicle_info.Geographical_Area().selectOption(new SelectOption().setIndex(0));
		page.waitForTimeout(2000);
		vehicle_info.Geographical_Area().selectOption(new SelectOption().setLabel(Geographical_Area));

		// Seating Capacity
		vehicle_info.Seating_Capacity().fill(Seating_Capacity);
		vehicle_info.Seating_Capacity().press("Enter");

		// Passenger PAB No - clear and enter
		vehicle_info.Passenger_PAB_No().click();
		vehicle_info.Passenger_PAB_No().fill("");
		page.waitForTimeout(1000);
		vehicle_info.Passenger_PAB_No().type(Passenger_PAB_No);
		vehicle_info.Passenger_PAB_No().press("Enter");

		// Driver DOB
		vehicle_info.Driver_DOB().fill(Driver_DOB);
		vehicle_info.Driver_DOB().press("Enter");

		// First Registration Year
		vehicle_info.First_Registration_Year().fill(First_Registration_Year);
		vehicle_info.First_Registration_Year().press("Enter");

		// Policy Start Date example
		        String policyStartDate = "05/07/2024 00:00";
		        vehicle_info.Policy_Start_Date().click();
		        vehicle_info.Policy_Start_Date().fill("");
		        page.waitForTimeout(1000);
		        vehicle_info.Policy_Start_Date().type(policyStartDate);
		        vehicle_info.Policy_Start_Date().press("Enter");

		// Business Source dropdown select


		vehicle_info.Business_Source().selectOption(new SelectOption().setLabel(Business_Source));

		// Proceed button click
		page.waitForTimeout(2000);

		vehicle_info.Vehicle_info_Proceed().click();

		// Select Policy Page object
		Select_Policy_Page select_policy = new Select_Policy_Page(page);


		// Get Silver premium text
		String silverPremium = select_policy.Get_Net_Premium_silver().textContent().replaceAll("\\s+", " ").trim();
		System.out.println("Silver Premium     : " + silverPremium);
 
		 page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Proceed")).nth(3).click();
		
		

		// Click Proceed Btn Silver

		//select_policy.Proceed_Btn_Silver().click();

		// Additional Info Page


		page.waitForTimeout(2000);
		if (Chassis_No.equals("Random")) {
			String chassisNumber = BasicFunctions.generateChassisNumber();
			Addition_info.Additional_page_Chassis_No().fill(chassisNumber);
			System.out.println("Entered Chassis Number: " + chassisNumber);
		} else {
			Addition_info.Additional_page_Chassis_No().click();
			Addition_info.Additional_page_Chassis_No().fill(Chassis_No);
			Addition_info.Additional_page_Chassis_No().press("Enter");
		}

		Addition_info.Engine_No_Field().click();
		Addition_info.Engine_No_Field().fill(Engine_No);
		Addition_info.Engine_No_Field().press("Enter");

		Addition_info.Plate_No_Field().click();
		Addition_info.Plate_No_Field().fill(Plate_No);
		Addition_info.Plate_No_Field().press("Enter");

		page.waitForTimeout(2000);

		Addition_info.PO_Box_Field().fill(PO_Box);
		Addition_info.PO_Box_Field().press("Enter");

		page.waitForTimeout(2000);

		Addition_info.City_Field().selectOption(new SelectOption().setLabel(City));
		// Occupation_Field

		Addition_info.Occupation_Field().selectOption(new SelectOption().setLabel(Occupation));
		// Nationality

		Addition_info.Nationlity_Field().selectOption(new SelectOption().setLabel(Nationality));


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

		String[] dropdownOptions = {"Civil Id 1", "Vehicle Registration 1", "Civil Id 2"};

		for (int i = 0; i < chooseFileDropdowns.size(); i++) {
			chooseFileDropdowns.get(i).waitFor();
			chooseFileDropdowns.get(i).selectOption(new SelectOption().setLabel(dropdownOptions[i]));
		}



		// Click upload file
		TAI.Upload_Btn().click();

		// Proceed Additional page
		Addition_info.proceed_Additional_page().click();
		
		 page.pause();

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

		String deductible = confirmation.Deductible_amount().innerText().replaceAll("\\s+", " ").trim();
		System.out.println("Deductible        : " + deductible);

		String net = confirmation.Net_Premium_amount().innerText().replaceAll("\\s+", " ").trim();
		System.out.println("Net Premium       : " + net);

      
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
