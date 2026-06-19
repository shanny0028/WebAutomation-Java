package stepdefinition;

import cucumber.TestContext;
import managers.FileReaderManager;
import pageobjects.base.Actions;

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
        Actions webActions = testContext.getPageObjectManager().getActions();
        if (webActions != null) {
            webActions.clearDownloadDir(downloadDir, "");
        }
    }

    @After(order = 1, value = "@UI or @Mobile")
    public void tearDown(Scenario scenario) {
        Actions webActions = testContext.getPageObjectManager().getActions();
        if (webActions == null) {
            return;
        }

        // Keep hook errors out of scenario results so report generation remains stable.
        if (scenario.isFailed()) {
            try {
                final byte[] screenshot = ((TakesScreenshot) webActions.getdriver()).getScreenshotAs(OutputType.BYTES);
                scenario.attach(screenshot, "image/png", scenario.getName());
            } catch (Exception e) {
                System.err.println("Failed to capture screenshot in @After hook: " + e.getMessage());
            }
        }

        System.out.println("closing browse9940454");
        try {
            webActions.quit();
        } catch (Exception e) {
            System.err.println("Driver already closed during @After hook: " + e.getMessage());
        }
    }
}