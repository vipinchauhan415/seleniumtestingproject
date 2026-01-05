/* CSS- Cascading style sheet
 Tag id           - tag#id (input#small-searchterms) 
 tag class		  - tag.classname
 tag attribute    - tag[attribute="value"]
 tag class attribute - tag.classname[attribute="value"]
 
 TagName is optional but value of id
 * 
 */

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CSSLocators {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://demo.nopcommerce.com/");
		driver.manage().window().maximize();
		
		//Tag id tag#id
		//driver.findElement(By.cssSelector("input#small-searchterms")).sendKeys("T-shirts");
		//driver.findElement(By.cssSelector("#small-searchterms")).sendKeys("T-shirts");
		
		//Tag class -  tag.classname
		//driver.findElement(By.cssSelector("input.search-box-text")).sendKeys("T-shirts");
		//driver.findElement(By.cssSelector(".search-box-text")).sendKeys("T-shirts");
		
		//Tag attribute -  tag[attribute="value"]
		//driver.findElement(By.cssSelector("input[placeholder='Search store']")).sendKeys("T-shirts");
		
		//Tag class attribute -  tag.classname[attribute="value"]
		driver.findElement(By.cssSelector(".search-box-text[name='q']")).sendKeys("T-shirts");
		
		

	}

}
