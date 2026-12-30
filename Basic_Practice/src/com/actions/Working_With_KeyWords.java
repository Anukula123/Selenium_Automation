
package com.actions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Working_With_KeyWords {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1000));

        driver.get("https://demowebshop.tricentis.com/");

        WebElement txt = driver.findElement(By.xpath("//input[@id='newsletter-email']"));
        Actions act = new Actions(driver);
        act.moveToElement(txt).click().sendKeys("abc1@gmail.com").keyDown(Keys.TAB).sendKeys(Keys.ENTER).perform();
        WebElement ele = driver.findElement(By.xpath("//div[@class='newsletter-result-block']"));
     
        System.out.println(ele.getText());
    }
}
