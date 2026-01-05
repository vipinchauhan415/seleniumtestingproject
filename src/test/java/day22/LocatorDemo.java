package day22;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class LocatorDemo {

	public static void main(String[] args) {
		//ChromeOptions options=new ChromeOptions();
		
		// Force Chrome to use English language
		//options.addArguments("--lang=en-US");
		
		//Optional: disable automation flags for less detection (optional)
		//options.setExperimentalOption("useAutomationExtension", false);
		
		
		WebDriver driver= new ChromeDriver();
		//driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		//driver.get("https://beta.lynkit.io/");
		driver.get("https://www.demoblaze.com/index.html");
		driver.manage().window().maximize();
		
//		List<WebElement> PageLinks =driver.findElements(By.className("oxd-input-group__label-wrapper"));
//		System.out.println("Total href tag count :" +PageLinks.size());
		
		//tagname
		List<WebElement> links=driver.findElements(By.tagName("a"));
		System.out.println("Total No. of links :"+links.size());
		
		//total no. of images
		List<WebElement> images=driver.findElements(By.tagName("img"));
		System.out.println("Total No. of images :"+links.size());
		
		
//		driver.findElement(By.name("username")).sendKeys("Admin");
//		driver.findElement(By.name("password")).sendKeys("admin123");
//		driver.findElement(By.className("oxd-button oxd-button--medium oxd-button--main orangehrm-login-button")).click();
		
		
	}

}
