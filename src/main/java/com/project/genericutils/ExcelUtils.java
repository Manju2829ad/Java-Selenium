package com.project.genericutils;

import org.apache.poi.ss.usermodel.*;
import java.io.FileInputStream;
import java.lang.reflect.Constructor;

public class ExcelUtils {

    public static Object[][] getData(String path, String sheetName) throws Exception {

    	Workbook workbook = WorkbookFactory.create(new java.io.File(path));
        Sheet sheet = workbook.getSheet(sheetName);

        
        for(int i=0;i<workbook.getNumberOfSheets();i++){
            System.out.println(workbook.getSheetName(i));
        }
        
        
        if(sheet == null){
            workbook.close();
            throw new RuntimeException("Sheet '" + sheetName + "' not found in Excel file");
        }
        
        int rows = sheet.getPhysicalNumberOfRows();
        int cols = sheet.getRow(0).getPhysicalNumberOfCells();

        Object[][] data = new Object[rows - 1][cols];

        for (int i = 1; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                data[i - 1][j] = sheet.getRow(i).getCell(j).toString();
            }
        }
        return data;
    }
    
    
    
    
 // NEW GENERIC POJO METHOD
    public static <T> Object[][] getData(String path,
                                         String sheetName,
                                         Class<T> clazz) throws Exception {

        FileInputStream fis = new FileInputStream(path);
        Workbook workbook = WorkbookFactory.create(fis);
        Sheet sheet = workbook.getSheet(sheetName);

        int rows = sheet.getPhysicalNumberOfRows();
        int cols = sheet.getRow(0).getPhysicalNumberOfCells();

        Object[][] data = new Object[rows - 1][1];

        Constructor<T> constructor = clazz.getDeclaredConstructors().length > 0
                ? (Constructor<T>) clazz.getDeclaredConstructors()[0]
                : null;

        for (int i = 1; i < rows; i++) {

            Object[] rowData = new Object[cols];

            for (int j = 0; j < cols; j++) {
                rowData[j] = sheet.getRow(i).getCell(j).toString();
            }

            T obj = constructor.newInstance(rowData); 

            data[i - 1][0] = obj;
        }

        workbook.close();
        return data;
    }
    
    
    
    
    
    
    
    
    
    
    
}