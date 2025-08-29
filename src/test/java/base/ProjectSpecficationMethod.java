package base;

import org.testng.annotations.BeforeMethod;
import utils.Utility;

public class ProjectSpecficationMethod extends Utility {

	
	@BeforeMethod
	public void browserLaunchAndUrlLoad() {
		
		launchBrowserAndloadUrl("Chrome", "https://dev-qa-assessment.mwsresearchcentre.com/login");
	}
	
	
	//@AfterMethod
	public void closeBrowser() {
		browserClose();
	}
	
	

}
