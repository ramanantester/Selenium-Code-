package org.test;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragonDrp {
	public static void main(String[] args) throws IOException {
		//Boot chrome browser
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\ADMIN\\eclipse-workspace\\SeleniumProject\\Driver\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		driver.navigate().to("https://demo.guru99.com/test/drag_drop.html");
		driver.manage().window().maximize();
		WebElement bank = driver.findElement(By.xpath("//a[contains(text(),'BANK ')]"));
	WebElement place = 	driver.findElement(By.xpath("(//li[contains(@class,'placeholder')])[1]"));
	
	WebElement amt = driver.findElement(By.xpath("(//a[contains(text(),' 5000')])[1]"));
	WebElement plc = driver.findElement(By.xpath("(//li[contains(@class,'placeholder')])[2]"));
	
	Actions acc = new Actions(driver);
	acc.dragAndDrop(bank, place).perform(); //From and to place drag letters
	
	acc.dragAndDrop(amt, plc).perform();
	
	TakesScreenshot tk = (TakesScreenshot)driver; //take screenshot interface
     File src =	tk.getScreenshotAs(OutputType.FILE); //To save type like file png whatever
     File desc = new File("C:\\Users\\ADMIN\\eclipse-workspace\\SeleniumProject\\Driver\\DragonDrop");//Path code
	
     FileUtils.copyFile(src, desc);
	

}
}
	
