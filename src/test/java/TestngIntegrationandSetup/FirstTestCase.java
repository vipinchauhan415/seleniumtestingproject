/*
 * 1) open app
 * 2) login
 * 3) logout
 */

package TestngIntegrationandSetup;

import org.testng.annotations.Test;

public class FirstTestCase {
	
	@Test(priority = 1)
	void openapp()
	{
		System.out.println("opening app");
	}
	
	@Test(priority = -2)
	void login()
	{
		System.out.println("login in app");
	}
	
	@Test(priority = 3)
	void logout()
	{
		System.out.println("logout from app");
	}
}
