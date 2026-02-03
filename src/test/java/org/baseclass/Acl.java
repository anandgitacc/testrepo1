package org.baseclass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Acl {
	
	public static void main(String[] args) throws InterruptedException {
		
		// POM -> page object model concept
		// if we consider class -> lot of execution / vaiables / elements combined / flaky 
		// real time issue -> it will affect not only the particular class also another class affect
		// no control
		// page wise -> ex: ecom -> login, search, order mgmnt, ....
		// we can get control / optim / maintain
		// which page element / or vaiable issue -> easily identify with page
		
		// LoginPage, SearchPage, .... -> to control / actuate -> HomePage (Object)
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		Thread.sleep(1000);
		WebElement emailid = driver.findElement(By.id("email"));
		emailid.sendKeys("anand@gmail.com");
		
		Thread.sleep(1000);
		emailid.clear();
		
		Thread.sleep(1000);
		emailid.sendKeys("anand123@gmail.com");
		
		Thread.sleep(1000);
		driver.navigate().refresh();
		
		Thread.sleep(1000);
		emailid.sendKeys("anand111@gmail.com");
		
	}
	
	

}
