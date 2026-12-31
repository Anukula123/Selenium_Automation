package com.actions;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Working_With_Keword {

	public static void main(String[] args) {
		 WebDriver driver = new ChromeDriver();

	        driver.get("https://demowebshop.tricentis.com/");

	        WebElement txt = driver.findElement(
	            By.xpath("//input[@id='newsletter-email']"));

	        Actions act = new Actions(driver);

	        // Enter email
	        act.moveToElement(txt)
	           .click()
	           .sendKeys("Anukula123@gmail.com")
	           .perform();

	        // Ctrl + A
	        act.keyDown(Keys.CONTROL)
	           .sendKeys("a")
	           .keyUp(Keys.CONTROL)
	           .perform();

	        // Ctrl + C
	        act.keyDown(Keys.CONTROL)
	           .sendKeys("c")
	           .keyUp(Keys.CONTROL)
	           .perform();

	        // Ctrl + V
	        act.keyDown(Keys.CONTROL)
	           .sendKeys("v")
	           .keyUp(Keys.CONTROL)
	           .perform();

	        // Press TAB
	        act.sendKeys(Keys.TAB).perform();

	        // Press ENTER
	        act.sendKeys(Keys.ENTER).perform();

	        WebElement clk = driver.findElement(
	            By.xpath("//input[@id='newsletter-subscribe-button']"));

	        clk.click();

	        WebElement ele = driver.findElement(
	            By.xpath("//div[@class='newsletter-result-block']"));

	        act.moveToElement(ele).perform();

	        System.out.println(ele.getText());
	}

}
