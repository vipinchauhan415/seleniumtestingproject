/*
 * How to capture screenshot?
 * 1) full page
 * 2) specific area of the page
 * 3) Web element
 */

package Screenshot_Headless_SSL_AdBlock_Extensions;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CaptureScreenShot {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();	
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://demo.nopcommerce.com/");
		driver.manage().window().maximize();
		
		// 1)Full page Screenshot
		
		/*TakesScreenshot ts=(TakesScreenshot)driver;
		
		File sourcefile= ts.getScreenshotAs(OutputType.FILE);
		File targetfile=new File(System.getProperty("user.dir")+"\\screenshots\\fullpage.png");
		sourcefile.renameTo(targetfile); //copy sourcefile to target file
		*/
		
		// 2)Capture the ss of specific section
		/*
		WebElement featuredProducts=driver.findElement(By.xpath("//section[@class='product-grid home-page-product-grid']"));
		
		File sourcefile=featuredProducts.getScreenshotAs(OutputType.FILE);
		File targetFile=new File(System.getProperty("user.dir")+"\\screenshots\\fullpage2.png");
		sourcefile.renameTo(targetFile);
		*/
		
		// 3)Capture the ss of WebElement
		
		WebElement logo=driver.findElement(By.xpath("(//img[@alt='nopCommerce demo store'])[1]"));
		File sourcefile=logo.getScreenshotAs(OutputType.FILE);
		File targetFile=new File(System.getProperty("user.dir")+"\\screenshots\\fullpage3.png");
		sourcefile.renameTo(targetFile);
		
		driver.quit();
		
		
		
		
		

	}

}
