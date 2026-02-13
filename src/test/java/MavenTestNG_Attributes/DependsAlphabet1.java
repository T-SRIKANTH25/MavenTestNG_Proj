package MavenTestNG_Attributes;

import org.testng.annotations.Test;

public class DependsAlphabet1 {
	
	/*
	 
	 (dependsOnMethods= {"method name"}):
	 1. Using this, method name of inside statements execute first 
	 2. Next follow alphabetical order
	 3. Then inside method statements executes last
	 
	*/
	
	@Test(dependsOnMethods= {"macys","walmart"})  //This is called testNG annotation and will declare without main method
	public void flipkart()  //Test1
	{
		System.out.println("This is flipkart");
	}
	
	//(dependsOnMethods= {"method name"}) using this method execute first and next follow alphabetical order then amazon() is last due to that method
	//(dependsOnMethods= {"method name"}) wherever this method is mentioned executes last
	
	@Test //This is called testNG annotation and will declare without main method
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
This is amazon
This is flipkart

 */

