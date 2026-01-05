/* * Explicit wait (declaration then use)
 * ------------
 * 1. conditional based, it will work more effectively.
 * 2. finding elements is inclusive(for some effectively)
 * 3. it will wait for condition to be true, then consider the time
 * 4. We need to write multiple statements for multiple elements
 */

package Waits;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitWaitDemo {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		WebDriverWait myWait=new WebDriverWait(driver, Duration.ofSeconds(5));
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
	
		WebElement textUserName= myWait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Username']")));
		textUserName.sendKeys("Admin");
		
		WebElement textPassword= myWait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Password']")));
		textPassword.sendKeys("admin123");
		
		WebElement loginBtn= myWait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Login']")));
		loginBtn.click();
		//driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
		
		//driver.close();

	}

}
