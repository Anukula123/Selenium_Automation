package com.WebDriverMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locator {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
//		driver.get("https://www.naukri.com/registration/createAccount?othersrcp=571&wExp=N&srcTemplate=registerfree468x60&utm_source=google&utm_medium=cpc&utm_campaign=Brandcom&gclsrc=aw.ds&gad_source=1&gad_campaignid=292348446&gbraid=0AAAAADLp3cFgav7E8YzSWWb2F6fUQXqW3&gclid=CjwKCAjw9PvWBhAxEiwAddzYyWYhWdAFQw_GKm4t8oIAQUlRbR2dpaeH9HMBWkFVQwSN4KkWRaiVGRoCC3IQAvD_BwE");
//		Thread.sleep(2000);
//	WebElement firstname = driver.findElement(By.cssSelector("input[placeholder=\"What is your name?\"]"));
//	firstname.sendKeys("Anukula");
//	WebElement email= driver.findElement(By.cssSelector("input[placeholder=\"Tell us your Email ID\"]"));
//	email.sendKeys("Anukula@55");
//	WebElement pwd = driver.findElement(By.cssSelector("input[placeholder=\"(Minimum 6 characters)\""));
//	pwd.sendKeys("Anukula!123");
		
	//WebDriver driver= new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		
		
//	WebElement text = driver.findElement(By.xpath("//p[contains (text(), 'Feel free to shop around')]"));
//			
//	System.out.println(text.getText());
//	
//	WebElement text1 = driver.findElement(By.xpath("//p[contains (text(), 'Feel free to shop around')]"));
//		
//	System.out.println(text1.getText());
		
//		WebElement text = driver.findElement(By.xpath("//label[text()='Excellent'/../..//input[@id='pollanswers-1']))";
//        text.click();
	
	
	}
	

}
