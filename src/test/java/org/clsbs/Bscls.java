package org.clsbs;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Bscls {
	
	public static WebDriver driver;
	public static TakesScreenshot tkscr;
	
	public static void browserLaunch(String url) {
		driver = new ChromeDriver();
		driver.get(url);
		driver.manage().window().maximize();
	}
	// input = id / return = WebElement
	public static WebElement findElementId(String id) {
		WebElement idelement = driver.findElement(By.id(id));
		return idelement;
	}
	
	public static void sendValues(WebElement element, String data) {
		element.sendKeys(data);
	}
	
	public static void screenshot(String path) throws IOException {
		tkscr = (TakesScreenshot) driver;
		File source = tkscr.getScreenshotAs(OutputType.FILE);
		File dest = new File(path);
		FileUtils.copyFile(source, dest);
	}
	
	static String exceldata;
	public static String getDataFromExcelFile(String path, String sheetname, int rowN, int cellN) throws IOException, ParseException {
		File file = new File(path);
		FileInputStream fileInputStream = new FileInputStream(file);
		Workbook workbook = new XSSFWorkbook(fileInputStream);
		Sheet sheet = workbook.getSheet(sheetname);
		Row row = sheet.getRow(rowN);
		Cell cell = row.getCell(cellN);
		CellType cellType = cell.getCellType();
		System.out.println(cellType);
		switch (cellType) {
		case STRING:
			String stringvalue = cell.getStringCellValue();
			if (stringvalue.matches("\\d{2}-\\d{2}-\\d{4}")) {
				SimpleDateFormat inputdate = new SimpleDateFormat("dd-MM-yyyy");
				SimpleDateFormat outputdate = new SimpleDateFormat("dd-MMM-yyyy");
				Date parse = inputdate.parse(stringvalue);
				exceldata = outputdate.format(parse);
			}
			else {
			exceldata = cell.getStringCellValue();
			}
			break;
		case NUMERIC:
			double numericCellValue = cell.getNumericCellValue();
			long lvalue = (long) numericCellValue;
			exceldata = String.valueOf(lvalue);
			break;
		}
		return exceldata;
	}
	
	
	
	
	

}
