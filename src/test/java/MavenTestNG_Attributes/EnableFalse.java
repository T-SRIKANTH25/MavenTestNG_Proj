package MavenTestNG_Attributes;

import org.testng.annotations.Test;

public class EnableFalse {
	@Test  //This is called testNG annotation and will declare without main method
	public void flipkart()  //Test1
	{
		System.out.println("This is flipkart");
	}
	
	@Test //This is called testNG annotation and will declare without main method
	public void amazon()  //Test2
	{
		System.out.println("This is amazon");
	}
	
	//(enabled=false) when it is mentioned it won't execute this method
	
	@Test(enabled=false)  //This is called testNG annotation and will declare without main method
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

This is amazon
This is flipkart
This is walmart

*/

