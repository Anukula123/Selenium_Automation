package com.alert;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alert_Practice {

	public static void main(String[] args) throws InterruptedException {
	
			WebDriver driver= new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://demoapps.qspiders.com/ui/alert?sublist=0");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//td[contains(text() ,'HP Envy')]/preceding-sibling::td/input")).click();
			
			Thread.sleep(2000);
			
			driver.findElement(By.xpath("//button[@id='deleteButton']")).click();
			
			Thread.sleep(2000);
			
			Alert alert  = driver.switchTo().alert();
			Thread.sleep(2000);
			
			alert.accept();
			
			Thread.sleep(2000);
			
			driver.findElement(By.xpath("//a[text() = 'Prompt']")).click();
			
			Thread.sleep(2000);
			
			driver.findElement(By.xpath("//td[text() = 'HP Envy']/preceding-sibling::td/input")).click();
			Thread.sleep(2000);
			
			
			driver.findElement(By.xpath("//button[@id='deleteButton']")).click();
			
			Thread.sleep(2000);
			Alert alert2 = driver.switchTo().alert();
			alert2.sendKeys("Anukula");
			Thread.sleep(2000);
			alert2.accept();
		
				Thread.sleep(2000);
				String msg =driver.findElement(By.xpath("//section[text() ='Anukula']")).getText();
				System.out.println(msg);

	}

}
