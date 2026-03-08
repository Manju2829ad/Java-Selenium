package dataproviders;

import org.testng.annotations.DataProvider;

import com.project.genericutils.ExcelUtils;

import pojo.CreateCampaign;

public class CreateCampaignDataProviderClass {

	

	@DataProvider(name="createCampaign")
	
	public static Object[][] getCreateCampaignData() throws Exception {
		
		String path = System.getProperty("user.dir")+ "/src/test/resources/DDT.xlsx";
		
		
		return  ExcelUtils.getData(path, "createCampaign",CreateCampaign.class);
		
		
		
	}
	
	
	
	
}
