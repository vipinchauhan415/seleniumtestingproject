/* XPATH - xpath is an address of the element
 * DOM= Document object model
 * 
 * 2 types of path
 * 
 * 1) Absolute xpath(full xpath) - it starts from node or navigate to root html, 
 * and it will capture every node or every tag between the html element, 
 * it contains only tag name,not used any attributes
 * Example : /html/body/header/div/div/div[2]/div/input
 * 2) relative xpath(partial xpath)- 
 * Example : //*[@id="search"]/input
 * 
 * Which xpath is prefered ? - relative xpath
 * Difference between absolute and relative xpaths?
 * 1) Absoulute xpaths starts with /  --->represents root node
 * 	  relative xpaths starts with //
 * 2) Absolute xpaths do not use attributes
 *    relative xpaths works with attribute
 * 3) Absolute xpaths traverse through each node till it finds elements
 *    relative xpath directly jump and find the elements by using attribute.
 * 
 * relative xpath
 * ------------------
 * 1) automatically - devtools. selectorhub
 * 2) manually(own xpath)
 * 
 *  --------Syntax-----
 *  //tagname[@attribute='value']
 *  //*[[@attribute='value']
 *  
 */

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XPathExample {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://demo.nopcommerce.com/");
		driver.manage().window().maximize();
		
		//xpath with single attribute
		//driver.findElement(By.xpath("//input[@placeholder='Search store']")).sendKeys("T-shirts");
		
		//xpath with multiple attribute
		//driver.findElement(By.xpath("//input[@name='q'][@placeholder='Search store']")).sendKeys("T-shirts");
		
		//xpath with 'and' 'or' operators
		//driver.findElement(By.xpath("//input[@name='q' and @placeholder='Search store']")).sendKeys("T-shirts");
		//driver.findElement(By.xpath("//input[@name='q' or @placeholder='Search store']")).sendKeys("T-shirts");
		
		//xpath withtext() - inner text
		// //a[text()='Desktops' - text is method, if text value of a is equl to desktop then find element
		//driver.findElement(By.xpath("//*[text()='Computers']")).click();
		
		boolean displayStatus=driver.findElement(By.xpath("//h3[text()='featured']")).isDisplayed();
		System.out.println(displayStatus);
		
		String value=driver.findElement(By.xpath("//h3[text()='featured']")).getText();
		System.out.println(value);
		
		//xpath with contains() - partial value provided
		//driver.findElement(By.xpath("//input(@placeholder='Sea')")).sendKeys("T-shirts");
		
		//xpath with start-with()
		//driver.findElement(By.xpath("//input[start-with(@placeholder='Sea')")).sendKeys("T-shirts");

	}

}
