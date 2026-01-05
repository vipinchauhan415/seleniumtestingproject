/*
 * Actions vs Action
 	-------------
 	Actions- it is a class, will be used to perfrom mouse actions
 	Action- interface will be used to store created actions.
 */

package Actions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

public class ActionsVsAction {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("http://swisnl.github.io/jQuery-contextMenu/demo.html");
		driver.manage().window().maximize();
		
		WebElement button=driver.findElement(By.xpath(""));
		
		Actions act=new Actions(driver);
		Action myAction= act.contextClick(button).build(); // building/creating an action and storing into a variable
		myAction.perform(); //we are performing/completing action

	}

}
