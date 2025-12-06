package Stepdef;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.WebDriver;

import POM_pages.todayDeals;
import Utilities.BaseClass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class stepdef1 {
	
	static WebDriver dr;
	BaseClass b;
	todayDeals d;
	
	@Given("launch the browser and launch the amazon url")
	public void launch_the_browser_and_launch_the_amazon_url() {
		b = new BaseClass();
	   dr =  b.launch_browser("https://www.amazon.in");
	}

	@Then("Assert the title and url of the page")
	public void assert_the_title_and_url_of_the_page() {
	    
	}

	@When("The user clicks on Today deals")
	public void the_user_clicks_on_today_deals() {
	    d = new todayDeals(dr);
	    d.clickDeals();
	    
	}

	@Then("Assert the page contains deals")
	public void assert_the_page_contains_deals() {
	    
	}

	@When("Click on the first item on the Today deals")
	public void click_on_the_first_item_on_the_today_deals() {
		
		d = new todayDeals(dr);
		 d.getDeal1();
	    
	}

	@Then("Assert the product name of the item clicked")
	public void assert_the_product_name_of_the_item_clicked() {
		d = new todayDeals(dr);
		String str1 = "OnePlus Nord CE5 | Massive 7100mAh Battery | MediaTek Dimensity 8350 Apex | Powered by OnePlus AI | 8GB + 128GB | Black Infinity";
		String str2 = d.getDeal1name();
		
		assertEquals(str2, str1);
	    
	}

	@When("User comes back to deals page")
	public void user_comes_back_to_deals_page() {
		d = new todayDeals(dr);
		d.clickDeals();
	    
	}

	@Then("Click on the second item in today deals")
	public void click_on_the_second_item_in_today_deals() {
		d = new todayDeals(dr);
		d.getDeal2();
	    
	}

	@Then("Assert the name of the product clicked")
	public void assert_the_name_of_the_product_clicked() {
		d = new todayDeals(dr);
		
		assertEquals(
				d.getDeal2name(),
				"iQOO 15 (Legend, 16GB RAM, 512GB Storage) | Fastest Snapdragon 8 Elite Gen 5 Processor* | Origin OS 6 - Out of The Box* | Samsung 2K M14 Lead OLED Display - First time Ever in Android"
				
				);
	  
	}


}
