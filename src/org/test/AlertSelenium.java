package org.test;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertSelenium {
	public static void main(String[] args) throws InterruptedException {
		//Boot chrome browser
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\ADMIN\\eclipse-workspace\\SeleniumProject\\Driver\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		driver.navigate().to("https://demo.automationtesting.in/Alerts.html");
		driver.manage().window().maximize();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//button)[2]")).click();
		
		//To entre alert
		Alert a = driver.switchTo().alert();
		Thread.sleep(1000);
		a.accept();
		
		driver.findElement(By.xpath("(//a[contains(text(),'Alert with OK')])[2]")).click();
		driver.findElement(By.xpath("(//button)[3]")).click();
		
		//using dismiss methos
		
		a.dismiss();
		
		WebElement calcel = driver.findElement(By.xpath("//p[@id=\"demo\"]"));
		String text = calcel.getText();
		System.out.println(text);
		
		//using send keys
		driver.findElement(By.xpath("(//a[contains(text(),'Alert with')])[3]")).click();
		driver.findElement(By.xpath("(//button[contains(text(),'click the button')])[3]")).click();
		String text2 = a.getText();
		System.out.println(text2);
		
		a.sendKeys("Automation");
		a.accept();
		WebElement Text3 = driver.findElement(By.xpath("//p[@id=\"demo1\"]"));
		String getText = Text3.getText();
		System.out.println(getText);
		
		
		
		
		

}}

