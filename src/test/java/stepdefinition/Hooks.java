package stepdefinition;

import cucumber.TestContext;
import managers.FileReaderManager;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class Hooks extends Steps {

    public Hooks(TestContext context) {
        super(context);
    }
    @Before(order = 1, value = "@UI")
    public void setUp() {
        // Remove any pre-existing download files matching your expected name fragment
        // so isFileDownloaded() cannot return a false positive from a previous run.
        String downloadDir = FileReaderManager.getInstance().getConfigReader().getDownloadDir();
        testContext.getPageObjectManager().getActions().clearDownloadDir(downloadDir, "");
    }

    @After(order = 1, value = "@UI or @Mobile")
    public void tearDown(Scenario scenario) {

//        validate if scenario has failed
        if (scenario.isFailed()) {
            final byte[] screenshot = ((TakesScreenshot) testContext.getPageObjectManager().getActions().getdriver()).getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot, "image/png", scenario.getName());
        }
        System.out.println("closing browse9940454");
        testContext.getPageObjectManager().getActions().quit();
    }
}