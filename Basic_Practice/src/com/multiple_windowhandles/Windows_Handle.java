package com.multiple_windowhandles;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Windows_Handle {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demoapps.qspiders.com/ui/browser?sublist=0");
		String s=driver.getWindowHandle();
		System.out.println(s);
		System.out.println(driver.getTitle());
		
//		driver.findElement(By.xpath("//button[@class=\\\"mt-4 px-4 py-2 bg-orange-600 text-white font-semibold rounded hover:bg-orange-500\\\"][1]\"")).click();
			driver.findElement(By.xpath("//button[@class=\"mt-4 px-4 py-2 bg-orange-600 text-white font-semibold rounded hover:bg-orange-500\"][1]")).click();
		Set<String>allwindowhandles=driver.getWindowHandles();
		for(String window1:allwindowhandles)
		{
			if(!(window1.equals(s)))
			{
				driver.switchTo().window(window1);
				break;
			}
		}
		
		Thread.sleep(2000);
		WebElement ele=driver.findElement(By.xpath("//h1[text()='Luxury Watch']"));
		System.out.println(ele.getText());
		WebElement ele2=driver.findElement(By.xpath("//p[@class='text-gray-800 font-semibold text-lg mb-3']"));
		System.out.println(ele2.getText());
		String s1=driver.getWindowHandle();
		System.out.println(s1);
		
		WebElement ele3=driver.findElement(By.xpath("//h2[@class=\\\"text-lg font-semibold text-gray-800\\\"]/following-sibling::p[text() = '499.99']"));
		
System.out.println(ele3);
		
		
	}
	

}
