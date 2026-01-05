package Actions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class TabAndWindows {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://demo.nopcommerce.com");
		
		//this command introduce in :selenium4.x version
		//driver.switchTo().newWindow(WindowType.TAB);//open new tab in same browser
		driver.switchTo().newWindow(WindowType.WINDOW);//open new url in another browser
		driver.get("http://swisnl.github.io/jQuery-contextMenu/demo.html");
		

	}

}
