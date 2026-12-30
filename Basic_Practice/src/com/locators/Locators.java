package com.locators;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locators {

	public static void main(String[] args) {
		WebDriver driver= new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(100));
		driver.manage().window().maximize();
		driver.get(" https://demowebshop.tricentis.com/");
		//id locator
		driver.findElement(By.id("newsletter-email")).sendKeys("Anukula");
		
		//xpath locator
		driver.findElement(By.xpath("//label[normalize-space()='Excellent']")).click();
		
		//className locator
		WebElement click =driver.findElement(By.className("ico-register"));
		click.click();
		
		//linkText
		WebElement click1 =driver.findElement(By.linkText("Log in"));
		click1.click();
		
		//plink
		WebElement click2 =driver.findElement(By.partialLinkText("Log"));
		click2.click();
		//name
	driver.findElement(By.name("NewsletterEmail")).sendKeys("Anukula");
	
	
	//cssSelector
	
	
		
		
		//driver.close();
		
	
	}

}
