/*
 * 1) Functionality(test case)
 * 2) prepare test data in excel
 * 3) develop automation script
 * 
 * Reading properties file
 * ------------
 * 
 */

package DataDrivenTestingwithExcel;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FDCalculator {

	public static void main(String[] args) throws IOException, InterruptedException {
		WebDriver driver=new ChromeDriver();
		WebDriverWait myWait=new WebDriverWait(driver, Duration.ofSeconds(5));
		
		driver.get("https://www.moneycontrol.com/fixed-income/calculator/state-bank-of-india-sbi/fixed-deposit-calculator-SBI-BSB001.html");
		driver.manage().window().maximize();

		String filPath=System.getProperty("user.dir")+"\\testdata\\caldata.xlsx";
		int rows=ExcelUtils.getRowCount(filPath, "Sheet1");
		
		for(int i=1;i<=rows;i++)
		{
			//1) read data from excel
			String principle=ExcelUtils.getCellData(filPath, "Sheet1", i, 0);
			String rateOfInterest=ExcelUtils.getCellData(filPath, "Sheet1", i, 1);
			String period1=ExcelUtils.getCellData(filPath, "Sheet1", i, 2);
			String period2=ExcelUtils.getCellData(filPath, "Sheet1", i, 3);
			String frequency=ExcelUtils.getCellData(filPath, "Sheet1", i, 4);			
			String exp_value=ExcelUtils.getCellData(filPath, "Sheet1", i, 5);
			
			
			//2) pass above data into application
			driver.findElement(By.xpath("//input[@id='principal']")).sendKeys(principle);
			driver.findElement(By.xpath("//input[@id='interest']")).sendKeys(rateOfInterest);
			driver.findElement(By.xpath("//input[@id='tenure']")).sendKeys(period1);
			
			Select perDrp=new Select(driver.findElement(By.xpath("//select[@id='tenurePeriod']")));
			perDrp.selectByVisibleText(period2);
			
			Select fredrp=new Select(driver.findElement(By.xpath("//select[@id='frequency']")));
			fredrp.selectByVisibleText(frequency);	
			
			driver.findElement(By.xpath("//img[@src='https://images.moneycontrol.com/images/mf_revamp/btn_calcutate.gif']")).click(); //clicked on calculate
			
			//3) validation
			 String act_value=driver.findElement(By.xpath("//span[@id='resp_matval']//strong")).getText();
			 
			 if(Double.parseDouble(exp_value)==Double.parseDouble(act_value))
			 {
				 System.out.println("Test passed");
				 ExcelUtils.SetCellData(filPath, "Sheet1", 1, 7, "Passed");
				 ExcelUtils.fillGreenColor(filPath, "Sheet1", 1, 7);
			 }
			 else
			 {
				 System.out.println("Test failed");
				 ExcelUtils.SetCellData(filPath, "Sheet1", 1, 7, "Failed");
				 ExcelUtils.fillRedColor(filPath, "Sheet1", 1, 7);
			 }
			 
			 Thread.sleep(3000);
			 driver.findElement(By.xpath("//img[@class='PL5']")).click();//click on clear button
			
		} //ending of for loop
		
		driver.quit();
	}

}
