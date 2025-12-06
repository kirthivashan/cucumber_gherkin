package Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features = {"C:\\Users\\kirthivashan.v1\\eclipse-workspace\\cucumber_testng_ecom\\Resources\\todayDeals.feature",
				"C:\\Users\\kirthivashan.v1\\eclipse-workspace\\cucumber_testng_ecom\\Resources\\todayDeals.feature"},
		glue = {"Stepdef"},
		plugin = {"pretty","html:target/htmlreports/report.html"}
		
		)
public class runner1 extends AbstractTestNGCucumberTests{

}
