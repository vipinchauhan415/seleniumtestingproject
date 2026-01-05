/*
 * -----JavaScriptExecutor------
 * it is a interface
 * 
 * executeScript() - We can execute javascript statements
 * 
 * -----Scroll Bar-----
 * 
 * ----Upload files------
 * 
 */

package Actions;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollingPage {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();		
		//driver.get("https://www.countries-ofthe-world.com/flags-of-the-world.html");
		driver.get("https://demo.nopcommerce.com/");
		driver.manage().window().maximize();
		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		
		// 1) scroll down page by pixel number
//		js.executeScript("window.scrollBy(1500)", "");
//		System.out.println(js.executeScript("return window.pageYOffset;"));
		
		// 2) scroll the page till element is visible
		/*
		WebElement ele=driver.findElement(By.xpath("//h2[normalize-space()='Community poll']"));
		
		js.executeScript("arguments[0].scrollIntoView();",ele);
		System.out.println(js.executeScript("return window.pageYOffset;"));
		*/
		
		// 3) scroll the page till bottom of the page
		js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
		System.out.println(js.executeScript("return window.pageYOffset;"));
		
		Thread.sleep(3000);
		
		// 4) scroll up to initial position
		js.executeScript("window.scrollBy(0,-document.body.scrollHeight)");

	}

}
