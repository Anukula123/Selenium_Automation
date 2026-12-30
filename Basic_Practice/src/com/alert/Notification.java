package com.alert;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Notification {

	public static void main(String[] args) throws InterruptedException {
WebDriver driver= new ChromeDriver();
driver.manage().window().maximize();
driver.get("https://the-internet.herokuapp.com/javascript_alerts");

//Normal alert Ok buttom

/*driver.findElement(By.xpath("//button[contains(text(),'Alert')]")).click();
Alert alert=driver.switchTo().alert();
System.out.println(alert.getText());
alert.accept();
Thread.sleep(2000);
//System.out.println(alert.getText());
WebElement text=driver.findElement(By.id("result"));

System.out.println(text.getText());
*/


//conformation alert

//driver.findElement(By.xpath("//button[contains(text(),'Confirm')]")).click();
//Alert alert=driver.switchTo().alert();

//alert.accept();
//WebElement text=driver.findElement(By.id("result"));
//System.out.println(text.getText());

//alert.dismiss();
//WebElement text1=driver.findElement(By.id("result"));
//Thread.sleep(2000);
//System.out.println(text1.getText());


//prompt alert

driver.findElement(By.xpath("//button[contains(text(),'Prompt')]")).click();
Alert alert=driver.switchTo().alert();
System.out.println(alert.getText());
alert.sendKeys("Anukula");

alert.accept();
Thread.sleep(2000);
WebElement text1=driver.findElement(By.id("result"));
System.out.println(text1.getText());
	}

}
