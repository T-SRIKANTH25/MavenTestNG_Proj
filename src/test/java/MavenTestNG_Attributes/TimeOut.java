package MavenTestNG_Attributes;

import org.testng.annotations.Test;

public class TimeOut {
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
	
	//(timeOut=seconds) executes after given seconds and 5000 milli sec= 5 sec
	
	@Test(timeOut=5000)  //This is called testNG annotation and will declare without main method
	public void macys() throws InterruptedException  //Test3
	{
		System.out.println("This is macys");
		Thread.sleep(6000);  //here sleep(6000)>(timeOut=5000) so it will throw exception but it executed correct only
	}
	
	@Test(timeOut=5000)  //This is called testNG annotation and will declare without main method
	public void walmart() throws InterruptedException  //Test4
	{
		System.out.println("This is walmart");
		Thread.sleep(4000);  //here sleep(4000)<(timeOut=5000) so it won't throw exception but it executed correct only
	}
}

/*
Output:

This is amazon
This is flipkart
This is macys
This is walmart

*/

