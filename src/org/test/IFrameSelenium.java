package org.test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IFrameSelenium {
	public static void main(String[] args) {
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
		
		driver.findElement(By.xpath("//img[@src='Jmeter720.png']")).click();
	//	driver.switchTo().frame(1);
		
		driver.switchTo().parentFrame();  //It's move to parent 
		
	//	driver.switchTo().defaultContent();  //It's directly move to main window 

}
}
