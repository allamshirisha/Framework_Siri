package Poi_basics;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Properties;

import org.testng.annotations.Test;

public class Working_with_propertyfile {
@Test
public void demo() throws Exception {
	String path = "./Test_Configration/TestConfigration.properties.txt";
	FileInputStream fis = new FileInputStream(new File(path));
	
	//create an object of properties class
	Properties prop = new Properties();
	prop.load(fis);
	//to retrive the values from the property file
String fname =	prop.getProperty("Firstname");
	
	System.out.println(fname);
	String lname =	prop.getProperty("Lastname");	
	
	System.out.println(lname);
	
	
	
	
}
}
