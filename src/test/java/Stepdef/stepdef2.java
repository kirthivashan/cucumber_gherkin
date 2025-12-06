package Stepdef;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.WebDriver;

import POM_pages.searchProducts;
import Utilities.BaseClass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class stepdef2 {
	
	static WebDriver dr;
	BaseClass b;
	searchProducts s;
	static String s1;
	static String s2;
	static String s3;
	
	
	
	@Given("Launch the browser and launch the url")
	public void launch_the_browser_and_launch_the_url() {
		b = new BaseClass();
		dr = b.launch_browser("https://www.amazon.in");
		
	}

	@When("User enters the {string} to be searched")
	public void user_enters_the_to_be_searched(String prd) {
	    s = new searchProducts(dr);
	    s.searchBox(prd); 
	}

	@Then("The {string} to be displayed")
	public void the_to_be_displayed(String prd) {
		
		if(prd.equals("watch")) {
	    	s.getWatch();
	    	s1 = s.getWname();
	    	assertEquals(s1,s.getTitle1());
	    }else if(prd.equals("shoe")) {
	    	s.getShoe();
	    	s2 = s.getSName();
	    	assertEquals(s2,s.getTitle2());
	    }else {
	    	s.getLap();
	    	s3 = s.getLName();
	    	assertEquals(s3,s.getTitle3());
	    } 
	}

	@Then("Assert the name of the product")
	public void assert_the_name_of_the_product() {
	    
	}
}
