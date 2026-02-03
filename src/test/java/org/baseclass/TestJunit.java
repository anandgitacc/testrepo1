package org.baseclass;

import org.junit.AfterClass;
import org.junit.Assert;
import org.junit.BeforeClass;
import org.junit.Test;
import org.openqa.selenium.WebElement;

public class TestJunit extends BaseClass {
	// real time annotations bit different -> Mock , Mokitos
	// BeforeClass, AfterClass, Test @
	// Before, After
	
	@BeforeClass // only once run before class executed
	public static void test_3() {
		browserLaunch("https://www.facebook.com/");
		System.out.println("@BeforeClass test_3");
	}
	
	// @Before -> before starting test like screenshot, timing
	// environment variable check, build release status
	
	@Test // where the test method execute (actual test is this)
	public void test_2() {
//		sendValues(findElementXpath("//input[@id='email']"), "anand@gmail.com");
//		sendValues(findElementXpath("//input[@id='pass']"), "pass@123");
//		System.out.println("@Test test_2");
		
		WebElement emailid = findElementXpath("//input[@id='email']");
		emailid.sendKeys("anan@gmail.com");
		String emailattribute = emailid.getAttribute("value");
		
		WebElement password = findElementXpath("//input[@id='pass']");
		password.sendKeys("pass@gmail.com");
		String passattribute = password.getAttribute("value");
		
		Assert.assertEquals("anand@gmail.com", emailattribute);
		Assert.assertEquals("pass@gmail.com", passattribute);
		
		WebElement login = findElementXpath("//button[@name='login']");
		login.click();
		System.out.println("login happened");
		
	}
	
	// @After -> before starting test like screenshot, timing
	// to ensure environment variables still same, stable build release
	
	@AfterClass // only once run after all annotation executed
	public static void test_1() {
		driver.close();
		System.out.println("code exe completed");
		System.out.println("@AfterClass test_1");
	}
	
	// Assertion -> validation , verification
	// general think -> actual meets the expected
//	Assert.assertTrue();
	
}
