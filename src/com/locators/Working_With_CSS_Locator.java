package com.locators;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Working_With_CSS_Locator {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(100));
		driver.manage().window().maximize();
		driver.get(" https://demowebshop.tricentis.com/");
		//driver.findElement(By.cssSelector("input.search-box-text.ui-autocomplete-input")).sendKeys("Anukula");
		
		driver.findElement(By.cssSelector("input#newsletter-email")).sendKeys("anukula1@gmail.com");
		driver.findElement(By.cssSelector("input#newsletter-subscribe-button")).click();
		Thread.sleep(2000);
		WebElement text =driver.findElement(By.cssSelector("div.newsletter-result-block"));
		System.out.println(text.getText());


	}

}
