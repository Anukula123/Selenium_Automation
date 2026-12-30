package com.javaScript;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
public class Working_With_JavaScript {

	public static void main(String[] args) throws InterruptedException {
	WebDriver driver= new ChromeDriver();
	driver.get("https://demowebshop.tricentis.com/");
	JavascriptExecutor js = (JavascriptExecutor) driver;
	js.executeScript("document.getElementById('small-searchterms').value='Books';");
//
	WebElement searchbtn = driver.findElement(By.xpath("//input[@type='submit']"));

	js.executeScript("arguments[0].click()", searchbtn);
	
	Thread.sleep(2000);
//
	WebElement newsletter = driver.findElement(By.xpath("//input[@id='newsletter-email']"));
//
	WebElement sbsBtn = driver.findElement(By.id("newsletter-subscribe-button"));
//
	js.executeScript("arguments[0].value='admin@admin.com';arguments[1].click()", newsletter, sbsBtn);
//	
	Thread.sleep(2000);
//	
	String textOp = (String) js.executeScript("return document.getElementById('newsletter-result-block').innerText;");
	System.out.println(textOp);
//	driver.quit();
}
 


}

