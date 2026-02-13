package MavenTestNG_Pkg;

import org.testng.Assert;
import org.testng.annotations.Test;

public class AssertType1 {
@Test  //This is called testNG annotation and will declare without main method
public void AssetionsTypes1() 
{
	Assert.assertEquals(9,5); //fail
	Assert.assertEquals(9,9); //pass
	Assert.assertEquals("Hi","Bye"); //fail
	Assert.assertEquals("Hi","Hi"); //pass
	
	Assert.assertNotEquals("Hi","Bye"); //pass
	Assert.assertNotEquals("Hi","Hi"); //fail
	
	int a=5,b=7;
	Assert.assertTrue(a>b); //fail
	Assert.assertTrue(a<b); //pass
	
	Assert.assertFalse(a>b); //pass
	Assert.assertFalse(a<b); //fail
	
	int age=5;
	if(age<18) //condition is pass
	{
		Assert.fail("Age can't be less than 18");  //fail
	}
	
	int num=19;
	if(num<18) //condition is fail
	{
		Assert.fail("Age can't be less than 18");  //pass
	}

  }
}
