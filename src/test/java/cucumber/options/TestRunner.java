package cucumber.options;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;


@RunWith(Cucumber.class)
@CucumberOptions(features="src/test/java/features", glue={"stepDefinitions"}, 
//tags="@DeletePlace or @AddPlace", 
plugin = "html:target/cucumber-reports.html")

public class TestRunner {

	



}
