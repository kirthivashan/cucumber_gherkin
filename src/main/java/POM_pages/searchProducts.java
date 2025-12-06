package POM_pages;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class searchProducts {
	
	static WebDriver dr;
	
	@FindBy(xpath = "//input[@id='twotabsearchtextbox']")
	WebElement sbox;
	
	@FindBy(xpath = "//div[@role='listitem'][1]//div[@class='s-widget-container s-spacing-small s-widget-container-height-small celwidget slot=MAIN template=SEARCH_RESULTS widgetId=search-results_1']//div[@class='s-image-padding']")
	WebElement watch;
	
	
	@FindBy(xpath="//div[@id='titleSection']//span")
	WebElement watchname;
	
	@FindBy(xpath = "//div[@role='listitem'][1]//div[@class='s-widget-container s-spacing-small s-widget-container-height-small celwidget slot=MAIN template=SEARCH_RESULTS widgetId=search-results_1']//div[@class='s-image-padding']")
	WebElement shoe;
	
	@FindBy(xpath = "//div[@id='titleSection']//span")
	WebElement shoename;
	
	@FindBy(xpath = "//div[@id='381d3a41-2e53-4568-aecf-ab5468012eb3']")
	WebElement laptop;
	
	@FindBy(xpath = "//div[@id='titleSection']")
	WebElement laptopname;
	
	
	public searchProducts(WebDriver dr){
		this.dr = dr;
		PageFactory.initElements(dr, this);
	}
	
	public void searchBox(String item) {
		sbox.sendKeys(item,Keys.ENTER);
	}
	
	public void getWatch() {
		watch.click();
	}
	
	public String getWname() {
		String str = watchname.getText();
		return str;
	}
	
	public void getShoe() {
		shoe.click();
	}
	
	public String getSName() {
		String str = shoename.getText();
		return str;
		
	}
	
	public void getLap() {
		laptop.click();
	}
	
	public String getLName() {
		String str = laptopname.getText();
		return str;
	
	}
	
	public String getTitle1() {
		
		return dr.getTitle();
	}
	
	public String getTitle2() {
       return dr.getTitle();
	}

	public String getTitle3() {
         return dr.getTitle();
	}
	
	

}
