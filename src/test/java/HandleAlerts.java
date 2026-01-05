import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleAlerts {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		driver.manage().window().maximize();
		
		// 1) Normal alert with Ok button
//		driver.findElement(By.xpath("//button[normalize-space()='Click for JS Alert']")).click();
//		Thread.sleep(3000);
//		Alert myAlert= driver.switchTo().alert();
//		System.out.println(myAlert.getText());
//		myAlert.accept();
		
		// 2) Confirmation alert - ok & cancel
		/*driver.findElement(By.xpath("//button[normalize-space()='Click for JS Confirm']")).click();
		Thread.sleep(3000);
		//driver.switchTo().alert().accept();//close alert using ok button
		driver.switchTo().alert().dismiss();//close alert using cancel button */
		
		// 3) Prompt alert - ok & cancel
		driver.findElement(By.xpath("//button[normalize-space()='Click for JS Prompt']")).click();
		Thread.sleep(3000);
		Alert myAlert=driver.switchTo().alert();
		myAlert.sendKeys("Welcome");
		myAlert.accept();
		
		

	}

}
