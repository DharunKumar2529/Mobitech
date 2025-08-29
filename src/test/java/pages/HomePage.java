package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import base.ProjectSpecficationMethod;

public class HomePage extends ProjectSpecficationMethod{
	
	@FindBy(className = "active")
	WebElement Homebtn;
	
	@FindBy(xpath = "//li[normalize-space()=\"Device List\"]")
	WebElement Devicelistbtn;
	
	@FindBy(className = "logout-btn")
	WebElement Logoutbtn;
	
	public HomePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public HomePage home() {
		Homebtn.click();
		return this;
	}
	
	public DeviceListPage devicelist() {
		Devicelistbtn.click();
		return new DeviceListPage(driver);
	}
	
	public LoginPage Logout() {
		Logoutbtn.click();
		return new LoginPage(driver);
	}

}
