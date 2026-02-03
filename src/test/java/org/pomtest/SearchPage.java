package org.pomtest;

import org.baseclass.BaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class SearchPage extends BaseClass {
	
	public SearchPage() {
		PageFactory.initElements(driver, this);
	}
	
	// elements - variables
	private WebElement searchbar;
	private WebElement searchbaroption;
	private WebElement menu;
	private WebElement listedmenu;

}
