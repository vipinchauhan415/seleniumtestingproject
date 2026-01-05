package DataprovidersAndParallelTesting;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderDemo {

	WebDriver driver;
	
	@BeforeClass
	void setup()
	{
		driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	}
	
	@Test(dataProvider = "dp")
	void testlogin(String email, String pwd) throws InterruptedException
	{
		//driver.get("https://tutorialsninja.com/demo/index.php?route=account/login");
		driver.get("https://beta.lynkit.io/login");
		driver.findElement(By.xpath("//input[@placeholder='E-MAIL']")).sendKeys(email);
		driver.findElement(By.xpath("//input[@placeholder='PASSWORD']")).sendKeys(pwd);
		driver.findElement(By.xpath("//button[normalize-space()='LOGIN']")).click();
		
		Thread.sleep(2000);
		boolean status=driver.findElement(By.xpath("//p[normalize-space()='Bluedart testing account']")).isDisplayed();
		
		if(status==true)
		{
			driver.findElement(By.xpath("//div[@class='notch']")).click();
			driver.findElement(By.xpath("//a[normalize-space()='Sign out']")).click();
			Assert.assertTrue(true);
		}
		else
		{
			Assert.fail();
		}
		
	}
	
	@AfterClass
	void teardown()
	{
		driver.close();
	}
	
	@DataProvider(name="dp", indices = {0,2})
	Object[][] loginData()
	{
		Object data[][]= {
				{"xyz@gmail.com","test012"},
				{"john@gmail.com","test0123"},
				{"bd.lynkit@yopmail.com","Lynkit@123"},
				{"johncanedy@gmail.com","test"},
				
				};
		return data;
	}
	
	
	
}
