package org.common;

public class ReadData {

    public static Object[][] testData(String excelPath, String sheetName) {
        ExcelUtils excel = new ExcelUtils(excelPath, sheetName);

        int rowCount = ExcelUtils.getRowCount();
        int colCount = ExcelUtils.getColCount();

        if (rowCount <= 1 || colCount <= 0) {
            throw new RuntimeException("Excel file has insufficient data: rows = " + rowCount + ", columns = " + colCount);
        }

        Object[][] data = new Object[rowCount - 1][colCount]; // exclude header row
        int validRowCount = 0;

        int flagColumnIndex = colCount - 1; // assuming last column is 'Y/N' flag

        for (int i = 1; i < rowCount; i++) {
            String flag = ExcelUtils.getCellData(i, flagColumnIndex);

            if ("Y".equalsIgnoreCase(flag)) {
                for (int j = 0; j < colCount; j++) {
                    data[validRowCount][j] = ExcelUtils.getCellData(i, j);
                }
                validRowCount++;
            }
        }

        // Handle case where no rows are marked as 'Y'
        if (validRowCount == 0) {
            throw new RuntimeException("No rows found with Run_Flag 'Y' in sheet: " + sheetName);
        }

        // Trim unused rows
        Object[][] trimmedData = new Object[validRowCount][colCount];
        for (int i = 0; i < validRowCount; i++) {
            System.arraycopy(data[i], 0, trimmedData[i], 0, colCount);
        }

        return trimmedData;
    }
}
