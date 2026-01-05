/*
3) double click
 	getText() vs getAttribute(attribute)
 	
 	<input id="xyz">welcome</input>
 	
 	getText() --> return the inner text -->welcome
 	getAttribute("id") --> return the value of attribute --> xyz
 */

package Actions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DoubleClickAction {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();

		driver.get("https://www.w3schools.com/tags/tryit.asp?filename=tryhtml5_ev_ondblclick3");
		
		driver.manage().window().maximize();
		
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		//Switch to frame
		driver.switchTo().frame("iframeResult");
		
		WebElement box1= driver.findElement(By.xpath("//input[@id='field1']"));
		WebElement box2= driver.findElement(By.xpath("//input[@id='field2']"));
		
		 WebElement button=driver.findElement(By.xpath("//button[normalize-space()='Copy Text']"));
		
		box1.clear();// clear box1
		box1.sendKeys("Welcome");
		
		//Double click action on the button
		
		Actions act=new Actions(driver);
		act.doubleClick(button).perform();
		
		//Validation: box2 should contains "Welcome"
		String text=box2.getAttribute("value");
		
		if(text.equals("Welcome"))
		{
			System.out.println("Text Copied");
		}else 
		{
			System.out.println("Text Not Copied Properly");
		}

	}

}
