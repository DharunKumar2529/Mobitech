package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import base.ProjectSpecficationMethod;

public class LoginPage extends ProjectSpecficationMethod {
	
	@FindBy (xpath = "//input[@placeholder=\"Mobile\"]")
	WebElement mobile;
	
	@FindBy (xpath = "//input[@placeholder=\"Password\"]")
	WebElement password;
	
	@FindBy (className = "login-button")
	WebElement loginbutton;
	
	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	
	public LoginPage loginmobile(String Mobile) {
		mobile.sendKeys(Mobile);
		return this;
	}
	
	public LoginPage loginpassword(String Password) {
		password.sendKeys(Password);
		return this;
	}
	
	public HomePage loginbtn() {
		loginbutton.click();
		return new HomePage(driver);
	}

}
