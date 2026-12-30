package com.actions;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Working_with_KeyBoard {

	public static void main(String[] args) {
		WebDriver driver= new ChromeDriver();
driver.get("https://www.selenium.dev/selenium/web/web-form.html");

WebElement textfield=driver.findElement(By.xpath("//input[@id='my-text-id']"));
Actions act= new Actions(driver);
act.moveToElement(textfield).click().sendKeys("Anukula").keyDown(Keys.CONTROL).sendKeys("a").sendKeys("c").keyUp(Keys.CONTROL).keyDown(Keys.TAB).keyUp(Keys.TAB).keyDown(Keys.CONTROL).sendKeys("V").keyUp(Keys.CONTROL).perform();
	}

}
