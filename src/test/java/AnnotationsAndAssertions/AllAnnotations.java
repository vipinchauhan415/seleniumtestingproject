package AnnotationsAndAssertions;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AllAnnotations {
	
	@BeforeSuite
	void bs()
	{
		System.out.println("this is before suite method");
	}
	
	@AfterSuite
	void as()
	{
		System.out.println("this is After suite method");
	}
	
	@BeforeTest
	void bt()
	{
		System.out.println("this is before test method");
	}
	
	@AfterTest
	void at()
	{
		System.out.println("this is After Ttest method");
	}
	
	@BeforeClass
	void bc()
	{
		System.out.println("this is before class method");
	}
	
	@AfterClass
	void ac()
	{
		System.out.println("this is After class method");
	}
	
	@BeforeMethod
	void bm()
	{
		System.out.println("this is before method ");
	}
	
	@AfterMethod
	void am()
	{
		System.out.println("this is After method");
	}
	
	@Test(priority = 1)
	void tm1()
	{
		System.out.println("this is text method1");
	}
	
	@Test(priority = 2)
	void tm2()
	{
		System.out.println("this is text method2");
	}
	

}
