package dataproviders;

import org.testng.annotations.DataProvider;

import com.project.genericutils.ExcelUtils;

public class DashboardDataProvider {

	
	@DataProvider(name="dashboardData")
	
	public static Object[][] getDashboardData() throws Exception {
		
		String path = System.getProperty("user.dir")+ "/src/test/resources/DDT.xlsx";
		
		
		return  ExcelUtils.getData(path, "DashboardData");
		
		
	}
}
