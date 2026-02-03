package org.testselenium;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import groovyjarjarantlr4.v4.codegen.model.Action;

public class ClassA {
	
	public static void main(String[] args) throws InterruptedException {
		// Actions, Select (dropdown - single/multi)
		// windows handling, screenshot, scrollup scrolldown, waits
		// dynamic - real time / xpath axes (following/preceding)
	
		// WebDriver = Interface
		// type -> focus -> relative / absolute
		// absolute xpath -> testers wont prefer all the time -> bcz from root node to desired node (single /(slash))
		// relative xpath -> most preferable all the time -> bcz it is finding desired node directly (double //)
		// tagname[@attributename='attributevalue']
		
		// text() based xpath => tagname[text()='text']
		// contains() => tagname(contains(attributename(),'attributevalue'))
		
		// Actions class -> mouse over interactions
		// movetToElement, dragAndDrop, rightClick, doubleClick
		// intialization
//		WebDriver driver = new ChromeDriver();
//		driver.get("https://demo.automationtesting.in/Register.html");
//		driver.manage().window().maximize();
//		// sleep time - Thread.sleep(); static wait
//		// dynamic wait -> implicit, explicit, fluent(tricky)
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
//		
//		WebElement interaction = driver.findElement(By.xpath("//a[text()='Interactions ']"));
//		WebElement dragdrop = driver.findElement(By.xpath("//a[text()='Drag and Drop ']"));
//		
//		
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
//		
//		Actions actions = new Actions(driver);
//		actions.moveToElement(interaction).moveToElement(dragdrop).build().perform();
//		
//		// element name = stat
//		actions.moveToElement(interaction).moveToElement(dragdrop).moveToElement(dragdrop).click().build().perform();
//		// build() - collection all the mouse action and make it ready for actions/perform
//		// perform() - real action will be performed whatever build happened
//		
//		// source - the element which you are going to take/move/drag
//		// dest - the element where we are going to put/drop the source element
//		actions.dragAndDrop(source, dest).perform();
//		
//		// right click
//		actions.contextClick(element).perform();
//		
//		actions.doubleClick(element).perform();
//		
//		System.out.println("code completed");
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Register.html");
		driver.manage().window().maximize();
		
		// Select Class and Dropdown
	
		WebElement skills = driver.findElement(By.id("Skills"));
		
		Select select = new Select(skills);
		
		select.selectByIndex(5);
		
		// how to get all the options to be printed in console
		// diff btw WebElement and List<WebElement>
		// WebElement - single element -> whenever we try to find a single element we get return as WebElement
		// List<WebElement> - multiple elements
		   // whenever we try to find a multiple elements we get return as List<WebElement>
		List<WebElement> options = select.getOptions();
		
		for (int i = 0; i < options.size(); i++) {
			System.out.println(options.get(i).getText());
		}
		
		for (WebElement webElement : options) {
			System.out.println(webElement.getText());
		}
		
		// size of the dropdown
		int size = options.size();
		
//		// two select options -> single select and multi select
//		
//		// multi select
//		
//		// methods you can try
//		select.selectByIndex(0);
//		
//		select.deselectByIndex(4);
//		
//		select.deselectAll();
//		
//		select.getFirstSelectedOption();
//		
//		select.getAllSelectedOptions();
		
		// Scroll up and Scroll down -> JavaScriptExecutor (Interface)
		// important method -> executeScript()
		WebElement gender = driver.findElement(By.xpath("//label[text()='Gender*']"));
		
		JavascriptExecutor executor = (JavascriptExecutor) driver;
		// scroll down
//		executor.executeScript("arguments[0].scrollIntoView(true)", gender,ele2,ele3);
		
		Thread.sleep(2000);
		// scroll up
		executor.executeScript("arguments[0].scrollIntoView(false)", gender);
		
		// to click
		executor.executeScript("arguments[0].click()", args);
		
		// set attribute / setting value
		executor.executeScript("arguments[0].setAttribute('data', value)", args);
		
		// get attribute value
		executor.executeScript("return arguments[0].getAttribute('value')", args);
		
		
		
		
		
		
	}

}

















