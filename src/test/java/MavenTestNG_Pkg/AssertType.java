package MavenTestNG_Pkg;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class AssertType {

		@Test  //This is called testNG annotation and will declare without main method
		public void AssetionsTypes() throws InterruptedException {
			
	/*      //In WebDriverManager, we have all drivers and path to drivers and no need System.setProperty(driver,path) method
			WebDriverManager.chromedriver().setup(); 
			WebDriver driver=new ChromeDriver();  //here blank chrome browser is launched  
	*/
			//In WebDriverManager, we have all drivers and path to drivers and no need System.setProperty(driver,path) method
			WebDriverManager.firefoxdriver().setup();
			WebDriver driver=new FirefoxDriver(); //here blank Firefox browser is launched  
			
		     driver.get("https://tutorialsninja.com/demo/"); //here web page is launched and main window
		     
		     driver.manage().window().maximize(); //maximize window
		     
		     //Selenium implicit wait and also Global wait
		     //global wait can be waits for all elements
		     //Global wait means it will wait for maximum of given seconds to every element/all elements.
		     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15)); //Waits 15 seconds by implicitly
		     
		   //click on My account and opening dropdowns:
		     
		   driver.findElement(By.xpath("//a[@title='My Account']")).click();
		     
		   Thread.sleep(1000); //wait as per given seconds 
		     
		   //Click on Login page and opening
		     
		   driver.findElement(By.linkText("Login")).click(); 
		     
		   Thread.sleep(1000); //wait as per given seconds 
		     
		  //Login to valid creditionals
		   
		   //sendKeys(string) is a method in WebElement and used for sending or typing text into field
		     
		   driver.findElement(By.id("input-email")).sendKeys("srikanthmobiles44@gmail.com"); //locate username and enter the mail id
		   
		   Thread.sleep(1000); //wait as per given seconds 
		   
		   driver.findElement(By.id("input-password")).sendKeys("SRItuto@2507"); //locate password and enter the password
		   
		   Thread.sleep(1000); //wait as per given seconds 
		     
		   driver.findElement(By.xpath("//input[@value='Login']")).click();  //locate login or submit and enter the submit button
		   
		   Thread.sleep(1000); //wait as per given seconds 
		   
		   //checking or verifying the account
		   
		   Assert.assertTrue(driver.findElement(By.linkText("Account")).isDisplayed()); //it will check whether it is fail or pass
		   
		   Thread.sleep(1000); //wait as per given seconds
		   
		   driver.findElement(By.xpath("//input[@type='text']")).sendKeys("iPhone"); //locate search and enter any text
		   
		   Thread.sleep(1000); //wait as per given seconds
		   
		   driver.findElement(By.cssSelector(".fa.fa-search")).click();  //locate search and click on
		   
		   Thread.sleep(1000); //wait as per given seconds
		   
		   Assert.assertTrue(driver.findElement(By.linkText("iPhone")).isDisplayed()); //it will check whether it is fail or pass
		   
		   Thread.sleep(1000); //wait as per given seconds
		   
		   driver.findElement(By.linkText("iPhone")).click(); //it will click on iPhone
		   
		   Thread.sleep(1000); //wait as per given seconds
		   
		   Assert.assertTrue(driver.findElement(By.linkText("iPhone")).isDisplayed());
		   
		   Thread.sleep(1000); //wait as per given seconds
		   
		   WebElement quantity=driver.findElement(By.id("input-quantity")); //it will locate and store in WebElement
		   
		   Thread.sleep(1000); //wait as per given seconds
		   
		   quantity.clear(); //it will clear in quantity box
		   
		   Thread.sleep(1000); //wait as per given seconds
		   
		   quantity.sendKeys("2"); //it will type quantity in box
		   
		   Thread.sleep(1000); //wait as per given seconds
		   
		   driver.findElement(By.id("button-cart")).click(); //click on button to add cart
		   
		   Thread.sleep(3000); //wait as per given seconds
		   
		   
		   
		//It will locate, get the text of located one and comparing both and prints is displayed one true or false
		 WebElement a= driver.findElement(By.cssSelector("div[class*='alert-success']"));
		 String text=a.getText();
	    Assert.assertEquals(text,a.getText()); //it will check whether it is equal or not
		 
		 Thread.sleep(2000); //wait as per given seconds
		 
		 //driver.findElement(By.xpath("//a[text()='shopping cart']")).click();  //it will click on shopping cart page 
		 
		 driver.findElement(By.linkText("shopping cart")).click(); //it will click on shopping cart page 
		 
		 Thread.sleep(2000); //wait as per given seconds
		 
		 driver.findElement(By.linkText("Checkout")).click(); 
		}

	}

