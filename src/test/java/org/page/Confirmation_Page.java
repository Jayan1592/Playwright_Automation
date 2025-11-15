package org.page;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.SelectOption;

import org.common.BasicFunctions;

public class Confirmation_Page extends BasicFunctions {
    Page page;

    public Confirmation_Page(Page page) {
        this.page = page;
    }

    public Locator Gross_Premium_amount() {
        return page.locator("//strong[contains(text(),'Gross Premium')]//following::td[1]");
    }

    public Locator Discounts_amount() {
        return page.locator("//td[contains(text(),'Discounts')]//following::td[1]");
    }

    public Locator Loading_amount() {
        return page.locator("//td[contains(text(),'Loading')]//following::td[1]");
    }

    public Locator Fees_Charges_amount() {
        return page.locator("//td[contains(text(),'Fees/Charges')]//following::td[1]");
    }

    public Locator Taxes_amount() {
        return page.locator("(//td[contains(text(),'Taxes')]//following::td[1])[1]");
    }

    public Locator Total_Premium_amount() {
        return page.locator("//td[contains(text(),'Total Premium')]//following::td[1]");
    }

    public Locator Deductible_amount() {
        return page.locator("//td[contains(text(),'Deductible')]//following::td[1]");
    }

    public Locator Net_Premium_amount() {
        return page.locator("//td[contains(text(),'Net Premium')]//following::td[1]");
    }

    public Locator Back_Btn_Confirmation() {
        return page.locator("//input[@id='back']");
    }

    public Locator RAS_Slip_Btn() {
        return page.locator("//input[@id='riskAuthSlip']");
    }

    public Locator Appl_Taxes_Btn() {
        return page.locator("//input[@id='PolTaxBtn']");
    }

    public Locator Save_Close_Btn() {
        return page.locator("//input[@name='saveQuote']");
    }

    public Locator Finalize_Quote_Btn() {
        return page.locator("//input[@id='FinalizeQuote']");
    }

    public Locator Ri_Allocation_Btn() {
        return page.locator("//input[@id='riAllocation']");
    }

    public Locator Send_Payment_Link_Btn() {
        return page.locator("//input[@id='paylink']");
    }

    public Locator Continue_Btn() {
        return page.locator("(//button[@id='btn_QuoteApprContinue'])[1]");
    }
    
    public Locator Change_Btn() {
        return page.locator("(//button[@type='button'])[5]");
    }

    public Locator Close_Btn() {
        return page.locator("(//button[@type='button'])[6]");
    }

    public Locator Quote_No() {
        return page.locator("//*[contains(normalize-space(text()), 'Quote No.')]/following::font[@style='color: blue;'][1]");
    }

    public Locator Assured_Name() {
        return page.locator("//*[contains(text(),'Assured Name')]//following::td[1]");
    }

    public Locator Quote_From_Date() {
        return page.locator("//*[contains(text(),'Assured Name')]//following::td[5]");
    }

    public Locator Quote_To_Date() {
        return page.locator("//*[contains(text(),'Assured Name')]//following::td[7]");
    }

    public Locator Mode_of_Pay() {
        return page.locator("#modeOfPay");
    }

    public Locator cash_Analysis_Button() {
        return page.locator("//input[@id='cashAnalysis' or @name='cashAnalysis']");
    }


    public Locator add_Cash_Analysis_Button() {
        return page.locator("//input[@id='addBtn'] | //input[@name='add']");
    }

    
    
    
    
    
    
    public Locator saveButton() {
        return page.locator("//input[@value='Save']"); // adjust selector as per actual DOM
    }

    public Locator saveSuccessMessage() {
        return page.locator("//*[@id='message']"); // modify if needed
    }

	public Locator addButton() {
		return page.locator("//input[@id='addBtn'] | //input[@name='add']");
	}

	public Locator cashTypeDropdown() {
		return page.locator("#cashType1");
	}

	public Locator amountField() {
		return page.locator("//*[contains(@id,'amount1')]");
	}

	public Locator refNumberField() {
		return page.locator("//input[@name='referenceNo']");
	}

	public Locator bankNameDropdown() {
		return page.locator("select[name='bankNames']"); // Adjust selector if needed
	}

	public Locator accountNumberField() {
		return page.locator("input[name='accountNo']"); // Adjust selector if needed
	}

	public Locator chequeAmountField() {
		return page.locator("//*[contains(@id,'amount1')]"); // Same as normal amount field
	}

	

	// Fill cash details
	public void fillCashDetails( String amount) {
		
		amountField().fill(amount);
	}

	// Fill cheque details
	public void fillChequeDetails(String refNo, String bankName, String accountNo, String amount) {
		refNumberField().fill(refNo);
		bankNameDropdown().selectOption(new SelectOption().setLabel(bankName));
		accountNumberField().fill(accountNo);
		chequeAmountField().fill(amount);
	}

	public String saveAndGetSuccessMessage() {
		saveButton().click();
		saveSuccessMessage().waitFor();
		return saveSuccessMessage().textContent();
	}

	
	
	
    public Locator Final_Close_Btn() {
        return page.locator("//input[@value='Close']");
    }

    public Locator insured_Billing_Account_Dropdown() {
        return page.locator("//select[@name='insBillingAcnt'] or //select[@id='insBillingAcnt']");
    }

    public Locator Approve_Policy_Button() {
        return page.locator("//input[@id='approve']");
    }

    public Locator get_policy_Number() {
        return page.locator("//td[normalize-space()='Policy No.']/following::font[1] ");
    }
    
    public Locator Get_Assured_Name() {
        return page.locator("//td[text()='Assured Name']//following-sibling::td[1]" );
    }

    public Locator get_Policy_From_Date() {
        return page.locator( "//td[text()='Policy From Date']/following-sibling::td[1]");
    }

    public Locator get_Policy_To_Date() {
        return page.locator( "//td[text()='Policy To Date']//following-sibling::td[1]");
    }

}
