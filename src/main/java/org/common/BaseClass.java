package org.common;

import com.microsoft.playwright.*;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.*;
import org.testng.annotations.Optional;

import java.io.*;
import java.util.*;

public class BaseClass extends BasicFunctions {

    public static Playwright playwright;
    public static Browser browser;
    public static BrowserContext context;
    public static Page page;
    public static String currentUrl;
    	
    	
    	@Parameters("browser")
        @BeforeSuite
        public void setUp(@Optional("chromium") String browserName) throws Exception {
            System.out.println("Starting Playwright with browser: " + browserName);

            // Start screen recording if needed (you can implement this for Playwright)
            // ScreenRecorderUtil.startRecord("main"); // Optional

            playwright = Playwright.create();

            BrowserType.LaunchOptions options = new BrowserType.LaunchOptions();
            options.setHeadless(false); 
            options.setArgs(Arrays.asList("--disable-notifications", "--incognito"));

            switch (browserName.toLowerCase()) {
                case "firefox":
                    browser = playwright.firefox().launch(options);
                    break;
                case "chrome": // note: this uses chrome channel explicitly
                    options.setChannel("chrome");
                    browser = playwright.chromium().launch(options);
                    break;
                case "chromium":
                default:
                    browser = playwright.chromium().launch(options);
                    break;
            }

            context = browser.newContext(new Browser.NewContextOptions().setViewportSize(1280, 720));
            page = context.newPage();
 

        // Load URLs from Excel
        List<String> urlsToNavigate = new ArrayList<>();

        File file = new File(System.getProperty("user.dir") + "\\ExcelUtils\\Test_Data.xlsx");
        FileInputStream fis = new FileInputStream(file);
        Workbook book = new XSSFWorkbook(fis);
        Sheet sheet = book.getSheetAt(0);

        for (Row row : sheet) {
            Cell flagCell = row.getCell(2);
            if (flagCell != null && "Y".equalsIgnoreCase(flagCell.getStringCellValue())) {
                Cell urlCell = row.getCell(1);
                if (urlCell != null) {
                    urlsToNavigate.add(urlCell.getStringCellValue());
                }
            }
        }
        fis.close();

        // Navigate to each URL
        for (String url : urlsToNavigate) {
            page.navigate(url);
        }

        currentUrl = page.url();
    }
    

    @DataProvider(name = "Login")
    public Object[][] Login() {
        return ReadData.testData(System.getProperty("user.dir") + "\\ExcelUtils\\Test_Data.xlsx", "Login");
    }

    @DataProvider(name = "Motor_Individual")
    public Object[][] Motor_Individual() {
        return ReadData.testData(System.getProperty("user.dir") + "\\ExcelUtils\\Test_Data.xlsx", "Motor_Individual");
    }

    
    
    @DataProvider(name = "Motor_Individual_Make_Model")
    public Object[][] Motor_Individual_Make_Model() {
        return ReadData.testData(System.getProperty("user.dir") + "\\ExcelUtils\\Test_Data.xlsx", "Motor_Individual_Make_Model");
    }
    
    @DataProvider(name = "Claim_Login")
    public Object[][] Claim_Login() {
        return ReadData.testData(System.getProperty("user.dir") + "\\ExcelUtils\\Test_Data.xlsx", "Claim_Login");
    }
    @DataProvider(name = "Motor_Claim")
    public Object[][] Motor_Claim() {
        return ReadData.testData(System.getProperty("user.dir") + "\\ExcelUtils\\Test_Data.xlsx", "Motor_Claim");
    }
    
    @DataProvider(name = "Travel_Care_Reg")
    public Object[][] Travel_Care_Reg() {
        return ReadData.testData(System.getProperty("user.dir") + "\\ExcelUtils\\Test_Data.xlsx", "Travel_Care_Reg");
    }
    
    
    @DataProvider(name = "Home_Care")
    public Object[][] Home_Care() {
        return ReadData.testData(System.getProperty("user.dir") + "\\ExcelUtils\\Test_Data.xlsx", "Home_Care");
    }

    @DataProvider(name = "Travel_Inbound")
    public Object[][] Travel_Inbound() {
        return ReadData.testData(System.getProperty("user.dir") + "\\ExcelUtils\\Test_Data.xlsx", "Travel_Inbound");
    }
    
    
    @DataProvider(name = "PAB")
    public Object[][] PAB() {
        return ReadData.testData(System.getProperty("user.dir") + "\\ExcelUtils\\Test_Data.xlsx", "PAB");
    }
    
    
    
    @DataProvider(name = "Garage")
    public Object[][] Garage() {
        return ReadData.testData(System.getProperty("user.dir") + "\\ExcelUtils\\Test_Data.xlsx", "Garage");
    }

    @DataProvider(name = "PAB_Quotation_issue")
    public Object[][] PAB_Quotation_issue() {
        return ReadData.testData(System.getProperty("user.dir") + "\\ExcelUtils\\Test_Data.xlsx", "PAB_Quotation_issue");
    }

 //   @AfterSuite
//    public void tearDown() {
//        if (context != null) context.close();
//        if (browser != null) browser.close();
//        if (playwright != null) playwright.close();
//    }
}
