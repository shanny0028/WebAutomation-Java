package cucumber;
 
import enums.EnvironmentType;
import managers.AppiumDriverManager;
import managers.FileReaderManager;
import managers.PageObjectManager;
import managers.DriverFactory;
import pageobjects.base.Actions;
import pageobjects.base.MobActions;

import java.net.MalformedURLException;

public class TestContext {
	private DriverFactory webDriveManager;
	private AppiumDriverManager appiumDriverManager;
	private PageObjectManager pageObjectManager;
	
	public TestContext() throws MalformedURLException {
		Actions actions = null;
		MobActions mobActions = null;

		EnvironmentType env = FileReaderManager.getInstance().getConfigReader().getEnvironment();

		if (env == EnvironmentType.MOBILE) {
			appiumDriverManager = new AppiumDriverManager();
			mobActions = appiumDriverManager.getDriver() != null
					? new MobActions(appiumDriverManager.getDriver()) : null;
		} else {
			webDriveManager = new DriverFactory();
			actions = webDriveManager.getDriver() != null
					? new Actions(webDriveManager.getDriver()) : null;
		}

		pageObjectManager = new PageObjectManager(actions, mobActions);
	}
	
	public DriverFactory getWebDriverManager() {
		return webDriveManager;
	}
	
	public PageObjectManager getPageObjectManager() {
		return pageObjectManager;
	}

	public AppiumDriverManager getAppiumDriverManager() {
		return appiumDriverManager;
	}
 
}