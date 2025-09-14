package simpleCoding;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumLocator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.spicejet.com/");
		driver.findElement(By.xpath("//div[@data-testid='departure-date-dropdown-label-test-id']/div[2]/div[2]")).click();
		//driver.findElement(By.xpath("//div[@data-testid='undefined-calendar-picker']/div")).click();
		while(!driver.findElement(By.xpath("//div[@data-testid='undefined-month-July-2025']/div[1]/div")).getText().contains("December"))
				{
			driver.findElement(By.xpath("//div[@data-testid='undefined-calendar-picker']/div[@class='css-1dbjc4n r-1loqt21 r-u8s1d r-11xbo3g r-1v2oles r-1otgn73 r-16zfatd r-eafdt9 r-1i6wzkk r-lrvibr r-184en5c']")).click();
				}
		List<WebElement> dates=driver.findElements(By.xpath("//div[@class='css-1dbjc4n r-1awozwy r-14lw9ot r-1loqt21 r-17b3b9k r-gld05i r-1otgn73 r-1aockid']"));
		int size=driver.findElements(By.xpath("//div[@class='css-1dbjc4n r-1awozwy r-14lw9ot r-1loqt21 r-17b3b9k r-gld05i r-1otgn73 r-1aockid']")).size();
		for(int i=0;i<size;i++)
		{
			String text=driver.findElements(By.xpath("//div[@class='css-1dbjc4n r-1awozwy r-14lw9ot r-1loqt21 r-17b3b9k r-gld05i r-1otgn73 r-1aockid']")).get(i).getText();
			if(text.equalsIgnoreCase("29"))
			{
				driver.findElements(By.xpath("//div[@class='css-1dbjc4n r-1awozwy r-14lw9ot r-1loqt21 r-17b3b9k r-gld05i r-1otgn73 r-1aockid']/div")).get(i).click();
				break;

			}

		}



	}

}
