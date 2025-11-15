package org.testFunctions;

import java.io.IOException;

import org.common.BaseClass;
import org.page.Claim_Dashboard;
import org.page.Claim_Details_Page;
import org.page.Claim_Information_Page;
import org.testng.annotations.Test;

public class Motor_Claim extends BaseClass {

    public static String ClaimNumber;

    @Test(dataProvider = "Motor_Claim")
    public void tc_001(String S_No,
                       String Search_Policy,
                       String Claim_Policy_Number,
                       String Policy_Number_Coloumn,
                       String Accident_Type,
                       String Nature_of_Loss,
                       String Cause_of_Loss,
                       String Police_Ref_No_First,
                       String Police_Ref_No_second,
                       String Location,
                       String Party_Type,
                       String Party_Ref_NO,
                       String Damage,
                       String Cover,
                       String Deductible,
                       String Owner_Name,
                       String Owner_National_Id,
                       String Driver_Name,
                       String Driver_National_Id,
                       String Driver_DOB,
                       String Gender,
                       String Nationality,
                       String Occupation,
                       String Mobile_No,
                       String Manufactured_Year,
                       String Registration_No,
                       String Make,
                       String Model,
                       String Body,
                       String Usage,
                       String First_Regn_Date,
                       String Initial_Estimate_Code,
                       String Billing_Account,
                       String Initial_Estimate_Amount,
                       String Run_Flag) throws ClassNotFoundException, IOException {

      

            Claim_Dashboard CD = new Claim_Dashboard(page);
            Claim_Information_Page CI = new Claim_Information_Page(page);
            Claim_Details_Page CDP = new Claim_Details_Page(page);

            // Click policy radio button
            CD.Policy_Search_Radio_Btn().click();

            // Select search type from dropdown
            CD.Global_Search().selectOption(Search_Policy);

            // Enter policy number in search box
            CD.Search_value_TextBox().fill(get_DB_Data(Claim_Policy_Number, Policy_Number_Coloumn));
            CD.Search_value_TextBox().press("Tab");

            // Fetch policy number
            String Policy_Number = CD.Search_value_TextBox().inputValue();
            System.out.println("Fetched Policy Number: " + Policy_Number);

            // Click search icon
            CD.Search_Icon().click();

            // Get policy start date
            String Policy_start_date = CD.Policy_From_Date().textContent().substring(0, 16);
            System.out.println("Policy From Date: " + Policy_start_date);

            // Get policy end date
            String Policy_End_date = CD.Policy_To_Date().textContent().substring(0, 16);
            System.out.println("Policy End Date: " + Policy_End_date);

            // Click three-dot button
            CD.Three_Dot_Btn().click();

            // Click register claim button
            CD.Register_Claim_Btn().click();

           
        }
    }


