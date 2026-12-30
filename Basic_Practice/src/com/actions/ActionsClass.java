package com.actions;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsClass {

	public static void main(String[] args) throws InterruptedException{
		WebDriver driver= new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1000));
		//driver.get("https://demowebshop.tricentis.com/");
		driver.manage().window().maximize();
		
		Actions act= new Actions(driver);
		// VERTICAL SCROLLDOWN
//		act.scrollByAmount(0, -500).perform();
//		Thread.sleep(3000);
//		
//		act.scrollByAmount(0, 500).perform();
		
		// KEYBOARD ACTION
		
	/*driver.findElement(By.xpath("//input[@id='small-searchterms']")).sendKeys("Anuu");
	WebElement ele=driver.findElement(By.xpath("//input[@class='button-1 search-box-button']"));
	act.keyDown(Keys.TAB).keyUp(Keys.TAB).click().perform();
	*/
		
		/* DRAG & DROP
		driver.get("https://selenium.qabible.in/drag-drop.php?utm_source=chatgpt.com");
		WebElement src=driver.findElement(By.xpath("//span[text()='Draggable n°1']"));
		Thread.sleep(2000);
		WebElement dec=driver.findElement(By.xpath("//div[@id='mydropzone']"));
	

		//Actions action = new Actions(driver);

		act.dragAndDrop(src,dec).perform();
			}
*/
		
		// RIGHT CLICK
		
driver.get("https://text-compare.com/");
		
	    driver.findElement(By.xpath("//textarea[@id='inputText1']")).sendKeys("Anukula");
	    
	   // Actions act=new Actions(driver);
	// Ctrl+A
	    act.keyDown(Keys.CONTROL).sendKeys("A").keyUp(Keys.CONTROL).perform();
	 // Ctrl+c
	    act.keyDown(Keys.CONTROL).sendKeys("C").keyUp(Keys.CONTROL).perform();
	 // Ctrl+tab
	    act.keyDown(Keys.TAB).keyUp(Keys.TAB).perform();
	 // Ctrl+v
	    act.keyDown(Keys.CONTROL).sendKeys("V").keyUp(Keys.CONTROL).perform();
	    
	    
	    



		
		
}
}
