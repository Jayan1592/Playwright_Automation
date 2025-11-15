package org.testFunctions;

import org.common.BaseClass;
import org.page.Dashbord_Page;
import org.page.Login_Page;
import org.testng.annotations.Test;

public class Claim_Login extends BaseClass {

    public static String Loginuser;
    public static String Loginuser_password;
    public static String Login_User_Name;

    @Test(dataProvider = "Claim_Login", dataProviderClass = org.common.BaseClass.class)
    public void tc_001(String S_No, String Username, String Password_Query, String User_Profile_Name, String Password_Query_Coloumn, String Run_Flag)
            throws Exception {

        // Navigate to the application URL
        page.navigate(currentUrl);

        // Initialize page objects
        Login_Page loginPage = new Login_Page(page);
        Dashbord_Page dashboardPage = new Dashbord_Page(page);

        // Fill in username
        
        loginPage.username_Field().fill(Username);
        Loginuser = loginPage.username_Field().inputValue();
        System.out.println("Entered Username: " + Loginuser);

        // Fetch encrypted password from DB using query
        String password_Query = "SELECT USER_NAME, PKG_USER_PASSWORD.FN_DECRYPT_PASSWORD(USER_ID) USER_PASSWORD FROM m_user WHERE USER_ID = '" + Loginuser + "'";
        Loginuser_password = get_DB_Data(password_Query, "USER_PASSWORD");


        // Fill in decrypted password
        loginPage.password_Field().fill(Loginuser_password);
       

        // Click login button
        loginPage.login_Button().click();

        // Wait for dashboard to load and fetch profile name
        dashboardPage.get_user_Name().waitFor(); // Wait for visibility
        Login_User_Name = dashboardPage.get_user_Name().innerText();

        // Print the profile name
        System.out.println("Logged in User Profile: " + Login_User_Name);

        // Optional: Assertion (can be uncommented as needed)
        // Assert.assertEquals(Login_User_Name.trim(), User_Profile_Name.trim(), "User profile name mismatch.");
    }
}


