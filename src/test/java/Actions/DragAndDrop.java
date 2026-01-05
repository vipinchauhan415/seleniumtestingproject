package Actions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDrop {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		//driver.get("https://www.globalsqa.com/demo-site/draganddrop/");
		driver.get("https://vinothqaacademy.com/mouse-event/");
		driver.manage().window().maximize();		
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		Actions act=new Actions(driver);
		
		WebElement DragAndDrop= driver.findElement(By.xpath("(//div[@id='draggableElement'])[1]"));
		WebElement DragandDropHere= driver.findElement(By.xpath("(//div[@id='droppableElement'])[1]"));
		act.dragAndDrop(DragAndDrop, DragandDropHere).perform();

	}

}
