package dataproviders;

import java.io.File;

import org.testng.annotations.DataProvider;

import com.project.genericutils.ExcelUtils;

import pojo.AddProduct;

public class CreateProductDataProvider {

	
	
       @DataProvider(name="CreateProductDataProvider")
       
       public static Object [] [] getCreateProductData() throws Exception{
    	   
    	   
    	//   String path = System.getProperty("user.dir")+"/src/test/resources/DDT.xlsx";
    	  
    	   
    	   File file = new File ( 
    			   
    			   
    			   CreateProductDataProvider.class.getClassLoader().getResource("DD.xlsx").getFile()
    			   
    			   ) ;
    	   
    	   
     		
    	   
    			   
    	   
    	   
    	                return    ExcelUtils.getData(file.getAbsolutePath(), "createProductData",AddProduct.class);
    	   
       }
    		   


}

