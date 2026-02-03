package org.testselenium;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class A {
	
	public static void main(String[] args) throws IOException, InterruptedException {
		
//		WebDriver driver = new ChromeDriver();
//		driver.get("https://demo.automationtesting.in/Register.html");
//		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
//		
//		WebElement skills = driver.findElement(By.id("Skills"));
//		
//		Select select = new Select(skills);
//		select.selectByIndex(5);
//		
////		List<WebElement> options = select.getOptions();
////		
////		for (WebElement webElement : options) {
////			System.out.println(webElement.getText());
////		}
//		
//		WebElement gender = driver.findElement(By.xpath("//label[text()='Gender*']"));
//		
//		JavascriptExecutor executor = (JavascriptExecutor) driver;
//		executor.executeScript("arguments[0].scrollIntoView(true)", gender);
//		 
//		executor.executeScript("arguments[0].scrollIntoView(false)", gender);
//		
//		TakesScreenshot tkscr = (TakesScreenshot) driver;
//		File source = tkscr.getScreenshotAs(OutputType.FILE);
//		File dest = new File("C:\\JAVA files\\screenshotexamples\\ex1.png");
//		FileUtils.copyFile(source, dest);
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
		
		WebElement searchbar = driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']"));
		searchbar.sendKeys("iphone", Keys.ENTER);
		
		WebElement iphone1 = driver.findElement(By.xpath("//span[text()='iPhone 16 Plus 128 GB: 5G Mobile Phone with Camera Control, A18 Chip and a Big Boost in Battery Life. Works with AirPods; Pink']"));
		iphone1.click();
		
		String parentWindow = driver.getWindowHandle();
		System.out.println(parentWindow);
		
		Set<String> allWindows = driver.getWindowHandles();
		System.out.println(allWindows);

		Thread.sleep(1000);
		for (String eachWindow : allWindows) {
			if (!eachWindow.equals(parentWindow)) {
				Thread.sleep(1000);
				driver.switchTo().window(eachWindow);
			}
		}
		
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@id='add-to-cart-button']")).click();
		
		System.out.println("code completed");
	
	}

}
 


