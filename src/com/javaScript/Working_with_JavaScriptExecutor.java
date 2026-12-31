package com.javaScript;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Working_with_JavaScriptExecutor {

	public static void main(String[] args) throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	driver.get("https://demowebshop.tricentis.com/");
    JavascriptExecutor js=(JavascriptExecutor)driver;
    WebElement ele= driver.findElement(By.xpath("//a[@class='ico-register']"));
    js.executeScript("arguments[0].click()", ele);
    Thread.sleep(2000);
    
    WebElement mbtn=driver.findElement(By.xpath("//input[@id='gender-male']"));
    js.executeScript("arguments[0].click()", mbtn);
    WebElement txt1=driver.findElement(By.xpath("//input[@id='FirstName']"));
    WebElement txt2=driver.findElement(By.xpath("//input[@id='LastName']"));
    WebElement txt3= driver.findElement(By.xpath("//input[@name='Email']"));
    js.executeScript("arguments[0].value='Anukula';arguments[1].value='Biswal';arguments[2].value='Biw12@gmail.com'",txt1,txt2,txt3);
    
    WebElement pwd=driver.findElement(By.id("Password"));
    WebElement cpwd=driver.findElement(By.id("ConfirmPassword"));
    js.executeScript("arguments[0].value='Anu@123';arguments[1].value='Anu@123'",pwd,cpwd );
    
  WebElement rbtn= driver.findElement(By.id("register-button"));
  js.executeScript("arguments[0].click()",rbtn);
  
  WebElement txt4 = driver.findElement(By.xpath("//div[@class='result']"));

  String text = (String) js.executeScript("return arguments[0].innerText;",txt4);

  System.out.println(text);
  
  WebElement btn=driver.findElement(By.xpath("//input[@value='Continue']"));
  js.executeScript("arguments[0].click()", btn);
  
  js.executeScript("document.getElementById('pollanswers-1').click();");
  js.executeScript("document.getElementById('vote-poll-1').click();");
  Thread.sleep(2000);
  
  Thread.sleep(3000);

  WebElement txt5 = driver.findElement(By.xpath("//ul[@class='poll-results']"));

  String texyoutput = (String) js.executeScript( "return arguments[0].innerText;",txt5);

  System.out.println(texyoutput);

	}

}
