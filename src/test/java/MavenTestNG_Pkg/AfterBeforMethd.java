package MavenTestNG_Pkg;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AfterBeforMethd 
{
	//After method is executed after every test methods and this is not test case just it is normal method 
		@AfterMethod
		public void Close()  
		{
			System.out.println("Browser is closed");
		}
		
	   //Before method is executed before every test methods and this is not test case just it is normal method 
	   @BeforeMethod
	   public void Browser()  
	   {
		System.out.println("Launching browser");
	   }

	  //Here all Tests are not executed in Alphabetical order of constructor method when multiple tests are available i.e: Home(),Login(),Register()
	  //Now it will execute based on priority attribute 
		
			@Test(priority=1)  //This is called testNG annotation and will declare without main method with priority attribute
			public void Register()  //Test1 
			{
				System.out.println("Registration");
			}
			@Test(priority=2)
			public void Login() //Test2
			{
				System.out.println("Login in");
				
			}
			@Test(priority=3)
			public void Home()  //Test3
			{
				System.out.println("Home page");
			}
	}

	/* output:

	Launching browser
	Registration
	Browser is closed
	Launching browser
	Login in
	Browser is closed
	Launching browser
	Home page
	Browser is closed

	*/
	
	

