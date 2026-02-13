package MavenTestNG_Pkg;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class AfterBeforeClas 
{
	      //After class is executed after class execution and this is not test case just it is normal class 
			@AfterClass
			public void Close()  
			{
				System.out.println("Browser is closed");
			}
			
			//Before class is executed before class execution and this is not test case just it is normal class 
			@BeforeClass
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
		Login in
		Home page
		Browser is closed

		*/