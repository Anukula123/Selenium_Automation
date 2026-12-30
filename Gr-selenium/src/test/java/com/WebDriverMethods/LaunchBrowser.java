package com.WebDriverMethods;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LaunchBrowser {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.xpath("//a[normalize-space()='Register']")).click();
		
		WebElement male = driver.findElement(By.id("gender-male"));
		male.click();
		if(male.isSelected())
		{
			System.out.println("male is selected");
		}
		else {
			WebElement female = driver.findElement(By.id("gender-female"));
			female.click();
			System.out.println(female);
			}
		driver.findElement(By.id("FirstName")).sendKeys("Anukula");
		driver.findElement(By.id("LastName")).sendKeys("biswal");
		driver.findElement(By.id("Email")).sendKeys("anu@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("123ab");
		driver.findElement(By.id("ConfirmPassword")).sendKeys("123ab");
		driver.findElement(By.id("register-button")).click();
	   
	}
	}

	

