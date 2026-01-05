/*
 * Assertion
    types 2
    1) Hard assertions -
    it is direct access of the class and Hard assertions-if assertion is passed then rest of executed if failed no code executed after failed
    2) soft assertions
    access from the object of the softassert class
    
 */

package AnnotationsAndAssertions;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;


public class HardVsSoftAssertions {

	/*
	@Test
	void hardAssertions()
	{
		System.out.println("testing....");
		System.out.println("testing....");
		
		Assert.assertEquals(1, 2);//Direct access from assert class and if assertion is passed then rest of executed if failed no code executed after failed
		System.out.println("testing....");
		System.out.println("testing....");
	}
	*/
	
	@Test
	void SoftAssertions()
	{
		System.out.println("testing....");
		System.out.println("testing....");
		
		SoftAssert sa=new SoftAssert();	
		
		sa.assertEquals(1, 2);//access from the object of the softassert class
		
		System.out.println("soft assert testing....");
		System.out.println("soft assert testing....");
		
		sa.assertAll();//mandatory
	}
}
