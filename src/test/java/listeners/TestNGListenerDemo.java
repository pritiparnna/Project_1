package listeners;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.SkipException;
import org.testng.annotations.Test;
//@Listeners({listeners.TestNGListeners.class})  //class level
public class TestNGListenerDemo {
	@Test
	public void test1()
	{
		System.out.println("I am inside test1");
	}
	@Test
	public void test2()
	{
		System.out.println("I am inside test2");
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.findElement(By.xpath("//textarea[@name='q']")).sendKeys("abc");
		driver.findElement(By.xpath("//textarea[@name='abc']")).sendKeys("abc");
	}
	@Test
	public void test3()
	{
		System.out.println("I am inside test3");
		throw new SkipException("This test is skipped");
	}

}
