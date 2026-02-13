package MavenTestNG_Pkg;

import org.testng.annotations.Test;

public class MultipleTests 
{
	@Test  //This is called testNG annotation and will declare without main method
	
	//Here all Tests are executed in Alphabetical order of constructor method when multiple tests are available i.e: Home(),Login(),Register()
	
	public void Register()  //Test1 
	{
		System.out.println("Registration");
	}
	@Test
	public void Login() //Test2
	{
		System.out.println("Login in");
		
	}
	@Test
	public void Home()  //Test3
	{
		System.out.println("Homepage");
	}
	
	//But in real time it is not correct way to execute because first register, login and Home 
	//so to avoid this we have to attribute called as priority
}
