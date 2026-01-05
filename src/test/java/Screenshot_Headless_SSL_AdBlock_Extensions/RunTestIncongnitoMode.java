/* --- To run the tests in Incognito mode
 * Open link in incognito mode
 * ChromeOptions options=new ChromeOptions();
		options.addArguments("--incognito");
 */

package Screenshot_Headless_SSL_AdBlock_Extensions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class RunTestIncongnitoMode {

	public static void main(String[] args) {
		ChromeOptions options=new ChromeOptions();
		options.addArguments("--incognito");
		
		WebDriver driver=new ChromeDriver(options);	
		driver.get("https://demo.nopcommerce.com/");
		System.out.println("Title of the page : "+driver.getTitle());

	}

}
