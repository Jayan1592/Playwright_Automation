package org.testFunctions;

import org.common.BaseClass;
import org.testng.annotations.Test;

public class Login extends BaseClass {

    @Test(dataProvider = "Login")
    public void loginTest(String username, String password) {
        System.out.println("Running login test with: " + username + " / " + password);

        // Replace below with your real selectors
        page.fill("input[name='username']", username);
        page.fill("input[name='password']", password);
        page.click("button[type='submit']");

        // Simple validation (example: check URL or success message)
        String currentUrl = page.url();
        System.out.println("Landed on: " + currentUrl);

        // Add assertion or validation logic as per your project
    }
}
