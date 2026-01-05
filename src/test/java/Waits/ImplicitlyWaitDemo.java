package Waits;

import java.time.Duration;
/*
 * Implicit wait
 * driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
 * Adv:
 * 1. single time/one statement
 * 2. it will not wait till maximum time if the element is available
 * 3. Applicable for all the elements
 * 4. Easy to use
 * 
 * Disadvantage
 * 1. if the time is not sufficient then you will get exception
 */


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ImplicitlyWaitDemo {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));//implicit
	
		
		driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
		
		driver.close();

	}

}
