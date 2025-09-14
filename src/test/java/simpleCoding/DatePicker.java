package simpleCoding;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DatePicker {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		driver.get("https://jqueryui.com/datepicker/");
		System.out.println(driver.findElements(By.tagName("iframe")).size());
		driver.switchTo().frame(0);
		driver.findElement(By.cssSelector(".hasDatepicker")).click();
		
		while(!driver.findElement(By.xpath("//div[@class='ui-datepicker-title']")).getText().contains("December"))
		{
			driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click();
		}
		List<WebElement> dates=driver.findElements(By.className("ui-state-default"));
		int size=driver.findElements(By.className("ui-state-default")).size();
		for(int i=0;i<size;i++)
		{
			String text=driver.findElements(By.className("ui-state-default")).get(i).getText();
			if(text.equalsIgnoreCase("29"))
			{
				driver.findElements(By.className("ui-state-default")).get(i).click();
				break;
			}
		}
		
		driver.switchTo().defaultContent();

	}




	}


