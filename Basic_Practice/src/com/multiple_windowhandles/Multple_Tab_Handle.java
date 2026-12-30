package com.multiple_windowhandles;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Multple_Tab_Handle {

	public static void main(String[] args) throws InterruptedException {
	WebDriver driver= new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get("https://vinothqaacademy.com/multiple-windows/");
	String s=driver.getWindowHandle();
	System.out.println(s);
	System.out.println(driver.getTitle());
	
	Thread.sleep(5000);
	
	driver.findElement(By.xpath("//button[@name='145newbrowsertab234']")).click();
	Set<String>allwindowhandles=driver.getWindowHandles();
	for(String window1:allwindowhandles)
	{
		if(!(window1.equals(s)))
		{
			driver.switchTo().window(window1);
			break;
		}
	}
	
	WebElement txt1=driver.findElement(By.xpath("//table[@id='details']//input[@id='nameInput']"));
	txt1.sendKeys("ABC");
	//System.out.println(txt1);
	
	WebElement txt2=driver.findElement(By.xpath("//table[@id='details']//input[@id='roleInput']"));
	txt2.sendKeys("tester");
	//System.out.println(txt2);
	
	WebElement txt3=driver.findElement(By.xpath("//table[@id='details']//input[@id='emailInput']"));
	txt3.sendKeys("abc@123");
	//System.out.println(txt3);
	
	WebElement txt4=driver.findElement(By.xpath("//table[@id='details']//input[@id='locationInput']"));
	txt4.sendKeys("HYD");
	//System.out.println(txt4);
	
	WebElement txt5=driver.findElement(By.xpath("//table[@id='details']//input[@id='departmentInput']"));
	txt5.sendKeys("IT");
	//System.out.println(txt5);
	
	driver.findElement(By.xpath("//button[@id='addBtn']")).click();


List<WebElement> rows = driver.findElements(By.xpath("//table[@id='myTable']/tbody/tr"));

WebElement lastRow = rows.get(rows.size() - 1);
System.out.println(lastRow.getText());
			
	}

}
