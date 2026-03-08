package dataproviders;

import org.testng.annotations.DataProvider;
import com.project.genericutils.ExcelUtils;
import com.project.genericutils.ConfigReader;

public class LoginDataProvider {

    @DataProvider(name = "loginData")
    public static Object[][] getLoginData() throws Exception {

    	
        String path = System.getProperty("user.dir")
                + "/" + ConfigReader.get("excel.path");

    	System.out.println("Excel Path: " + path);

    	
        return ExcelUtils.getData(path, "loginTest");
    }
    
    
    
}