package tests;

import org.testng.annotations.Test;

import base.ProjectSpecficationMethod;
import pages.DeviceListPage;
import pages.HomePage;
import pages.LoginPage;

public class TC_001_AllTest extends ProjectSpecficationMethod {

	@Test
	public void DevicelistTest() throws InterruptedException {
		
		new LoginPage(driver)
		.loginmobile("0987654321")
		.loginpassword("userpass")
		.loginbtn();
		
		Thread.sleep(2000);
		
		new HomePage(driver)
		.devicelist();
		
		Thread.sleep(2000);
		
		new DeviceListPage(driver)
		.enterdevicename("dev1")
		.adddevice()
		.enterdevicename("dev2")
		.adddevice();
		
		Thread.sleep(2000);
		
		new DeviceListPage(driver)
		.deviceedit()
		.editdevicename("dev1.1")
		.savename();
		
		Thread.sleep(2000);
		
		new DeviceListPage(driver)
		.devicedelete();
		
		Thread.sleep(2000);
		
		new DeviceListPage(driver)
		.backtohomepage();
		
		Thread.sleep(2000);
		
		new HomePage(driver)
		.Logout();
		
		Thread.sleep(2000);
	}

}
