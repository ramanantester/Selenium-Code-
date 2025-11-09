package org.test;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebTableSelenium extends DebugClass{
	static String text;
	public static void main(String[] args) {
		//Boot chrome browser
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\ADMIN\\eclipse-workspace\\SeleniumProject\\Driver\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		driver.navigate().to("https://www.techlistic.com/2017/02/automate-demo-web-table-with-selenium.html");
		driver.manage().window().maximize();
		
		//Dynamic webtable
		List<WebElement> iTable = driver.findElements(By.xpath("(//table)[2]"));
		for(int i =0; i< iTable.size(); i++) {
			WebElement table = iTable.get(i);
			List<WebElement> iTBody = table.findElements(By.tagName("tbody"));//tfoot- only print foor, thead-for print head
			for(int l = 0; l< iTBody.size(); l++) {
				WebElement body = iTBody.get(l);
				List<WebElement> iRow = body.findElements(By.tagName("tr"));
			
			for(int j =0; j< iRow.size(); j++) {
				WebElement row = iRow.get(j); //if entre 1 or 2 whatever particualr row only print ,,,static webtable
				
				 List<WebElement> iData = row.findElements(By.tagName("td"));//th -for print table head
				for(int k = 0; k < iData.size(); k++) {
					WebElement data = iData.get(k);
					
					text = data.getText();
			//		System.out.println(text);         
					//Static webtable to print only particular value
					if(text.equals("Dubai")) {
						startingPoint();
						System.out.println("Country Name "+iData.get(k).getText());
						System.out.println("Column is "+k);
						System.out.println("Row is "+j);
						endingPoint("Successfully Verified");
					}
					
					
				}
				
			}
		}
			

}}}

