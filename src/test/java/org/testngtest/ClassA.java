package org.testngtest;

import org.baseclass.BaseClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ClassA extends BaseClass{
	
	// testNG -> more adv than junit / many features
	
	// annotations, priority, groups, data rpovider, parameter
	
//	@BeforeSuite
//	@BeforeTest
//	@BeforeClass
//	@BeforeMethod
//	@Test
//	@AfterMethod
//	@AfterClass
//	@AfterTest
//	@AfterSuite
	
//	@Test -> test_1, test_2, test_3
	
	// 2 @Test -> how many times beformetho and aftermethod will run -> same count run based on @Test
	
	@Test
	private void test_1() {
		browserLaunch("https://www.facebook.com/");
		System.out.println("ClassA test_1");
	}
	
	@Test
	private void test_2() {
		browserLaunch("https://www.instagram.com/");
		System.out.println("ClassA test_2");
	}
	
	@Test
	private void test_3() {
		browserLaunch("https://demo.automationtesting.in/Register.html");
		System.out.println("ClassA test_3");
	}
	
	@Test
	private void test_4() {
		browserLaunch("https://demo.automationtesting.in/Alerts.html");
		System.out.println("ClassA test_4");
	}
	
	
}




