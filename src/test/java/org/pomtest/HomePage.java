package org.pomtest;

import org.baseclass.BaseClass;
import org.openqa.selenium.WebElement;

public class HomePage extends BaseClass {
	
	public static void main(String[] args) throws InterruptedException {
		browserLaunch("https://www.facebook.com/");
		
		LoginPage loginPage = new LoginPage();
		WebElement emailid = loginPage.getEmailid();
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
