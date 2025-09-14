package simpleCoding;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AlertGeneration {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://omayo.blogspot.com");
		JavascriptExecutor js=(JavascriptExecutor)driver;
		//js.executeScript("alert('Selenium java')");
		//js.executeScript("confirm('Do you agree')");
		js.executeScript("prompt('Enter a text')");
		
		WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.alertIsPresent());
		
		Alert a =driver.switchTo().alert();
		String txt=a.getText();
		System.out.println(txt);
		a.accept();

	}

}
