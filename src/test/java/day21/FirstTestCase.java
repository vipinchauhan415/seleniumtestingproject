/* ----Test Case-----
  1) Launch browser(chrome)
  2) Open url https://demo.opencart.com/
  3) Validate title should be  "Your store"
  4) Close browser

 */

package day21;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FirstTestCase {

	public static void main(String[] args) {
		// 1) Launch browser(chrome)
		//ChromeDriver driver=new ChromeDriver();
		WebDriver driver=new ChromeDriver();//WebDriver is parent, chromedriver is child of webdriver
		
		
		//2) Open url https://demo.opencart.com/
		//driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.get("https://demo.opencart.com/");	
		
		//3) Validate title should be  "Your store"
		String act_title=driver.getTitle();
		if(act_title.equals("Your Store"))
		{
			System.out.println("Test passed");
		}else
		{
			System.out.println("Test Failed");
		}
		
		//4) Close browser
		//driver.close();
		//driver.quit();

	}

}
