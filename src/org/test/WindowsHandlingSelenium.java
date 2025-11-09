package org.test;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowsHandlingSelenium {
	public static void main(String[] args) {
		//Boot chrome browser
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\ADMIN\\eclipse-workspace\\SeleniumProject\\Driver\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		driver.navigate().to("https://www.flipkart.com/");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//input[@type=\"text\"]")).sendKeys("Redmi mobiles");
		driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();
		driver.findElement(By.xpath("(//div[@class='KzDlHZ'])[1]")).click();
		
		//WindowsHandling
		
		//To find parent window
		 String Parent = driver.getWindowHandle();// to find parent
		 Set<String> child = driver.getWindowHandles();// to find child not allow duplicates
		 for(String X : child) {
			 if(!Parent.equals(X)) {
				 driver.switchTo().window(X);
				 
			 }
		 }
		WebElement gettext =  driver.findElement(By.xpath("//span[@class='VU-ZEz']"));
		String text = gettext.getText();
		System.out.println(text);
		 
	}

}
