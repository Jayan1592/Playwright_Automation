package org.page;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class Login_Page {

    private final Page page;

    public Login_Page(Page page) {
        this.page = page;
    }

    // Customer login
    public Locator customer_Btn() {
        return page.locator("(//li[@class='resp-tab-item'])[1]");
    }

    // Employee login
    public Locator Employee_Btn() {
        return page.locator("(//*[contains(text(),'Employee')])[1]");
    }

    // Agent/Broker login
    public Locator Agent_Broker_Btn() {
        return page.locator("(//li[@class='resp-tab-item'])[2]");
    }

    // Workshop login
    public Locator Workshops_Btn() {
        return page.locator("(//li[@class='resp-tab-item'])[3]");
    }

    // Corporate login
    public Locator Corporate_Btn() {
        return page.locator("(//li[@class='resp-tab-item'])[4]");
    }

    // Username field (general)
    public Locator username_Field() {
        return page.locator("xpath=(//input[@name='userId'] | //input[@id='userId'])[1]");

    }

    // Garage username field
    public Locator Garage_username_Field() {
        return page.locator("//form[@id='GarageLoginForm']//input[@id='userId'], (//input[@id='userId'])[3]");
    }

    // Garage password field
    public Locator Garage_password_Field() {
        return page.locator("(//input[@id='password'])[3], //form[@id='GarageLoginForm']//input[@id='password']");
    }

    // Password field (general)
    public Locator password_Field() {
        return page.locator("(//input[@id='password'])[1]");
    }

    // Garage login button
    public Locator Garage_login_Button() {
        return page.locator("(//input[@onclick=\"submitPortalForm('Garage');\"])[1], //input[@onclick=\"submitPortalForm('Garage');\"]");
    }

    // Login button
    public Locator login_Button() {
        return page.locator(" //input[@id='emppp']");
    }
}
