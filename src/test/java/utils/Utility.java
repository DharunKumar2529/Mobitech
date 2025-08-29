package utils;

import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Utility {

	public static WebDriver driver;
	
	public static Properties prop = new Properties();
		
	public void launchBrowserAndloadUrl(String browser, String url) {
		
		driver = new ChromeDriver();
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));	
	}
	public void browserClose() {
		driver.close();
	}

}
