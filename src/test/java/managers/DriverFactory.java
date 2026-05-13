package managers;
 
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import enums.DriverType;
import enums.EnvironmentType;
import io.github.bonigarcia.wdm.WebDriverManager;

import static java.time.temporal.ChronoUnit.SECONDS;


public class DriverFactory {
	private WebDriver driver;
	private AppiumDriver mobDriver;
	private static DriverType driverType;
	private static EnvironmentType environmentType;

 
	public DriverFactory() {
		driverType = FileReaderManager.getInstance().getConfigReader().getBrowser();
		environmentType = FileReaderManager.getInstance().getConfigReader().getEnvironment();
	}
 
	public WebDriver getDriver() throws MalformedURLException {
		if(driver == null) driver = createDriver();
		return driver;
	}
 
	private WebDriver createDriver() throws MalformedURLException {
		   switch (environmentType) {	    
	        case LOCAL : driver = createLocalDriver();
	        	break;
	        case REMOTE : driver = createRemoteDriver();
	        	break;
			case MOBILE : driver= null;
		   }
		   return driver;
	}


	private WebDriver createRemoteDriver() {
		throw new RuntimeException("RemoteWebDriver is not yet implemented");
	}
 
	private WebDriver createLocalDriver() {
        switch (driverType) {
        case FIREFOX :
			// WebDriverManager.firefoxdriver().setup();
			driver = new FirefoxDriver();
	    	break;
        case CHROME :
			// WebDriverManager.chromedriver().setup();
			ChromeOptions options = new ChromeOptions();
			options.addArguments("--disable-notifications","--disable-infobars");
			options.setAcceptInsecureCerts(false);
			String downloadDir = FileReaderManager.getInstance().getConfigReader().getDownloadDir();
			java.util.HashMap<String, Object> chromePrefs = new java.util.HashMap<>();
			chromePrefs.put("download.default_directory", downloadDir);
			chromePrefs.put("download.prompt_for_download", false);
			chromePrefs.put("download.directory_upgrade", true);
			chromePrefs.put("safebrowsing.enabled", true);
			options.setExperimentalOption("prefs", chromePrefs);
        	driver = new ChromeDriver(options);
    		break;
        case INTERNETEXPLORER :
			// WebDriverManager.iedriver().setup();
			driver = new InternetExplorerDriver();
    		break;
        }
 
        if(FileReaderManager.getInstance().getConfigReader().getBrowserWindowSize()) driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.of(FileReaderManager.getInstance().getConfigReader().getImplicitlyWait(),SECONDS));
		return driver;
	}
	public void closeDriver() {
		driver.close();
		driver.quit();
	}	
 
}