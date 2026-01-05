/*  ---- MOUSE ACTIONS---
 		4 types
 		1. mouse hover
 		2. right click
 		3. double click
 		4. drag and drop
 	Actions : pre defined class provided in selenium
 	
 	build()- create an action
 	perform()- complete an action(perform() capable to do 2 action build and perform)
 	
 	3) double click
 	getText() vs getAttribute(attribute)
 	
 	<input id="xyz">welcome</input>
 	
 	getText() --> return the inner text -->welcome
 	getAttribute("id") --> return the value of attribute --> xyz
 	
 	Actions vs Action
 	-------------
 	Actions- it is a class, will be used to perfrom mouse actions
 	Action- interface will be used to store created actions.
 	
 */

package Actions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseHoverAction {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		//driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.get("https://vinothqaacademy.com/mouse-event/");
		//driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
//		driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
//		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("admin123");
//		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		//driver.findElement(By.xpath("//button[@id='mousehover']"));
//		
		WebElement Hovers= driver.findElement(By.xpath("//div[@class='collapse navbar-collapse pull-right']//a[contains(text(),'Free Complete QA Video Courses')]"));
		WebElement clickHover= driver.findElement(By.xpath("//div[@class='collapse navbar-collapse pull-right']//a[normalize-space()='API Manual and Automation Testing using SoapUI']"));
		
		Actions act=new Actions(driver);
		
		//Mouse hover
		//act.moveToElement(Hovers).moveToElement(clickHover).click().build().perform();
		
		act.moveToElement(Hovers).moveToElement(clickHover).click().perform(); // perform() capable to do 2 action build and perform
		
		
		

	}

}
