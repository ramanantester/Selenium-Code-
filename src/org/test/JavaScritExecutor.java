package org.test;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScritExecutor {
	public static void main(String[] args) throws InterruptedException {
		//Boot chrome browser
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\ADMIN\\eclipse-workspace\\SeleniumProject\\Driver\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		driver.navigate().to("https://www.facebook.com/");
	//	driver.manage().window().maximize();
		WebElement user = driver.findElement(By.id("email"));
		WebElement pass = driver.findElement(By.id("pass"));
		WebElement trms = driver.findElement(By.linkText("Terms"));
		
		
		WebElement login = driver.findElement(By.xpath("//button[@type=\"submit\"]"));
		
		//JavaScriptExecutor
		//sendkey
		JavascriptExecutor js = (JavascriptExecutor)driver;
	//	js.executeScript("arguments[0].setAttribute('value','Ram@1997')", user);
		
		//Getattribute
	//	Object gettattribute = js.executeScript("return arguments[0].getAttribute('value')", user);
	//	System.out.println(gettattribute);
		
		
		//click usingJs
	//	js.executeScript("arguments[0].click()", login);
		
		Thread.sleep(3000);  //3000ms stop
		//ScrollDown
		js.executeScript("arguments[0].scrollIntoView(true)", trms);
		
		//Scrollup
		js.executeScript("arguments[0].scrollIntoView(false)", user);
		
		
		
		
		
		

}
}
