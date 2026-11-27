package utils;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;


public class ExcelReader {
	 public static Object[][] getData(String filePath, String sheetName) {
	        try (FileInputStream fis = new FileInputStream(filePath);
	             Workbook wb = WorkbookFactory.create(fis)) {

	            Sheet sheet = wb.getSheet(sheetName);
	            int rows = sheet.getLastRowNum();            // data rows, header excluded
	            int cols = sheet.getRow(0).getLastCellNum(); // number of columns
	            Object[][] data = new Object[rows][cols];
	            DataFormatter formatter = new DataFormatter();

	            for (int i = 1; i <= rows; i++) {
	                Row row = sheet.getRow(i);
	                for (int j = 0; j < cols; j++) {
	                    Cell cell = row.getCell(j);
	                    data[i - 1][j] = formatter.formatCellValue(cell);
	                }
	            }
	            return data;
	        } catch (IOException e) {
	            throw new RuntimeException("Could not read Excel file: " + filePath, e);
	        }
	    }


}
