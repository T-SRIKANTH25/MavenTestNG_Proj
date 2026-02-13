package MavenTestNG_Attributes;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Depends {
		@Test  //This is called testNG annotation and will declare without main method
		public void flipkart()  //Test1
		{
			Assert.assertTrue(false);  //here it is false
		}
		
	/* Note1
	 
	 (dependsOnMethods= {"method name"}):
	 1. Using this, method name of inside statements execute first 
	 2. Next follow alphabetical order
	 3. Then inside method statements executes last
	 
	*/
		
	/* Note2
		 
	(dependsOnMethods= {"method name"}):
	Here, amazon() will only run if flipkart() passes. If flipkart() fails, then amazon() will be skipped.
		 
	*/

		@Test(dependsOnMethods= {"flipkart"}) //This is called testNG annotation and will declare without main method
		public void amazon()  //Test2
		{
			System.out.println("This is amazon");
		}
		
		@Test  //This is called testNG annotation and will declare without main method
		public void macys()  //Test3
		{
			System.out.println("This is macys");
		}
		
		@Test  //This is called testNG annotation and will declare without main method
		public void walmart()  //Test4
		{
			System.out.println("This is walmart");
		}
	}

	/*
	 Output:
	 
	This is macys
    This is walmart

	 */



