package Poi_basics;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.time.Duration;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DWS_Register {

	@DataProvider(name="RegisterTestData")
	public Object[][] getTestData() throws Exception {
		String path = "./Test_Data/DWS_Test_Data.xlsx";
		FileInputStream fis = new FileInputStream(new File(path));
		//create a workbook
		Workbook book = WorkbookFactory.create(fis);
	Sheet	sheet = book.getSheet("Register");
	
	int rowcount = sheet.getPhysicalNumberOfRows();
	//System.out.println(rowcount);
	int columncount = sheet.getRow(0).getPhysicalNumberOfCells();
	//System.out.println(columncount);
	
	Object [][] data = new Object[rowcount-1][columncount];
	for(int i=1;i<rowcount;i++) {
		for(int j=0;j<=columncount-1;j++) {
			data[i-1][j]=sheet.getRow(i).getCell(j).toString();
		}
	}
	return data;
	
	}
	
	@Test(dataProvider ="RegisterTestData")
	public void registertestcase(String firstname,String lastname,String email,String password, String confirmpassword) {
//		System.out.println(firstname);
//		System.out.println(lastname);
//
//		System.out.println(email);
//
//		System.out.println(password);
//		System.out.println(confirmpassword);
		WebDriver driver = new ChromeDriver() ;
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://demowebshop.tricentis.com/");	
		driver.findElement(By.linkText("Register")).click();
		
		driver.findElement(By.id("gender-female")).click();
		driver.findElement(By.id("FirstName")).sendKeys(firstname);
		driver.findElement(By.id("LastName")).sendKeys(lastname);
		driver.findElement(By.id("Email")).sendKeys(email);
		driver.findElement(By.id("Password")).sendKeys(password);
		driver.findElement(By.id("ConfirmPassword")).sendKeys(confirmpassword);
		driver.findElement(By.id("register-button")).click();
        driver.close();
		
	}
}
