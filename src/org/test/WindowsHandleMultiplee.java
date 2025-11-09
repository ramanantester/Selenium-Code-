package org.test;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowsHandleMultiplee {
	public static void main(String[] args) throws InterruptedException {
		//Boot chrome browser
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\ADMIN\\eclipse-workspace\\SeleniumProject\\Driver\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		driver.navigate().to("https://www.flipkart.com/");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//input[@type=\"text\"]")).sendKeys("Redmi mobiles");
		//To find parent window
		 String Parent = driver.getWindowHandle();// to find parent
		driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();
		driver.findElement(By.xpath("(//div[@class='KzDlHZ'])[1]")).click();
		Thread.sleep(3000);
		driver.switchTo().window(Parent);
		driver.findElement(By.xpath("(//div[@class='KzDlHZ'])[2]")).click();
		driver.switchTo().window(Parent);
		driver.findElement(By.xpath("(//div[@class='KzDlHZ'])[3]")).click();
		
		//WindowsHandling
		
	
		 Set<String> child = driver.getWindowHandles();// to find child not allow duplicates
		 List<String> child2 = new ArrayList<String>(child);//All set move to list
		// for(String X : child) {
		//	 if(!Parent.equals(X)) {
		//		 driver.switchTo().window(X);
				 
			// }
		// }
		 driver.switchTo().window(child2.get(1));//index based if 1 is first child 2 means 2nd child
		WebElement gettext =  driver.findElement(By.xpath("//span[@class='VU-ZEz']"));
		String text = gettext.getText();
		System.out.println(text);
		 
	}

}
