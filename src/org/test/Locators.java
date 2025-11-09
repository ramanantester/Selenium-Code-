package org.test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locators {
	public static void main(String[] args) {
System.setProperty("webdriver.chrome.driver", "C:\\Users\\ADMIN\\eclipse-workspace\\SeleniumProject\\Driver\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		driver.navigate().to("https://www.facebook.com/");
		driver.manage().window().maximize();
		
		
		
		WebElement user = driver.findElement(By.id("email"));
		user.sendKeys("8608770428");
		
		WebElement password = driver.findElement(By.name("pass"));
		password.sendKeys("Ramanan@1997");
		
		//Verify password values
		String attribute = password.getAttribute("value");
		System.out.println(attribute);
		
		
		//Xpath
		WebElement login = driver.findElement(By.xpath("//button[@type=\"submit\"]"));
	//	login.click();
	//	driver.navigate().back();
		WebElement loginText = driver.findElement(By.xpath("//button[text()='Log in']"));
	//	loginText.click();
//		driver.navigate().back();
		
		//login using contains attribute name & value
		WebElement login2 = driver.findElement(By.xpath("//button[contains(@type,'sub')]"));
	//	login2.click();
		
		
		//linkText---need to entre full text
		WebElement forget = driver.findElement(By.linkText("Forgotten password?"));
		forget.click();
		driver.navigate().back();
		
		//using attname with number
		driver.findElement(By.xpath("(//a)[2]")).click();
		driver.navigate().back();
		
		//partiallyLinkText---we can entre few text no need all text
		driver.findElement(By.partialLinkText("Forgotten ")).click();
		driver.navigate().back();
		
		//Locators using Contains
				WebElement contains = driver.findElement(By.xpath("//h2[contains(text(),'Facebook')]"));
				String text = contains.getText();
				System.out.println(text);
				
		
		
		
	}

}
       