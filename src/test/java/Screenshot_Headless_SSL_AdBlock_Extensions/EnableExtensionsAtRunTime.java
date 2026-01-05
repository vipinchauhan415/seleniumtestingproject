//Enable browser extension in run time
/*
 * ChromeOptions options=new ChromeOptions();
		File file=new File("C\\AutomationFiles\\crx files\\Selectorhub.crx");
		options.addExtensions(file);
 */

package Screenshot_Headless_SSL_AdBlock_Extensions;

import java.io.File;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class EnableExtensionsAtRunTime {

	public static void main(String[] args) {
		ChromeOptions options=new ChromeOptions();
		File file=new File("C\\AutomationFiles\\crx files\\Selectorhub.crx");
		options.addExtensions(file);
		
		WebDriver driver=new ChromeDriver(options);	
		driver.get("https:text-compare.com");

	}

}
