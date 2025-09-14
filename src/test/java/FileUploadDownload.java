import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Iterator;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class FileUploadDownload {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		String fruitName="Apple";
		String updatedValue="598";
		String fileName="/Users/amitpatra/downloads/FileUploadDownload.xlsx";
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(7));
		driver.get("https://rahulshettyacademy.com/upload-download-test/index.html");
		//download
		driver.findElement(By.id("downloadButton")).click();
		//upload
		//Edit excel getColumnNumber of Price ,getRowNumber of Apple-> update excel with row,col
		int col=getColumnNumber(fileName,"Price");
		int row=getRowNumber(fileName,"Apple");
		Assert.assertTrue(updateCell(fileName,row,col,updatedValue));
		WebElement upload=driver.findElement(By.cssSelector("input[type='file']"));
		upload.sendKeys("/Users/amitpatra/downloads/FileUploadDownload.xlsx");
		//wait for success message to show up and wait for disappear.
		//verify updated excel data to showing in the web table.
		By toastLocator=By.cssSelector(".Toastify__toast-body div:nth-child(2)");
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(toastLocator));
		String toastMessage=driver.findElement(toastLocator).getText();
		System.out.println(toastMessage);
		Assert.assertEquals("Updated Excel Data Successfully.", toastMessage);
		wait.until(ExpectedConditions.invisibilityOfElementLocated(toastLocator));
		String priceColumn=driver.findElement(By.xpath("//div[text()='Price']")).getAttribute("data-column-id");
		String actualPrice=driver.findElement(By.xpath("//div[text()='"+fruitName+"']/parent::div/parent::div/div[@id='cell-"+priceColumn+"-undefined']")).getText();
		System.out.println(actualPrice);
		Assert.assertEquals(updatedValue,actualPrice);
		

	}

	private static boolean updateCell(String fileName, int row, int col, String updatedValue) throws IOException {
		
		ArrayList<String> a=new ArrayList<String>();
		FileInputStream fis=new FileInputStream("/Users/amitpatra/downloads/FileUploadDownload.xlsx");
		XSSFWorkbook workbook=new XSSFWorkbook(fis);
		XSSFSheet sheet=workbook.getSheet("Sheet1");
		Row rowField=sheet.getRow(row-1);
		Cell cellField=rowField.getCell(col-1);	//as getRow(),getCell() start with 0th index
		cellField.setCellValue(updatedValue);
		FileOutputStream fos=new FileOutputStream(fileName);
		workbook.write(fos);
		workbook.close();
		fis.close();
		return true;
	}

	private static int getRowNumber(String fileName, String text) throws IOException {
		ArrayList<String> a=new ArrayList<String>();
		FileInputStream fis=new FileInputStream("/Users/amitpatra/downloads/FileUploadDownload.xlsx");
		XSSFWorkbook workbook=new XSSFWorkbook(fis);
		XSSFSheet sheet=workbook.getSheet("Sheet1");
		Iterator<Row> rows=sheet.iterator();
		int k=1;
		int rowIndex=-1;
		while(rows.hasNext())
		{
			Row firstRow=rows.next();
			Iterator<Cell> ce=firstRow.cellIterator();
			while(ce.hasNext())
			{
				Cell cell=ce.next();
				if(cell.getCellType()==CellType.STRING && cell.getStringCellValue().equalsIgnoreCase(text))
				{
					rowIndex=k;
				}
			}
			k++;
				
				
		}
		return rowIndex;
	}

	private static int getColumnNumber(String fileName, String colName) throws IOException {
		// TODO Auto-generated method stub
		
		ArrayList<String> a=new ArrayList<String>();
		FileInputStream fis=new FileInputStream("/Users/amitpatra/downloads/FileUploadDownload.xlsx");
		XSSFWorkbook workbook=new XSSFWorkbook(fis);
		XSSFSheet sheet=workbook.getSheet("Sheet1");
		Iterator<Row> rows=sheet.iterator();
		Row firstRow=rows.next();
		Iterator<Cell> ce=firstRow.cellIterator();
		int k=1;
		int column=0;
		while(ce.hasNext())
		{
			Cell value=ce.next();
			if(value.getStringCellValue().equalsIgnoreCase(colName))
			{
				column=k;
			}
			k++;
		}
		System.out.println(column);
		return column;
		
	}

}
