package com.crm.qa.utility;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.compress.archivers.dump.InvalidFormatException;
import org.apache.commons.io.FileUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.crm.qa.base.TestBase;

public class TestUtilClass extends TestBase{

	public static long Page_Load_Timeout = 20;
	public static long Implicitly_wait = 10;

	public void switchToframe() {
		driver.switchTo().frame("mainpanel");

	}

	public static String TestData_Sheet_Path= "C:\\Users\\beatb\\eclipse-workspace\\FreeCRM\\src\\main\\java\\com\\crm\\qa\\testdata\\FreeCRMTestData.xlsx";

	static Workbook book;
	static Sheet sheet;

	// Method to read data from Excel and return as 2D Object array
	public static Object[][] getTestData(String sheetName) {
		Object[][] data = null;
		FileInputStream file= null;

		try {
			file = new FileInputStream(TestData_Sheet_Path); 
		} catch (FileNotFoundException e) { 
			e.printStackTrace();
		}
		try {
			book = WorkbookFactory.create(file); 
		} catch (InvalidFormatException e) {
			e.printStackTrace();
		}
		catch (IOException e) {
			e.printStackTrace();
		}
		sheet = book.getSheet(sheetName);
		// Object[][] data = new Object[sheet.getLastRowNum()][sheet.getRow(0).getLastcellNum(0)];

		int rowCount =  sheet.getLastRowNum();
		int colCount =  sheet.getRow(0).getLastCellNum();
		data = new Object[rowCount][colCount];

		for (int i = 1; i <= rowCount; i++) { // start from row 1 (skip header)
			Row row = sheet.getRow(i);
			for (int j = 0; j < colCount; j++) {
				Cell cell = row.getCell(j);
				data[i - 1][j] = getCellValue(cell);
			}
		}

		return data;
	}

	// Helper method to handle different cell types
	private static Object getCellValue(Cell cell) {
		if (cell == null) return "";
		switch (cell.getCellType()) {
		case STRING: return cell.getStringCellValue();
		case NUMERIC: return cell.getNumericCellValue();
		case BOOLEAN: return cell.getBooleanCellValue();
		case FORMULA: return cell.getCellFormula();
		default: return "";
		}
	}
	
	// Method to capture screenshot
    public static String captureScreenshot(WebDriver driver, String screenshotName) {
        // Timestamp for unique file names
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String filePath = System.getProperty("user.dir") + "/screenshots/" + screenshotName + "_" + timestamp + ".png";

        try {
            // Take screenshot
            TakesScreenshot ts = (TakesScreenshot) driver;
            File source = ts.getScreenshotAs(OutputType.FILE);

            // Save screenshot to desired location
            File destination = new File(filePath);
            FileUtils.copyFile(source, destination);

            System.out.println("Screenshot saved at: " + filePath);
        } catch (IOException e) {
            System.out.println("Exception while taking screenshot: " + e.getMessage());
        }

        return filePath; // return path for reporting/logging
    }
}


