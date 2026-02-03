package org.testselenium;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ClassB {
	
	// screenshot, window handling, waits
	
	public static void main(String[] args) throws InterruptedException, IOException {
		
//		WebDriver driver = new ChromeDriver();
//		driver.get("https://demo.automationtesting.in/Register.html");
//		driver.manage().window().maximize();
//		Thread.sleep(1000);
//		
//		// TakesScreenshot - Interface -> proof to communicate both true / false
//		TakesScreenshot tkscr = (TakesScreenshot) driver;
//		File source = tkscr.getScreenshotAs(OutputType.FILE);
//		System.out.println(source);
//		File dest = new File("C:\\JAVA files\\screenshotexamples\\register.png");
//		FileUtils.copyFile(source, dest);
		
		// window handling
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		Thread.sleep(1000);
		
		//searchbar
		WebElement searchbar = driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']"));
		searchbar.sendKeys("iphone", Keys.ENTER);
		
		WebElement iphone1 = driver.findElement(By.xpath("//span[text()='iPhone Air 256 GB: Thinnest iPhone Ever, 16.63 cm (6.5″) Display with Promotion up to 120Hz, Powerful A19 Pro Chip, Center Stage Front Camera, All-Day Battery Life; Space Black']"));
		iphone1.click();
		
		Thread.sleep(1000);
		// how to handle window
		String parentWindow = driver.getWindowHandle();
		System.out.println(parentWindow);
		
		Set<String> allWindows = driver.getWindowHandles();
		System.out.println(allWindows);
		
		Thread.sleep(1000);
		// this logic is for 2 windows if we opened
		for (String eachWindow : allWindows) {
			if (!parentWindow.equals(eachWindow)) {
				Thread.sleep(1000);
				driver.switchTo().window(eachWindow);
			}
		}
		
		// copy set to List -> if we come for list we will get index based search
		List<String> windowslist = new ArrayList<String>();
		windowslist.addAll(allWindows);
		
		String reqWindow = windowslist.get(1);
		
		driver.switchTo().window(reqWindow);
		
		// waits -> implicit, explicit, fluent
		// implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		// explicit wait -> it will target on a particular element (using locators)
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		WebElement addtocart = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='add-to-cart-button']")));
		
		// visibilityOfElementLocated(By.locator)
		// visibilityOfAllElement()
		// presenceOfElementLocated()
		
		
//		WebElement addtocart = driver.findElement(By.xpath("//input[@id='add-to-cart-button']"));
		
		addtocart.click();
		
		
	}

}











