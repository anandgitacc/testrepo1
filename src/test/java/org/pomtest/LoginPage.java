package org.pomtest;

import org.baseclass.BaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.PageFactory;
//                             1st point -> extends baseclass
public class LoginPage extends BaseClass {
	
	// 2nd point -> create a constructor
	public LoginPage() {
		// 3rd point PageFactory Class
		PageFactory.initElements(driver, this);
	}
	
	// 4th point -> private variables (web page -> WebElements)
	// the below private variable concept connects with -> java (encap)
	@FindBy(id = "email")
	private WebElement emailid;
	
	@FindBy(id = "pass")
	private WebElement password;

	public WebElement getEmailid() {
		return emailid;
	}

	public WebElement getPassword() {
		return password;
	}
	
	// multiple element ref -> that should be correct / valid
//	@FindBys({@FindBy(id = "email"), @FindBy(xpath = "//input[@id='email']")})
//	
//	// any one ref should be valid / correct
//	@FindAll({@FindBy(id = "pass"), @FindBy(xpath = "//input[@id='email']")})
	
	
	

}
