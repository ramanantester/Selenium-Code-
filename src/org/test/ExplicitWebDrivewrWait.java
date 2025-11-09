package org.test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitWebDrivewrWait {
	public static void main(String[] args) throws Throwable {
		//Boot chrome browser
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\ADMIN\\eclipse-workspace\\SeleniumProject\\Driver\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		driver.navigate().to("https://demo.guru99.com/test/guru99home/");
		
		//Implicit waits
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(100)); 
		//if give 20th line implecit wait all next line is common max 100sec if complete within sec it will move nect line
		driver.manage().window().maximize();
		WebElement element = driver.findElement(By.id("a077aa5e"));
		
		
		
		driver.switchTo().frame(element);//method overloading
		
	WebElement locator = 	driver.findElement(By.xpath("//img[@src='Jmeter720.png']"));
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)); //That click max wait time 10 sec
	wait.until(ExpectedConditions.elementToBeClickable(locator));
	
	//Fluent wait-- we can able to set sec or min or hr
	// ✅ Fluent Wait
		//	Wait<WebDriver> fwait = new FluentWait<WebDriver>(driver)
				//	.withTimeout(Duration.ofSeconds(20))        // max wait time
			//		.pollingEvery(Duration.ofSeconds(2))        // check every 2 seconds
				//    	.ignoring(NoSuchElementException.class);     // ignore if element not found
}

}
