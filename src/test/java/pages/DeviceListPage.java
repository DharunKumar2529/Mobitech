package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import base.ProjectSpecficationMethod;

public class DeviceListPage extends ProjectSpecficationMethod {
	
	@FindBy(xpath = "//input[@placeholder=\"Add new device\"]")
	WebElement newdevicename;
	
	@FindBy(xpath = "//button[normalize-space()=\"Add Device\"]")
	WebElement adddevicebtn;
	
	@FindBy(className = "back-home-btn")
	WebElement backtohomebtn;
	
	@FindBy(xpath = "//div[2]//div[1]//button[1]")
	WebElement device1editbtn;
	
	@FindBy(xpath = "//div[3]//div[1]//button[2]")
	WebElement device1deletebtn;
	
	@FindBy(xpath = "//input[@value=\"dev1\"]")
	WebElement editname;
	
	@FindBy(xpath = "//button[normalize-space()=\"Save\"]")
	WebElement savebtn;
	
	@FindBy (xpath = "//button[normalize-space()=\"Cancel\"]")
	WebElement cancelbtn;
	
	public DeviceListPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public DeviceListPage enterdevicename(String devicename) {
		newdevicename.sendKeys(devicename);
		return this;
	}
	
	public DeviceListPage adddevice() {
		adddevicebtn.click();
		return this;
	}
	
	public HomePage backtohomepage() {
		backtohomebtn.click();
		return new HomePage(driver);
	}
	
	public DeviceListPage deviceedit() {
		device1editbtn.click();
		return this;
	}
	
	public DeviceListPage devicedelete() {
		device1deletebtn.click();
		return this;
	}
	
	public DeviceListPage editdevicename(String editdevname) {
		editname.click();
		editname.clear();
		editname.sendKeys(editdevname);
		return this;
	}
	
	public DeviceListPage savename() {
		savebtn.click();
		return this;
	}
	
	public DeviceListPage canceledit() {
		cancelbtn.click();
		return this;
	}

}
