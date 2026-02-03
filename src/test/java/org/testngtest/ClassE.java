package org.testngtest;

import java.io.IOException;
import java.text.ParseException;

import org.baseclass.BaseClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class ClassE extends BaseClass {

	// Data provider -> we can use multiple set of data for same scenario

	@Test(dataProvider = "fblogin")
	private void loginTest(String username, String password) {
		browserLaunch("https://www.facebook.com/");
		sendValues(findElementXpath("//input[@id='email']"), username);
		sendValues(findElementXpath("//input[@id='pass']"), password);
	}

	// Object -> super class of all classes (use String[][] also)

	@DataProvider(name = "fblogin")
	private Object[][] dataProv() throws IOException, ParseException {

		Object[][] data = new Object[3][2]; // 0,0 - 0,1 - 1,0 - 1,1 - 2,0 - 2,1
		// 0th row data
		data[0][0] = "anand@gmail.com";
		data[0][1] = "anand@123";
		// 1st row data
		data[1][0] = getDataFromExcelFile("", "", 0, 0);
		data[1][1] = "siva@123";
		// 2nd row data
		data[2][0] = "venkat@gmail.com";
		data[2][1] = "venkat@123";

		return data;
	}

}
