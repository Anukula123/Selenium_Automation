package com.multiple_windowhandles;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Working_With_LanDrioDown {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("https://www.amazon.in/");

        driver.findElement(By.id("icp-nav-flyout")).click();

        Thread.sleep(2000);

        driver.findElement(By.xpath("//input[@value='mr_IN']/../../..")).click();

        Thread.sleep(2000);

        driver.findElement(By.xpath("//span[@id='icp-save-button-announce']/../..")).click();

        Thread.sleep(5000);

        String text = driver.getPageSource();

        if(text.contains("मोबाईल्स"))
        {
            System.out.println("Language changed successfully to Marathi");
        }
        else
        {
            System.out.println("Language change failed");
        }
    }
}