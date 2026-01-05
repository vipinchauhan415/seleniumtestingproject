/* 1) get methods
 * 2) conditinal method
 * 3) browser method
 * 4) navigational method
 * 5) wait methods
 * 
 * 1) get methods - we can access these methods through webdriver instance
 * get(url)-opens url on the browser
 * getTitle()- return title of title of theb page
 * getCurrentUrl()- return url
 * getPageSource()- return souce code
 * getWindowHanlde()- return ID's of the single browser window
 * getWindowHandles()- return ID's of the multiple browser window
 * 
 * 2) conditinal method- access these commands through WebElement
 * returns boolean value(t/f)
 * isDisplayed() - we can check display status of the elements
 * isEnabled() - we can check enable/disable status of the element/operational element
 * isSelected() - we can use to check the element is selectected or not
 * 
 * 3) browser method -
 * close()- close single browser window whenever driver is focused
 * quit()- close all the browser
 * 
 * 4) navigational method
 * Diff b/w driver.get() and driver.navigate.to()
    driver.get() - accepts url in string format only
    driver.navigate.to() - accept url in the string and objects format.
 * navigate().to(url)
 * navigate().back()
 * navigate().forward()
 * navigate().refresh()
 * 
 * 5) wait methods
 * Wait commands
 * Synchronization
 * Thread.sleep()
 * Types of wait
 * -implicit wait
 * -explicit wait/fluent wait
 * 
 * NoSuchElementException - Element is not present on the page.when you have synchronization exception
 * ElementNotFoundException- locator is in-correct
 * 
 * Sleep();
 * adv:
 * ------
 * 1) easy to use
 * 
 * DisAdv
 * -------
 * 1) if the time is not sufficient then you will get execution
 * 2) it will wait for maximum time out. this will reduce the performance script.
 * 3) Multiple times
 * 
 *  * Implicit wait
 * driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
 * Adv:
 * 1. single time/one statement
 * 2. it will not wait till maximum time if the element is available
 * 3. Applicable for all the elements
 * 4. Easy to use
 * 
 * Disadvantage
 * 1. if the time is not sufficient then you will get exception
 * 
 * * Explicit wait (declaration then use)
 * ------------
 * 1. conditional based, it will work more effectively.
 * 2. finding elements is inclusive(for some effectively)
 * 3. it will wait for condition to be true, then consider the time
 * 4. We need to write multiple statements for multiple elements
 * 
 */

package seleniummethod;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumMethod {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		
		Thread.sleep(3000); //pause the execution
		
		driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");

	}

}
