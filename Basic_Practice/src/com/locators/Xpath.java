package com.locators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Xpath {

	public static void main(String[] args) throws InterruptedException {
	WebDriver driver= new ChromeDriver();
	driver.get("https://www.testmuai.com/selenium-playground/select-dropdown-demo/");
	/* driver.findElement(By.xpath("//select[@id=\"select-demo\"]")).click();
	WebElement element=driver.findElement(By.xpath("//select[@id=\"select-demo\"]"));
	//single select
	Select sc= new Select(element);
	sc.selectByValue("Sunday");
	WebElement text=driver.findElement(By.xpath("//p[@class=\"selected-value text-size-14\"]"));
	Thread.sleep(100);
	System.out.println(text.getText()); */
	
	//MultiSelect
	
	WebElement multiselect=driver.findElement(By.xpath(" "));
	Select s= new Select(multiselect);
	s.selectByValue("Florida");
	s.selectByIndex(3);
	s.selectByVisibleText("Ohio");
	
	List<WebElement> multi_ele=s.getAllSelectedOptions();
	for (WebElement webElement : multi_ele) {
		System.out.println(webElement.getText());
		
	}

	


	}

}
