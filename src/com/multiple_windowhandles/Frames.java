package com.multiple_windowhandles;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Frames {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("file:///C:/Users/anuku/Downloads/iframe.html");
        driver.switchTo().frame(("FR1"));
        System.out.println("switched to frame1");
  	driver.findElement(By.xpath("//ul[@class='top-menu']//a[@href='/jewelry']")).click();
  	Thread.sleep(2000);
  	driver.switchTo().parentFrame();
  WebElement txt=driver.findElement(By.xpath("//h1[text()='Welcome Viewers']"));
  System.out.println(txt.getText());
  driver.switchTo().defaultContent();
  System.out.println("parent frame");
  
 Thread.sleep(2000);
 driver.switchTo().frame("flex-shrink-2");
  }

}
