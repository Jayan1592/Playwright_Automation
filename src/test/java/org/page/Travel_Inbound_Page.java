package org.page;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class Travel_Inbound_Page {

    private final Page page;

    public Travel_Inbound_Page(Page page) {
        this.page = page;
    }

    // Travel Inbound Menu
    public Locator Travel_Inbound_menu() {
        return page.locator("(//a[normalize-space()='Travel Care Inbound'])[1]");
    }

    // Passport Number Input
    public Locator Passport_Number() {
        return page.locator("input#TravelQuoteInbound_civilId");
    }

    // Traveling From (Dropdown)
    public Locator Traveling_From() {
        return page.locator("select#TravelQuoteInbound_residenceCountry");
    }
}
