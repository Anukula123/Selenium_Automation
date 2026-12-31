package com.selenium;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
public class Day2 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(100));
		driver.get("https://practicetestautomation.com/practice-test-login/");
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement username = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("username")));
        username.sendKeys("student");
        
		WebDriverWait wait1= new WebDriverWait(driver,Duration.ofSeconds(10));
		WebElement password=wait1.until(ExpectedConditions.visibilityOfElementLocated(By.id("password")));
		password.sendKeys("Password123");
		
		WebElement submit=driver.findElement(By.id("submit"));
		submit.click();
		
		WebElement text = driver.findElement(By.xpath("//div[@class='post-content']/p/strong[contains(text(),'Congratulations student. You successfully logged in')]"));
        System.out.println(text.getText());
		
		driver.quit();
		
	}

}
