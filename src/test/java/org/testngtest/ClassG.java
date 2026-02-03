package org.testngtest;

import org.baseclass.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ClassG extends BaseClass {
	
	// cross browser testing -> for same requirement / scenario
	// testing with multiple browser
	@Parameters("browsername")
	@Test
	private void fbCrossBrowserTest(String browserName) {
		
		if (browserName.equals("chrome")) {
			driver = new ChromeDriver();
		}
		else if (browserName.equals("firefox")) {
			driver = new FirefoxDriver();
		}
		else if (browserName.equals("")) {
			driver = new EdgeDriver();
		}
		// different browsers you can check (driver package should be installed in your pc/lap)
		
		browserLaunch("https://www.facebook.com/");
		
		sendValues(findElementXpath("//input[@id='email']"), "cross browser test");
		
	}

}
