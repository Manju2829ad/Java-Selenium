package pojo;

public class CreateCampaign {

	
	private String tcID;
	
	private String campaignName;
	
	private String campaignStatus;
	
	
   private String targetSize;
   
   
   private String expectedDate;
   
   private String  targetAudience;
   
   private String description;

   private  String expectedResult;
   
   
   public CreateCampaign(String tcID, String campaignName, String campaignStatus, String targetSize, String expectedDate,
		String targetAudience, String description,String expectedResult) {
	super();
	this.tcID = tcID;
	this.campaignName = campaignName;
	this.campaignStatus = campaignStatus;
	this.targetSize = targetSize;
	this.expectedDate = expectedDate;
	this.targetAudience = targetAudience;
	this.description = description;
	this.expectedResult= expectedResult;
	
}

   
   
   
   


   public String getTcID() {
	return tcID;
   }



   public String getCampaignName() {
	return campaignName;
   }

  

   public String getCampaignStatus() {
	return campaignStatus;
   }

 

   public String getTargetSize() {
	return targetSize;
   }

  

   public String getExpectedDate() {
	return expectedDate;
   }

   

   public String getTargetAudience() {
	return targetAudience;
   }

 

   public String getDescription() {
	return description;
   }





   public String getExpectedResult() {
	return expectedResult;
   }

  
   
   
   
	
}
