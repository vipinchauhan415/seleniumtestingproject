/* Dropdown box
 * Types 1.Select 2. Bootstrap 3. Hiddem dropdown
 * 
 * 1)Select
 * SelectByVisibleText()
 * SelectByValue()
 * SelectByIndex()
 * 
 * getOptions()-- return all the options from the dropdown as a Webelement.
 */

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectDropDown {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com");
		driver.manage().window().maximize();
		
		WebElement drpCountryEle=driver.findElement(By.xpath("//select[@id='country']"));
		 Select drpCountry=new Select(drpCountryEle);

//		 drpCountry.selectByVisibleText("France");
//		 drpCountry.selectByValue("japan");
//		 drpCountry.selectByIndex(2);
		 
		 //capture the options from the dropdown
		 List<WebElement> options=drpCountry.getOptions();
		 System.out.println("Number of options in a dropdown :"+options.size());
		 
		 //printing the options
		 for(int i=0;i<options.size();i++)
		 {
			System.out.println(options.get(i).getText());
		 }
	}

}
