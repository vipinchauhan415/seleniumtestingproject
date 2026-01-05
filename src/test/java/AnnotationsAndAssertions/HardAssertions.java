package AnnotationsAndAssertions;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssertions {

	@Test
	void test()
	{
		//Assert.assertEquals("xyz", "xyz1");//failed
		//Assert.assertEquals(123, 123);//passed
		
//		Assert.assertEquals("xyz", 123);//failed
//		Assert.assertEquals("123", 123);//failed
		
		//Assert.assertNotEquals(123, 123); //failed
		Assert.assertNotEquals(123,456); //passed
		
//		Assert.assertTrue(true);//pass
//		Assert.assertTrue(false); //fail
		
		//Assert.assertTrue(1==2);//failed
		Assert.assertTrue(1==1);//pass
		Assert.assertFalse(1==1);//failed
	}
}
