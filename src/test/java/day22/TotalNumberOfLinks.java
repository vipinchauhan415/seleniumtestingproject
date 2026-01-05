package day22;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TotalNumberOfLinks {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		//driver.get("https://beta.lynkit.io/");
		driver.get("https://www.demoblaze.com/index.html");
		
		//tagname
//		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(15));
//		wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.tagName("a")));
		
		List<WebElement> links=driver.findElements(By.tagName("a"));
		System.out.println("Total number of links :"+links.size());
		
		// Print all link URLs
				for(WebElement link:links)
				{
					String url=link.getAttribute("href");
					if(url!=null&& !url.isEmpty())
					{
						System.out.println(url);
					}
				} 
		

	}

}
