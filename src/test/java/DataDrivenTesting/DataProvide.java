package DataDrivenTesting;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProvide {
	@Test(dataProvider = "UserData") // This is called testNG annotation and will declare without main method
	public void Website(String username, String password) // Test1
	{
		System.out.println("user logged in succesfully with username: " + username + " and password: " + password);
	}

	@DataProvider
	public Object[][] UserData() {
		// here Object[row][coloum], row=no of users and coloum =no of values is passed
		// in website method
		Object[][] data = new Object[3][2];

		data[0][0] = "Srikanth";
		data[0][1] = "12345";

		data[1][0] = "Srivani";
		data[1][1] = "1234567";

		data[2][0] = "Sravani";
		data[2][1] = "1234598000";

		return data;
	}
}
