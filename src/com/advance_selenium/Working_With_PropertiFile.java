package com.advance_selenium;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Working_With_PropertiFile {

	public static void main(String[] args) throws IOException {
		FileInputStream file=new FileInputStream("C:\\Users\\anuku\\OneDrive\\Desktop\\commondata.properties");
		Properties ps= new Properties();
		ps.load(file);
		
	String browser=	ps.getProperty("Browser");
	String url=	ps.getProperty("Url");
	String username =ps.getProperty("Username");
	String password=	ps.getProperty("Password");
	
	System.out.println(browser);
    System.out.println(url);
    System.out.println(username);
    System.out.println(password);

	
	WebDriver driver=null;
		if(browser.equals("chrome"))
		{
			driver=new ChromeDriver();
			
		}
		else if(browser.equals("edge"))
		{
			driver=new EdgeDriver();
		}
		else {
			driver=new ChromeDriver();
		}
		
driver.manage().window().maximize();
driver.get(url);
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys(username);
driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys(password);
driver.findElement(By.xpath("//button[@type='submit']")).click();

	}

}
