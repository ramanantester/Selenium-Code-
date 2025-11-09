package org.test;

import org.openqa.selenium.WebDriver;



import org.openqa.selenium.chrome.ChromeDriver;


public class SeleniumTest {
	public static void main(String[] args) {
		//Boot chrome browser
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\ADMIN\\eclipse-workspace\\SeleniumProject\\Driver\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		
		
		//driver.get("https://www.facebook.com/");
		//or
		driver.navigate().to("https://www.facebook.com/");
		driver.navigate().back();//backword
		driver.navigate().forward();//forward
		driver.navigate().refresh();//Refresh button
		driver.manage().window().maximize();//Maximize window
	//	driver.close();//to close tab
		
		
		//SeleniumMethods
		//To verify launch url
		String currentUrl = driver.getCurrentUrl();
		System.out.println(currentUrl);
		
		//To get title
		String title = driver.getTitle();
		System.out.println(title);
		
		//Get Page source
		String pagesource = driver.getPageSource();
		System.out.println(pagesource);
		driver.quit();// To close total browser

		
	}
}
