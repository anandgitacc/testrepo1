package org.clsbs;

import org.baseclass.BaseClass;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class A extends BaseClass {
	
	@Parameters("browser")
	@Test
	private void loginCrossBrowserTest(String browserName) {
		if (browserName.equals("chrome")) {
			driver = new ChromeDriver();
		}
		else if (browserName.equals("firefox")) {
			driver = new FirefoxDriver();
		}
		
		browserLaunch("https://www.facebook.com/");
		sendValues(findElementXpath("//input[@id='email']"), "cross test");
	}
	
	

}
