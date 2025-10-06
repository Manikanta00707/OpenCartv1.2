package utilities;

import java.io.FileInputStream;
import java.io.IOException;
import org.apache.poi.ss.usermodel.*;

public class ExcelUtils {
    private static Workbook workbook;
    private static Sheet sheet;

    // Load Excel file
    public static void setExcelFile(String filePath, String sheetName) throws IOException {
        FileInputStream fis = new FileInputStream(filePath);
        workbook = WorkbookFactory.create(fis);
        sheet = workbook.getSheet(sheetName);
    }

    // Get row count
    public static int getRowCount() {
        return sheet.getLastRowNum();
    }

    // Get column count
    public static int getColCount() {
        return sheet.getRow(0).getLastCellNum();
    }

    // Get cell data
    public static String getCellData(int row, int col) {
        DataFormatter formatter = new DataFormatter();
        return formatter.formatCellValue(sheet.getRow(row).getCell(col));
    }

    // Convert Excel data into 2D array (for DataProvider)
    public static Object[][] getTableData() {
        int rowCount = getRowCount();
        int colCount = getColCount();

        Object[][] data = new Object[rowCount][colCount];

        for (int i = 1; i <= rowCount; i++) {  // skipping header row
            for (int j = 0; j < colCount; j++) {
                data[i-1][j] = getCellData(i, j);
            }
        }
        return data;
    }
}
