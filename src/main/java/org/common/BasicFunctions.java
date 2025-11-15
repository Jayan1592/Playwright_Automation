package org.common;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.*;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.*;

import java.io.*;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.*;
import java.util.regex.*;

public class BasicFunctions {

    public static Playwright playwright;
    public static Browser browser;
    public static BrowserContext context;
    public static Page page;
    public static FileInputStream fis;
    public static FileOutputStream fos;
    public static XSSFWorkbook workbook;
    public static XSSFSheet sheet;
    public static XSSFRow row;
    public static XSSFCell cell;

    // Basic interactions
    public static void textSend(Locator locator, String textValue) {
        locator.fill(textValue);
    }

    public static void buttonClick(Locator locator) {
        locator.click();
    }

    public static String extractDOB(String s) {
        String dobPattern = "(\\d{2}/\\d{2}/\\d{4})";
        Pattern pattern = Pattern.compile(dobPattern);
        Matcher matcher = pattern.matcher(s);
        return matcher.find() ? matcher.group(1) : null;
    }

    public static String extractFirstName(String message) {
        String names = message.split("sent to ")[1].split(" for the amount")[0].trim();
        return names.split(",")[0].trim();
    }

    public static double stringToDoubleConvert(String strValue) {
        return Double.parseDouble(strValue.replace(",", ""));
    }

    public static void waitForSelector(String selector) {
        page.waitForSelector(selector, new Page.WaitForSelectorOptions().setTimeout(10000));
    }
    public static String generateChassisNumber() {
        Random rand = new Random();
        int number = 100000 + rand.nextInt(900000); // 6-digit number
        return "CHS" + number;
    }

    public static void promptAlert(String value) {
        page.onceDialog(dialog -> {
            if ("prompt".equalsIgnoreCase(dialog.type())) {
                dialog.accept(value);
            } else {
                dialog.accept();
            }
        });
    }
    public static String get_DB_Data(String query, String Col_Name) throws IOException, ClassNotFoundException {
		String data = null;
		List<DBCredentials> dbCredentialsList = new ArrayList<>();
 
		// Load the Excel file
		File file = new File(System.getProperty("user.dir") + "\\ExcelUtils\\Test_Data.xlsx");
		FileInputStream fileInputStream = new FileInputStream(file);
		Workbook book = new XSSFWorkbook(fileInputStream);
		Sheet sheet = book.getSheetAt(0);
 
		// Read the data
		for (Row row : sheet) {
			Cell flagCell = row.getCell(2);
			if (flagCell != null && "Y".equalsIgnoreCase(flagCell.getStringCellValue())) {
 
				String dbUrl = row.getCell(3).getStringCellValue();
				String dbUser = row.getCell(4).getStringCellValue();
				String dbPassword = row.getCell(5).getStringCellValue();
				dbCredentialsList.add(new DBCredentials(dbUrl, dbUser, dbPassword));
			}
		}
		fileInputStream.close();
		Class.forName("oracle.jdbc.driver.OracleDriver");
		// Connect to each database
		for (DBCredentials creds : dbCredentialsList) {
			try (Connection connection = DriverManager.getConnection(creds.getUrl(), creds.getUser(),
					creds.getPassword())) {
				System.out.println("Connected to the database successfully: " + creds.getUrl());
 
				// Execute the query
				try (PreparedStatement prepareStatement = connection.prepareStatement(query);
						ResultSet executeQuery = prepareStatement.executeQuery()) {
					while (executeQuery.next()) {
						data = executeQuery.getString(Col_Name);
 
						// System.out.println(string);
					}
				}
			} catch (Exception e) {
				System.out.println("Connection failed: " + e.getMessage());
			}
		}
		return data;
	}

    static class DBCredentials {
        private final String url, user, password;
        public DBCredentials(String url, String user, String password) {
            this.url = url; this.user = user; this.password = password;
        }
        public String getUrl() { return url; }
        public String getUser() { return user; }
        public String getPassword() { return password; }
    }

    public static void setStatus(String sheetName, int rowNum, String colName, String value) throws IOException {
        fis = new FileInputStream(System.getProperty("user.dir") + "\\ExcelUtils\\Test_Data_Report.xlsx");
        workbook = new XSSFWorkbook(fis); fis.close();

        sheet = workbook.getSheet(sheetName);
        row = sheet.getRow(0);
        int colNum = -1;
        for (int i = 1; i < row.getLastCellNum(); i++) {
            if (row.getCell(i).getStringCellValue().trim().equals(colName)) {
                colNum = i; break;
            }
        }

        row = sheet.getRow(rowNum);
        if (row == null) row = sheet.createRow(rowNum);
        cell = row.getCell(colNum);
        if (cell == null) cell = row.createCell(colNum);
        cell.setCellValue(value);

        fos = new FileOutputStream(System.getProperty("user.dir") + "\\ExcelUtils\\Test_Data_Report.xlsx");
        workbook.write(fos); fos.close();
    }

    public static void updateStatus(String sheetName, String colName, String value, String testDataIdentifier) throws IOException {
        fis = new FileInputStream(System.getProperty("user.dir") + "\\ExcelUtils\\Test_Data_Report.xlsx");
        workbook = new XSSFWorkbook(fis); fis.close();

        sheet = workbook.getSheet(sheetName);
        int colNum = -1;
        Row headerRow = sheet.getRow(0);
        for (int i = 0; i < headerRow.getLastCellNum(); i++) {
            if (headerRow.getCell(i).getStringCellValue().trim().equals(colName)) {
                colNum = i; break;
            }
        }

        for (int i = 1; i <= sheet.getLastRowNum(); i++) {
            row = sheet.getRow(i);
            if (row == null) continue;

            Cell identifierCell = row.getCell(0);
            if (identifierCell == null) continue;

            if (getCellValueAsString(identifierCell).equals(testDataIdentifier)) {
                cell = row.createCell(colNum);
                cell.setCellValue(value);

                fos = new FileOutputStream(System.getProperty("user.dir") + "\\ExcelUtils\\Test_Data_Report.xlsx");
                workbook.write(fos); fos.close();
                return;
            }
        }
    }

    private static String getCellValueAsString(Cell cell) {
        switch (cell.getCellType()) {
            case STRING: return cell.getStringCellValue().trim();
            case NUMERIC:
                if (DateUtil.isCellDateFormatted(cell)) {
                    return new SimpleDateFormat("dd-MM-yyyy").format(cell.getDateCellValue());
                } else {
                    return String.valueOf((long) cell.getNumericCellValue());
                }
            case BOOLEAN: return String.valueOf(cell.getBooleanCellValue());
            case FORMULA: return cell.getCellFormula();
            case BLANK: return "";
            default: return "";
        }
    }

    public static String readExcel(String sheetName, int rowNo, int cellNo) throws IOException {
        File file = new File("C:\\Automation for Personal insure\\POD-Retails\\ExcelUtils\\Test case.xlsx");
        FileInputStream stream = new FileInputStream(file);
        Workbook workbook = new XSSFWorkbook(stream);
        Sheet sheet = workbook.getSheet(sheetName);
        Row row = sheet.getRow(rowNo);
        Cell cell = row.getCell(cellNo);
        String data = getCellValueAsString(cell);
        workbook.close(); stream.close();
        return data;
    }
}
