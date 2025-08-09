package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class BaseTest {
	
	protected WebDriver driver;

	@BeforeMethod
	public  void basetest() {
		
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://admin-demo.nopcommerce.com/login");
				
	}
	

	@Test
	public void sampleTest() {
		System.out.println("Running test...");
	}

	
	@AfterMethod
	public void teardown()
	{
		if (driver!=null)
		{
			driver.quit();
		}
	}
	
	
	
}
