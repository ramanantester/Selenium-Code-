package org.test;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDownConcept {
	public static void main(String[] args) {
		//Boot chrome browser
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\ADMIN\\eclipse-workspace\\SeleniumProject\\Driver\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		driver.navigate().to("https://demo.guru99.com/test/newtours/register.php");
		driver.manage().window().maximize();
		//Dropdown xpath
		WebElement sel = driver.findElement(By.xpath("//select"));
		
		//DropDown
		Select s = new Select(sel);
		//select by index n-1
		s.selectByIndex(1);
		
		//Selectby value
		s.selectByValue("BAKER ISLAND");
		
		//To verify multiple or single drop down
		boolean multiple = s.isMultiple();
		System.out.println(multiple);
		
		//Select by visible text--only visible text not inspect
		s.selectByVisibleText("ARUBA");
		
		//To print all dropdown names
	List<WebElement> options = 	s.getOptions();
	for (int i =0; i<options.size(); i++) {
		
		WebElement webElement = options.get(i);
		String text = webElement.getText();
		System.out.println(text);
		
		
	}
	driver.close();
	
	
	
	

}}
