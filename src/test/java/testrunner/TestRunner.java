
package testrunner;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;
 
@RunWith(Cucumber.class)
@CucumberOptions(
		features = "src/test/resources/functionalTest",
				glue= {"stepdefinition"},
				dryRun = false,
				monochrome = true, tags = "",
				plugin = {"pretty", "html:TestReports/Html", "json:TestReports/Json/cucumber.json", "junit:TestReports/Junit/cucumber.xml"}
				
		)
public class TestRunner {
}