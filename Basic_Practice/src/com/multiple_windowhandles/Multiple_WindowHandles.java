package com.multiple_windowhandles;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
public class Multiple_WindowHandles {

	public static void main(String[] args) {
		WebDriver driver= new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://jstestingacademy.co.in/qa-demo/alerts/windows.html");
		String windowhandle=driver.getWindowHandle();
		System.out.println(windowhandle);
		System.out.println(driver.getTitle());
		
		System.out.println("#####################");
		
		driver.findElement(By.xpath("//button[@id='tab-button']")).click();
	
		Set<String>allwindowhandles=driver.getWindowHandles();
		//System.out.println(allwindowhandles);
		for(String window1:allwindowhandles)
		{
			if(!(window1.equals(windowhandle)))
			{
				driver.switchTo().window(window1);
				break;
			}
		}
		
		String tabHandle=driver.getWindowHandle();
		System.out.println(tabHandle);
		System.out.println(driver.findElement(By.xpath("//p[@id='sample-text']")).getText());
        driver.switchTo().window(windowhandle);
        
        System.out.println(driver.findElement(By.xpath("//a[@class='brand']")).getText());
        driver.findElement(By.xpath("//button[@id='window-message-button']")).click();
        Set<String> newwindowhandles=driver.getWindowHandles();
        for(String windows: newwindowhandles)
        {
        	if(!(windows.equals(tabHandle))&& !(windows.equals(windowhandle)))
        	{
        		driver.switchTo().window(windows);
        		break;
        	}
        }
		String windowHandle=driver.getWindowHandle();
		System.out.println(windowHandle);
		System.out.println(driver.findElement(By.xpath("//p[@id='window-message']")).getText());
		
	}

}
