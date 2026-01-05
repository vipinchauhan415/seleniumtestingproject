/*
 * 2) SSL handling
   ChromeOptions options=new ChromeOptions();
		options.setAcceptInsecureCerts(true); //accept SSL certificate
 */

package Screenshot_Headless_SSL_AdBlock_Extensions;

import java.awt.Dialog;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class HandleSSL {

	public static void main(String[] args) {
		ChromeOptions options=new ChromeOptions();
		options.setAcceptInsecureCerts(true); //accept SSL certificate
		
		WebDriver driver=new ChromeDriver(options);	
		driver.get("https://expired.badssl.com/");
		System.out.println("Title of the page : "+driver.getTitle());
		

	}

}
