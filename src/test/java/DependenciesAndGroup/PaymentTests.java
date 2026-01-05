package DependenciesAndGroup;
/*---------GROUPING------------
 * paymentinRupees - sanity,regression (functional)
 * paymentinDollars- sanity,regression (functional)
 * 
 */


import org.testng.annotations.Test;

public class PaymentTests {

	
	@Test(priority = 1,groups = {"sanity","regression","functional"})
	
	void paymentinRupees()
	{
		System.out.println("Payment in rupees..");
	}
	
@Test(priority = 2, groups = {"sanity","regression","functional"})
	
	void paymentinDollars()
	{
		System.out.println("Payment in Dollars..");
	}
}
