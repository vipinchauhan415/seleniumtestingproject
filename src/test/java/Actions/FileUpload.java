package Actions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUpload {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();		
		driver.get("https://davidwalsh.name/demo/multiple-file-upload.php/");
		driver.manage().window().maximize();
		
		//single file upload
		driver.findElement(By.xpath("//input[@id='filesToUpload']")).sendKeys("C:\\Users\\vipin\\Pictures\\Screenshots.text.txt");
		
		if(driver.findElement(By.xpath("//ul[@id='fileList']//li")).getText().equals("test.txt"))
		{
			System.out.println("File is successfully uploaded");
		}else {
			System.out.println("Upload Failed");
		}
		

	}

}
