package demo;



import org.testng.annotations.Test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

public class TestNGMultiBrowserDemo {
	WebDriver driver=null;
	

	@Parameters("browserName")
	
	@BeforeTest
	public void setUp(String browserName)
	{
		System.out.println("Browser name :"+browserName);
		System.out.println("Thread id :"+Thread.currentThread().getId());
		if(browserName.equalsIgnoreCase("chrome"))
		{
			driver = new ChromeDriver();
		}else if(browserName.equalsIgnoreCase("firefox"))
		{
			driver = new FirefoxDriver();
		}else if(browserName.equalsIgnoreCase("edge"))
		{
			driver = new EdgeDriver();
		}
	}
	@Test
	public void test1() throws InterruptedException
	{
		driver.get("https://google.com");
		Thread.sleep(4000);
	}
	@AfterTest
	public void tearDown()
	{
		driver.quit();
	}


}
