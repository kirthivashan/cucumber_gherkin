package POM_pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class todayDeals {
	
	static WebDriver dr;
	
	@FindBy(xpath="//div[@id='nav-main']/div[2]/div//ul/li[6]")
	WebElement dealButton;
	
	@FindBy(xpath = "//div[@class='DesktopDiscountAsinGrid-module__grid_pi4xEmM7RAHNMG9sGVBJ']//div[@data-index='0']//div[@class='GridRow-module__container_q6XsDi4clqdE6jhYFSBW']/div[1]/div[2]/div[1]")
	WebElement deal1;
	
	@FindBy(xpath = "//div[@id='title_feature_div']")
	WebElement deal1name;
	
	@FindBy(xpath = "//div[@class='DesktopDiscountAsinGrid-module__grid_pi4xEmM7RAHNMG9sGVBJ']//div[@data-index='0']//div[@class='GridRow-module__container_q6XsDi4clqdE6jhYFSBW']/div[2]/div[2]/div[1]")
	WebElement deal2;
	
	@FindBy(xpath = "//div[@id='title_feature_div']")
	WebElement deal2name;
	
	
	public todayDeals(WebDriver dr) {
		this.dr = dr;
		PageFactory.initElements(dr, this);
	}
	
	public void clickDeals() {
		dealButton.click();
	}
	
	public void getDeal1() {
		deal1.click();
	}
	
	public String getDeal1name() {
		String str = deal1name.getText();
		return str;
	}
	
	public void getDeal2() {
		deal2.click();	
		
	}
	
	public String getDeal2name() {
		String str = deal2name.getText();
		return str;
	}

}
