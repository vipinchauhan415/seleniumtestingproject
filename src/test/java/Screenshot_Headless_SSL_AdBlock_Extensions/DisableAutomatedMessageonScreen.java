/*
 * 3) to remove the being controlled by automated test software
	ChromeOptions options=new ChromeOptions();
		options.setExperimentalOption("excludeSwitches",new String[] {"enable-automation"});
 */
package Screenshot_Headless_SSL_AdBlock_Extensions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DisableAutomatedMessageonScreen {

	public static void main(String[] args) {
		ChromeOptions options=new ChromeOptions();
		options.setExperimentalOption("excludeSwitches",new String[] {"enable-automation"});
		
		WebDriver driver=new ChromeDriver(options);	
		driver.get("https://demo.nopcommerce.com/");
		System.out.println("Title of the page : "+driver.getTitle());

	}

}
