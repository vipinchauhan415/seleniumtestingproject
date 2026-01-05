/* TC2-
1) Login -- @BeforeClass //login executed at once before class starting the @test, no repetation
2) Search --@Test
3) Adv search -- @Test
4) Logout  @AfterClass // execute after completion the class(means after excuting all the test method)
 * 
 */
package AnnotationsAndAssertions;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AnnotationsDemo2 {

	
	@BeforeClass  //login executed 1 time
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
	
	@AfterClass //logout executed 1 time
	void logout()
	{
		System.out.println("This is logout..");
	}
}

