package Poi_basics;


import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;
public class Working_with_ExcelFile {
@Test
public void demo() throws Exception {
	
String path = "./Test_Data/DWS_Test_Data.xlsx";
FileInputStream fis = new FileInputStream(new File(path));
//create a workbook  where the test data is stored
Workbook book = WorkbookFactory.create(fis);

//acess the sheet where the data  is presentfor you to work on

			Sheet sheet= book.getSheet("Names");
		
			//print the values of cells
			//String row = sheet.getRow(1).getCell(1).toString();
			//System.out.println(row);
			
			//physical no of rows --> to take the rows that have been used in excel file
			
		int row1 =	sheet.getPhysicalNumberOfRows();
		int cloumn = sheet.getRow(0).getPhysicalNumberOfCells();
		//System.out.println(row1);
		//System.out.println(cloumn);
		
		//to print all the rows
//		for(int i=0;i<=row1-1;i++ ) {
//		String	cellvalue = sheet.getRow(i).getCell(0).toString();
//		System.out.println(cellvalue);
//		}
		for(int i=0;i<=row1-1;i++ ) {
			for(int j=0;j<=cloumn-1;j++ ) {
				System.out.print(sheet.getRow(i).getCell(j).toString()+"");
			}
			System.out.println();
		}
		
}
}