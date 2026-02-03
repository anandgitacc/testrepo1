package org.testngtest;

import org.baseclass.BaseClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ClassF extends BaseClass {
	
	// parameters - @ -> controlling data from xml file
	// <parameter>
	@Parameters({"user111","pass111"})
	@Test
	private void fbLogin(String username, String password) {
		browserLaunch("https://www.facebook.com/");
		sendValues(findElementXpath("//input[@id='email']"), username);
		sendValues(findElementXpath("//input[@id='pass']"), password);
	}

}
