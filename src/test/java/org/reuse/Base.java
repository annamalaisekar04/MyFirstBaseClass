package org.reuse;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.Alert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Base {

	public static WebDriver driver;

	public static void openChrome() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
	}

	public static void launchUrl(String url) {
		driver.get(url);
	}

	// WebElemets Methods
	public static void passValue(WebElement ele, String data) {
		ele.sendKeys(data);
	}

	public static void click(WebElement ele) {
		ele.click();
	}

	private void getText(WebElement ele) {
		String text = ele.getText();
	}

	// Alert
	public static void alertAccept() {
		Alert al = driver.switchTo().alert();
		al.accept();
	}

	public static void alertDismiss() {
		Alert al = driver.switchTo().alert();
		al.dismiss();
	}

	public static void getTextAlert() {
		Alert al = driver.switchTo().alert();
		String textValue = al.getText();
	}

	public static void sendkeysAlert(String data) {
		Alert al = driver.switchTo().alert();
		al.sendKeys(data);
	}

	// Actions
	public static void mouseOver(WebElement ele) {
		Actions a = new Actions(driver);
		a.moveToElement(ele).perform();
	}

	public static void dragAndDrop(WebElement ele) {
		Actions a = new Actions(driver);
		a.dragAndDrop(ele, ele).perform();
	}

	public static void rightClick(WebElement ele) {
		Actions a = new Actions(driver);
		a.contextClick(ele).perform();
	}

	public static void doubleClick(WebElement ele) {
		Actions a = new Actions(driver);
		a.doubleClick(ele).perform();
	}

	// Robot
	public static void enter() throws AWTException {
		Robot r = new Robot();
		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);
	}

	public static void tab() throws AWTException {
		Robot r = new Robot();
		r.keyPress(KeyEvent.VK_TAB);
		r.keyRelease(KeyEvent.VK_TAB);
	}

	public static void copy() throws AWTException {
		Robot r = new Robot();
		r.keyPress(KeyEvent.VK_CONTROL);
		r.keyPress(KeyEvent.VK_C);
		r.keyRelease(KeyEvent.VK_C);
		r.keyRelease(KeyEvent.VK_CONTROL);
	}

	public static void paste() throws AWTException {
		Robot r = new Robot();
		r.keyPress(KeyEvent.VK_CONTROL);
		r.keyPress(KeyEvent.VK_V);
		r.keyRelease(KeyEvent.VK_V);
		r.keyRelease(KeyEvent.VK_CONTROL);
	}

	public static void esc() throws AWTException {
		Robot r = new Robot();
		r.keyPress(KeyEvent.VK_ESCAPE);
		r.keyRelease(KeyEvent.VK_ESCAPE);

	}

	// Frames
	public static void frame(WebElement ele) {
		driver.switchTo().frame(ele);
	}

	public static void frame(String id) {
		driver.switchTo().frame(id);
	}

	public static void frame(int index) {
		driver.switchTo().frame(index);
	}

	// TakesScreenshot
	public static void takesnap(String name) throws IOException {
		TakesScreenshot t = (TakesScreenshot) driver;
		File temp = t.getScreenshotAs(OutputType.FILE);
		File target = new File("C:\\Users\\knish\\eclipse-workspace\\NewMaven\\Screenshoot\\" + name + ".png");
		FileUtils.copyFile(temp, target);
	}

	// JavaScript
	public static void jsPassValue(String data, WebElement ele) {
		JavascriptExecutor j = (JavascriptExecutor) driver;
		j.executeScript("arguments[0].setAttribute('value','" + data + "')", ele);
	}

	public static void jsClick(WebElement ele) {
		JavascriptExecutor j = (JavascriptExecutor) driver;
		j.executeScript("arguments[0].click()", ele);
	}

	public static void jsScroll(WebElement ele, boolean status) {
		JavascriptExecutor j = (JavascriptExecutor) driver;
		j.executeScript("arguments[0].scrollIntoView(" + status + ")", ele);
	}

	public static void jsGetAttribute(WebElement ele) {
		JavascriptExecutor j = (JavascriptExecutor) driver;
		j.executeScript("arguments[0].getAttribute('value')", ele);
	}

	// Drop-Down

	public static void selectByIndex(WebElement ele, int index) {
		Select s = new Select(ele);
		s.selectByIndex(index);
	}

	public static void selectByValue(WebElement ele, String values) {
		Select s = new Select(ele);
		s.selectByValue(values);
	}

	public static void selectByVisibleText(WebElement ele, String visible) {
		Select s = new Select(ele);
		s.selectByVisibleText(visible);
	}

	public static void isMultiple(WebElement ele) {
		Select s = new Select(ele);
		boolean multi = s.isMultiple();
	}

	public static void getOptions(WebElement ele) {
		Select s = new Select(ele);
		List<WebElement> options = s.getOptions();
	}

	public static void getAllSelectedOption(WebElement ele) {
		Select s = new Select(ele);
		List<WebElement> allSelectedOptions = s.getAllSelectedOptions();
	}

	public static void getFirstSelectedOptionh(WebElement ele) {
		Select s = new Select(ele);
		WebElement firstSelectedOption = s.getFirstSelectedOption();
	}

	public static void deselectAll(WebElement ele) {
		Select s = new Select(ele);
		s.deselectAll();
	}

	public static void deselectByIndex(WebElement ele, int index) {
		Select s = new Select(ele);
		s.deselectByIndex(index);
	}

	public static void deselectByValue(WebElement ele, String value) {
		Select s = new Select(ele);
		s.deselectByValue(value);
	}

	public static void deselectByVisibleText(WebElement ele, String deselectVisibleText) {
		Select s = new Select(ele);
		s.deselectByVisibleText(deselectVisibleText);
	}

	// Windows-Handling

	public static void parentId() {
		String parentId = driver.getWindowHandle();
	}

	public static void allWindowId() {
		Set<String> allWindows = driver.getWindowHandles();
	}

	public static void allWindowId(int index) {
		Set<String> allWindows = driver.getWindowHandles();
		List<String> l = new ArrayList<String>();
		l.addAll(allWindows);
		driver.switchTo().window(l.get(index));
	}

	// Waits

	public static void implicitWait(int timeInSeconds) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(timeInSeconds));
	}

	public static void webDriverWait(int timeInSeconds, String conditions) {
		WebDriverWait webDriverWaits = new WebDriverWait(driver, Duration.ofSeconds(timeInSeconds));
	}

	public static void fluentWait(int timeInSeconds, int pollingInMills) {
		FluentWait<WebDriver> fluentWait = new FluentWait<WebDriver>(driver)
				.withTimeout(Duration.ofSeconds(timeInSeconds)).pollingEvery(Duration.ofMillis(pollingInMills))
				.ignoring(Throwable.class);

	}

	// Data Driven Framework -- read the sheet

//	public static String readFromExcel(String sheet, int row, int cel) throws IOException {
//
//		File f = new File("C:\\Users\\knish\\eclipse-workspace\\NewMaven\\XLFolder\\Book1.xlsx");
//		FileInputStream read = new FileInputStream(f);
//		Workbook w = new XSSFWorkbook(read);
//		Sheet sh = w.getSheet(sheet);
//		Row r = sh.getRow(row);
//		Cell c = r.getCell(cel);
//
//		int type = c.getCellType();
//		String value = "";
//
//		if (type == 1) {
//			value = c.getStringCellValue();
//
//		}
//
//		else if (DateUtil.isCellDateFormatted(c)) {
//			Date dd = c.getDateCellValue();
//			SimpleDateFormat sdf = new SimpleDateFormat("dd-mm-yyyy");
//			value = sdf.format(dd);
//
//		}
//
//		else {
//			double number = c.getNumericCellValue();
//			long l = (long) number;
//			value = String.valueOf(l);
//
//		}
//		System.out.println(value);
//		return value;
//
//	}

	// Thread.sleep
	public static void sleep() throws InterruptedException {

		Thread.sleep(5000);

	}

}
