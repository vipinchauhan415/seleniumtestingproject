/* ChromeOptions is a class
 * EdgeOptions
 * FirefoxOptions
 * etc...
 * 
 * ----ChromeOptions----
 * 1) Headless Testing
 * ChromeOptions options=new ChromeOptions();
   options.addArguments("--headless=new");
   
   Adv
   1) We can do multiple tasks(since execution happend backend)
   2) faster execution
   
   dis-adv
   1) user cannot see the actions on the page. so he cannot understand flow/func. of the test.
   
   2) SSL handling
   ChromeOptions options=new ChromeOptions();
		options.setAcceptInsecureCerts(true); //accept SSL certificate
	---------------------------------------
	3) to remove the being controlled by automated test software
	ChromeOptions options=new ChromeOptions();
		options.setExperimentalOption("excludeSwitches",new String[] {"enable-automation"});
	4) --- To run the tests in Incognito mode
 * ChromeOptions options=new ChromeOptions();
		options.addArguments("--incognito");
 */

package Screenshot_Headless_SSL_AdBlock_Extensions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class HeadlessTesting {

	public static void main(String[] args) {
		
		ChromeOptions options=new ChromeOptions();
		options.addArguments("--headless=new");//setting for headless mode of execution
		
		WebDriver driver=new ChromeDriver(options);
				
				
		driver.get("https://demo.opencart.com/");	
	
				String act_title=driver.getTitle();
				if(act_title.equals("Your Store"))
				{
					System.out.println("Test passed");
				}else
				{
					System.out.println("Test Failed");
				}
				
				driver.quit();

	}

}
