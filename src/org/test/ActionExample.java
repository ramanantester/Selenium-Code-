package org.test;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionExample {
	public static void main(String[] args) throws AWTException {
		//Boot chrome browser
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\ADMIN\\eclipse-workspace\\SeleniumProject\\Driver\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		driver.navigate().to("https://www.flipkart.com/");
		driver.manage().window().maximize();
	WebElement login =	driver.findElement(By.xpath("//div[@class=\"H6-NpN _3N4_BX\"]"));
	login.click();
	
	WebElement electronic = driver.findElement(By.xpath("//span[text()='Electronics']"));
	Actions acc = new Actions(driver);
	acc.moveToElement(electronic).perform();
	
	//Doubleclick copy
	WebElement LoginText = driver.findElement(By.xpath("//input[@class=\"r4vIwl BV+Dqf\"]"));
	LoginText.sendKeys("Ramanan");
	acc.doubleClick(LoginText).perform(); //text double click
	acc.contextClick(LoginText).perform(); //Right click
	
	//Keyboard acctions
	
	Robot r = new Robot();
	r.keyPress(KeyEvent.VK_DOWN);
	r.keyRelease(KeyEvent.VK_DOWN);
	
	r.keyPress(KeyEvent.VK_DOWN);
	r.keyRelease(KeyEvent.VK_DOWN);
	
	r.keyPress(KeyEvent.VK_DOWN);
	r.keyRelease(KeyEvent.VK_DOWN);
	
	r.keyPress(KeyEvent.VK_ENTER);
	r.keyRelease(KeyEvent.VK_ENTER);
	
	//r.keyPress(KeyEvent.VK_TAB);
	//r.keyRelease(KeyEvent.VK_TAB);
	
	r.keyPress(KeyEvent.VK_CONTROL);
	r.keyPress(KeyEvent.VK_V);
	
	r.keyRelease(KeyEvent.VK_CONTROL);
	r.keyRelease(KeyEvent.VK_V);
	
	
	
	
		
		
	}

}


