package org.test;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class MultipleDropDownConcept {
	public static void main(String[] args) {
		//Boot chrome browser
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\ADMIN\\eclipse-workspace\\SeleniumProject\\Driver\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		//Multiple Dropdown
		driver.navigate().to("https://output.jsbin.com/osebed/2");
		driver.manage().window().maximize();
		WebElement sel = driver.findElement(By.xpath("//select"));
		
		Select s = new Select(sel);
		boolean multiple1 = s.isMultiple();
		System.out.println(multiple1);
		
		//Multiple dropdown selection
		s.selectByIndex(0);
		s.selectByIndex(1);
		s.selectByIndex(2);
		
		//Which first selector
		WebElement Firstselect = s.getFirstSelectedOption();
		System.out.println("This first select is "+Firstselect.getText());
		
		//to find selection list
		List<WebElement> all = s.getAllSelectedOptions();
		for(int i = 0; i< all.size(); i++) {
			System.out.println(all.get(i).getText());
		}
		
		//deslect option
		
		s.deselectByVisibleText("Orange");
		
		s.deselectAll();
		
		//To print all dropdown names
		List<WebElement> options = 	s.getOptions();
		for (int i =0; i<options.size(); i++) {
			
			WebElement webElement = options.get(i);
			String text = webElement.getText();
			System.out.println(text);
	}

}}
