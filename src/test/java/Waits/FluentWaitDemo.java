package Waits;

import java.time.Duration;
import java.util.NoSuchElementException;
import java.util.function.Function;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FluentWaitDemo {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		
		//Fluent wait declaration
		Wait<WebDriver> myWait=new FluentWait<WebDriver>(driver)
				.withTimeout(Duration.ofSeconds(30))
				.pollingEvery(Duration.ofSeconds(5))
				.ignoring(NoSuchElementException.class);
		
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		
		WebElement textUserName= myWait.until(new Function<WebDrive, WebElement>() 
		{
			public WebElement apply=apply(WebDriver driver);
					{
				return driver.findElement(By.xpath("//input[@placeholder='Username']"));
					}
	});
		textUserName.sendKeys("Admin");
	
//		WebElement textUserName= myWait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Username']")));
//		textUserName.sendKeys("Admin");
		
		WebElement textPassword= myWait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Password']")));
		textPassword.sendKeys("admin123");
		
		WebElement loginBtn= myWait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Login']")));
		loginBtn.click();
		//driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
		
		//driver.close();

	}

}
