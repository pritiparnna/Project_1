package simpleCoding;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DfferentAlerts {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		driver.manage().window().maximize();
		//driver.findElement(By.xpath("//button[@onclick='jsAlert()']")).click();
		//Normal Alert with ok button
		/*  Alert a=driver.switchTo().alert();
		System.out.println(a.getText());
		//driver.switchTo().alert().accept();
		a.accept();		*/
		
		//Confirmation alert with ok and cancel button
		driver.findElement(By.xpath("//button[@onclick='jsConfirm()']")).click();
		driver.switchTo().alert().accept();
		//driver.switchTo().alert().dismiss();
		
		//Prompting alert -Input box
		
		/*driver.findElement(By.xpath("//button[@onclick='jsPrompt()']")).click();
		Thread.sleep(5000);
		Alert s=driver.switchTo().alert();
		s.sendKeys("Welcome");
		s.accept();*/

	}

}
