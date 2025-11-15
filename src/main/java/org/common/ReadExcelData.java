package org.common;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.poi.ss.usermodel.*;

import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadExcelData {

    private static final String EXCEL_PATH = System.getProperty("user.dir") + "/ExcelUtils/Test_Data.xlsx";

    public static String readExcel(String sheetName, int rowNo, int cellNo) throws IOException {
        String data = "";

        try (FileInputStream stream = new FileInputStream(new File(EXCEL_PATH));
             Workbook workbook = new XSSFWorkbook(stream)) {

            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) throw new RuntimeException("Sheet not found: " + sheetName);

            Row row = sheet.getRow(rowNo);
            if (row == null) throw new RuntimeException("Row not found: " + rowNo);

            Cell cell = row.getCell(cellNo);
            if (cell == null) return "";

            switch (cell.getCellType()) {
                case STRING:
                    data = cell.getStringCellValue();
                    break;
                case NUMERIC:
                    if (DateUtil.isCellDateFormatted(cell)) {
                        Date dateCellValue = cell.getDateCellValue();
                        SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
                        data = dateFormat.format(dateCellValue);
                    } else {
                        long longValue = (long) cell.getNumericCellValue();
                        data = String.valueOf(longValue);
                    }
                    break;
                case BOOLEAN:
                    data = String.valueOf(cell.getBooleanCellValue());
                    break;
                case BLANK:
                    data = "";
                    break;
                default:
                    throw new RuntimeException("Unsupported cell type at row: " + rowNo + ", cell: " + cellNo);
            }

        } catch (IOException e) {
            System.err.println("Error reading Excel file: " + EXCEL_PATH);
            throw e;
        }

        return data;
    }

    public static String getDoubleValue(String sheetName, int rowNo, int cellNo) throws IOException {
        try (FileInputStream stream = new FileInputStream(new File(EXCEL_PATH));
             Workbook workbook = new XSSFWorkbook(stream)) {

            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) throw new RuntimeException("Sheet not found: " + sheetName);

            Row row = sheet.getRow(rowNo);
            if (row == null) throw new RuntimeException("Row not found: " + rowNo);

            Cell cell = row.getCell(cellNo);
            if (cell == null || cell.getCellType() != CellType.NUMERIC) {
                throw new RuntimeException("Expected numeric value at row " + rowNo + ", cell " + cellNo);
            }

            double numericValue = cell.getNumericCellValue();
            return String.valueOf(numericValue);
        }
    }
}
