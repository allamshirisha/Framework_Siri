package Poi_basics;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Properties_DWS {
	public WebDriver driver;
@Test
public void Tc1() throws Exception {
	
	//property file
	FileInputStream fis = new FileInputStream(new File("./Test_Configration/TestConfigration.txt"));
	
Properties prop = new Properties();
prop.load(fis);

String browsername =prop.getProperty("browser");
String	time = prop.getProperty("timeout");
String url = prop.getProperty("url");

	
		 driver = new ChromeDriver();
		driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get(url);
		driver.findElement(By.linkText("Log in")).click();
		driver.findElement(By.id("Email")).sendKeys(prop.getProperty("username"));
		driver.findElement(By.id("Password")).sendKeys(prop.getProperty("password"));
		driver.findElement(By.xpath("(//input[@type='submit'])[2]")).click();
		Thread.sleep(2000);
		driver.close();
	
	
	
	
	
	
	
	
	
	
	
}
}
