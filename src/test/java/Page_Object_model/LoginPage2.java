//2) Using PageFactory
/*
 * first need to create the cons as class name but additionally we will add the one statement is PageFactory.initElements(driver,this);
 * 
 */

package Page_Object_model;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage2 {
	WebDriver driver;
	
	//Constructor
	LoginPage2(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);//Mandatory 
	}
	
	//Locators	
	//1) without using PageFactory
	
//	By txt_username_loc=By.xpath("//input[@placeholder='Username']");
//	By txt_password_loc=By.xpath("//input[@placeholder='Password']");
//	By btn_login_loc=By.xpath("//button[normalize-space()='Login']");
	
	//2) Using PageFactory
	@FindBy(xpath =" //input[@placeholder='Username']") 
	WebElement txt_username;
	
	@FindBy(xpath =" //input[@placeholder='Password']") 
	WebElement txt_password;
	
	@FindBy(xpath =" //button[normalize-space()='Login']") 
	WebElement btn_login;
	

	
	//Action method

	public void setUserName(String user)
	{
		txt_username.sendKeys(user);
	}
	
	public void setPassword(String pwd)
	{
		txt_password.sendKeys(pwd);
	}
	
	public void clickLogin()
	{
		btn_login.click();
	}
}
