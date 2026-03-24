package com.project.genericutils;

import java.io.FileInputStream;
import java.io.InputStream;
import java.util.Properties;

import org.apache.poi.sl.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;



public class ExcelTest {

	public static void main(String [] args ) {

		
		String path = System.getProperty("user.dir")+"/src/test/resources/DDT.xlsx";
		
		try {
			 Object [] [] data = getData(path,"LoginTest");
			 
			 for(Object [] row:data) {
				 
				 for(Object cell:row) {
					 
					 System.out.print(cell+" " +"-- ");
					 
				 }
			 }
			 
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	} 
	
	
	
	public static String getPropertyData(String propType) {
		
		try { 
			
			InputStream iS= ExcelTest.class.getClassLoader().getResourceAsStream("config.properties");
					
					
					
					
					Properties prop = new Properties();
					
					 prop.load(iS);
					 
				       
					 return switch(propType) {
					 
					 case "browser"->prop.getProperty(propType);
					 
					 case "url"->prop.getProperty(propType);
					 
					 case "username"-> prop.getProperty(propType);
					 
					 case "password" ->prop.getProperty(propType);
					 
					 
					 default->  propType+" does not exist ";
					 
					 } ;
					 
					 
					 
			
		} catch(Exception e) {
			
			e.printStackTrace();
			
			throw new RuntimeException(e.getMessage()+" dont have the requested prop type "+propType);
		}
 		 
		
	}
	
	
	
	public static Object [] [] getData(String path, String sheetName) throws Exception {
		
		
		try {
			
			//open excel file as an input stream 
			
			FileInputStream fis= new FileInputStream(path);

			//create Workbook instance using the input stream
			
			Workbook workbook  =  WorkbookFactory.create(fis);
			
			//get the sheet from the workbook
			
			org.apache.poi.ss.usermodel.Sheet sheet = workbook.getSheet(sheetName);
			
			if(sheet==null) {
			
			throw new RuntimeException("Sheet "+sheetName+" not found in " +path);
			
			}
			// get the actual no of rows 
			
			int totalRows = sheet.getPhysicalNumberOfRows();
			
			// get no of columns 
			
			int  totalCols = sheet.getRow(0).getPhysicalNumberOfCells();
			
			// create 2D array to store the data
			
			Object [] [] data = new Object[totalRows-1][totalCols];
			
			
			// loop through the rows and columns to read the data and store in 2D array
			
			for(int i=1;i<totalRows;i++) {
				
				
				//get the current rows 
				
				Row row = sheet.getRow(i);
				
				for(int j=0;j<totalCols;j++) {
					
					// get the cell value 
					
					Cell cell = row.getCell(j);
					
					
					
					data[i-1][j] = cell.toString();
					
					
				}
				 
			}
			
System.out.println(data.toString());
			
			workbook.close();
			
			
			
			return data;	
			
			
			
			
		}
		
			
        
			
			
			
			catch(Exception e) {
			 throw new RuntimeException(e);
			
		}
	

	
	}
}

