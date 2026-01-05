/* 1) Login @BeforeMethod// it will execute multiple times before executing every test method in the class.
 * 2) Search --@Test
 * 3) Logout -- @AfterMethod // it will execute multiple times after completion every test method in the class.
 * 
 * When having @BeforeMethod and @AfterMethod-- execute no. of @test test case passed and only on console windom only 2 or given annotations method is passed
 * because validation provided in the only test method.
 * Example--- PASSED: Annotations.AnnotationsDemo1.adbSearch
			  PASSED: Annotations.AnnotationsDemo1.search
 * 
 */
package AnnotationsAndAssertions;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AnnotationsDemo1 {

	
	@BeforeMethod  //login executed 2 times because 2 test cases
	void login()
	{
		System.out.println("This is login..");
	}
	
	@Test(priority = 1)
	void search()
	{
		System.out.println("This is search..");
	}
	
	@Test(priority = 2)
	
	void adbSearch()
	{
		System.out.println("This is Advance search..");
	}
	
	@AfterMethod //logout executed 2 times because 2 test cases
	void logout()
	{
		System.out.println("This is logout..");
	}
}

