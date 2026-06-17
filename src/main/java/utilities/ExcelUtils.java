package utilities;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtils {
	private ExcelUtils() {}

    /**
     * Returns the string value of a specific cell.
     *
     * @param sheetName Name of the Excel sheet
     * @param rowNum    Row index (0 = header, 1 = first data row)
     * @param colNum    Column index (0 = first column)
     * @return Cell value as String, empty string if blank
     */
    public static String getCellData(String sheetName, int rowNum, int colNum) {
        String filePath = ConfigReader.getProperty("testdata.path");

        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook   = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
                throw new IllegalArgumentException(
                    "Sheet not found: '" + sheetName + "' in file: " + filePath
                );
            }

            Row  row  = sheet.getRow(rowNum);
            if (row == null) return "";

            Cell cell = row.getCell(colNum);
            if (cell == null) return "";

            // DataFormatter handles numbers, dates, strings uniformly
            DataFormatter formatter = new DataFormatter();
            return formatter.formatCellValue(cell).trim();

        } catch (IOException e) {
            throw new RuntimeException("Cannot read Excel file: " + filePath, e);
        }
    }

    /**
     * Returns the count of data rows (excludes header row).
     *
     * @param sheetName Name of the Excel sheet
     * @return Number of data rows
     */
    public static int getRowCount(String sheetName) {
        String filePath = ConfigReader.getProperty("testdata.path");

        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook   = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
                throw new IllegalArgumentException("Sheet not found: '" + sheetName + "'");
            }

            // getLastRowNum() is 0-based, so it equals the data row count
            return sheet.getLastRowNum();

        } catch (IOException e) {
            throw new RuntimeException("Cannot read Excel file: " + filePath, e);
        }

}
}
