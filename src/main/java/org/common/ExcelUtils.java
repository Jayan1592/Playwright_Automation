package org.common;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtils {

    private static XSSFWorkbook workbook;
    private static XSSFSheet sheet;

    public ExcelUtils(String excelPath, String sheetName) {
        try (FileInputStream fis = new FileInputStream(excelPath)) {
            workbook = new XSSFWorkbook(fis);
            sheet = workbook.getSheet(sheetName);
        } catch (IOException e) {
            System.err.println("Error reading Excel file: " + excelPath);
            e.printStackTrace();
        }
    }

    public static int getRowCount() {
        try {
            return sheet.getPhysicalNumberOfRows();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public static int getColCount() {
        try {
            return sheet.getRow(0).getPhysicalNumberOfCells();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public static String getCellData(int rowNum, int colNum) {
        try {
            DataFormatter formatter = new DataFormatter();
            return formatter.formatCellValue(sheet.getRow(rowNum).getCell(colNum));
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }
}
