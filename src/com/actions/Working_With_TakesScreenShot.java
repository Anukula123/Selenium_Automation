package com.actions;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.io.IOException;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
public class Working_With_TakesScreenShot {
	public static void main(String[] args) throws IOException
	{
		WebDriver driver= new ChromeDriver();
	  driver.get("https://demowebshop.tricentis.com/login");	
	  
	  Random rand = new Random();
	  int randint = rand.nextInt(1000);
	  // full page Screenshot
	  TakesScreenshot ts = (TakesScreenshot) driver;
	  File src=ts.getScreenshotAs(OutputType.FILE);
	  File dec=new File("./ScreenShoot/"+randint+"page.png");
	  FileHandler.copy(src, dec);
	  // capture the element
	  
	  WebElement ele=driver.findElement(By.xpath("//input[@value='Log in']"));
	  TakesScreenshot ts1=(TakesScreenshot)ele;
	  File src1=ts1.getScreenshotAs(OutputType.FILE);
	  File dec1=new File("./ScreenShoot/"+randint+"Login.png");
	  FileHandler.copy(src1, dec1);
	  
	}
}

