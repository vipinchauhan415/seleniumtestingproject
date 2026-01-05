package Actions;

import java.awt.Button;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class RightClickAction {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();

		driver.get("https://swisnl.github.io/jQuery-contextMenu/demo.html");
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		WebElement rightClickButton= driver.findElement(By.xpath("(//span[@class='context-menu-one btn btn-neutral'])[1]"));
		
		Actions act=new Actions(driver);
		
		//right click actions
		act.contextClick(rightClickButton).perform();
		
		//click to copy
		driver.findElement(By.xpath("//span[normalize-space()='Copy']")).click();
		
		Thread.sleep(3000);
		//close alert box
		driver.switchTo().alert().accept();

	}

}
