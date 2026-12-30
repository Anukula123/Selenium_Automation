package com.locators;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;


public class SelectClass {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		driver.get("https://www.testmuai.com/selenium-playground/select-dropdown-demo/");
		driver.findElement(By.cssSelector("#select-demo")).click();
		WebElement element = driver.findElement(By.id("select-demo"));
		
		Select sc= new Select(element);
		
//		sc.selectByValue("Monday");
//        WebElement text=driver.findElement(By.cssSelector(".selected-value.text-size-14"));
//		Thread.sleep(2000);
//		System.out.println(text.getText());
		
//		sc.selectByIndex(1);
//		WebElement text1=driver.findElement(By.cssSelector(".selected-value.text-size-14"));
//		Thread.sleep(2000);
//		System.out.println(text1.getText());
		
//		sc.selectByVisibleText("Thursday");
//		WebElement text1=driver.findElement(By.cssSelector(".selected-value.text-size-14"));
//		Thread.sleep(2000);
//		System.out.println(text1.getText());
		
		System.out.println(sc.isMultiple());// is multiple() is used to check whether the dropdrown is single or multiple
		
		   
		sc.selectByVisibleText("California");
        sc.selectByVisibleText("Florida");
        sc.selectByVisibleText("New York");

        // Get all selected options
        List<WebElement> multiple = sc.getAllSelectedOptions();

        // Print selected options
        for (WebElement webElement : multiple) {
            System.out.println(webElement.getText());
        }

        //driver.quit();
    }
	
		
		

	}


