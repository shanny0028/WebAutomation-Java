package testrunner;
import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

import static io.cucumber.junit.platform.engine.Constants.FILTER_TAGS_PROPERTY_NAME;
import static io.cucumber.junit.platform.engine.Constants.GLUE_PROPERTY_NAME;
import static io.cucumber.junit.platform.engine.Constants.PLUGIN_PROPERTY_NAME;

@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("functionalTest")
@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "stepdefinition")
@ConfigurationParameter(
        key = PLUGIN_PROPERTY_NAME,
        value = "pretty, html:TestReports/test.html, json:TestReports/Json/cucumber.json, junit:TestReports/Junit/cucumber.xml"
)
@ConfigurationParameter(key = FILTER_TAGS_PROPERTY_NAME, value = "@test1")
public class TestRunner {
}

// Legacy JUnit4 runner kept for reference:
//
// import io.cucumber.junit.Cucumber;
// import io.cucumber.junit.CucumberOptions;
// import org.junit.runner.RunWith;
//
// @RunWith(Cucumber.class)
// @CucumberOptions(
//         features = "src/test/resources/functionalTest",
//         glue= {"stepdefinition"},
//         dryRun = false,
//         monochrome = true,
//         tags = "@test1",
//         plugin = {
//                 "pretty",
//                 "html:TestReports/test.html",
//                 "json:TestReports/Json/cucumber.json",
//                 "junit:TestReports/Junit/cucumber.xml"
//         }
// )
// public class TestRunner {
// }