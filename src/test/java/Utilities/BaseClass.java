package Utilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseClass {
	
	WebDriver dr;
	
	
	public WebDriver launch_browser(String url) {
		
		dr = new ChromeDriver();
		dr.get(url);
		dr.manage().window().maximize();
		return dr;
	}

}
