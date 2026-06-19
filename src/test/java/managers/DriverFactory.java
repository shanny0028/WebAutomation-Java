package managers;
 
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import enums.DriverType;
import enums.EnvironmentType;

import java.util.HashMap;
import static java.time.temporal.ChronoUnit.SECONDS;


public class 
DriverFactory {
	private static final ThreadLocal<WebDriver> DRIVER_HOLDER = new ThreadLocal<>();
	private final DriverType driverType;
	private final EnvironmentType environmentType;

 
	public DriverFactory() {
		driverType = FileReaderManager.getInstance().getConfigReader().getBrowser();
		environmentType = FileReaderManager.getInstance().getConfigReader().getEnvironment();
	}
 
	public WebDriver getDriver() throws MalformedURLException {
		WebDriver driver = DRIVER_HOLDER.get();
		if(driver == null) {
			driver = createDriver();
			DRIVER_HOLDER.set(driver);
		}
		return driver;
	}
 
	private WebDriver createDriver() throws MalformedURLException {
		   switch (environmentType) {	    
	        case LOCAL : return createLocalDriver();
	        case REMOTE : return createRemoteDriver();
			case MOBILE : return null;
			default: return null;
		   }
	}


	/**
	 * Creates a RemoteWebDriver pointing at a Selenium Grid or BrowserStack hub.
	 *
	 * Command-line examples:
	 *   Selenium Grid : mvn test -Denvironment=remote -Dbrowser=chrome -DremoteUrl=http://localhost:4444/wd/hub
	 *   BrowserStack  : mvn test -Denvironment=remote -Dbrowser=chrome \
	 *                       -DremoteUrl=https://hub-cloud.browserstack.com/wd/hub \
	 *                       -Dbs.user=<user> -Dbs.key=<key>
	 */
	private WebDriver createRemoteDriver() throws MalformedURLException {
		String remoteUrl = FileReaderManager.getInstance().getConfigReader().getRemoteUrl();
		MutableCapabilities capabilities = buildCapabilitiesForRemote();

		// BrowserStack extra capabilities (ignored when user/key are blank)
		String bsUser = FileReaderManager.getInstance().getConfigReader().getBrowserstackUser();
		String bsKey  = FileReaderManager.getInstance().getConfigReader().getBrowserstackKey();
		if (!bsUser.isEmpty() && !bsKey.isEmpty()) {
			HashMap<String, Object> bsOptions = new HashMap<>();
			bsOptions.put("userName", bsUser);
			bsOptions.put("accessKey", bsKey);
			bsOptions.put("browserName", driverType.name().toLowerCase());
			capabilities.setCapability("bstack:options", bsOptions);
			// embed credentials in URL if not already present
			if (!remoteUrl.contains("@")) {
				remoteUrl = remoteUrl.replace("https://", "https://" + bsUser + ":" + bsKey + "@");
			}
		}

		WebDriver driver = new RemoteWebDriver(new URL(remoteUrl), capabilities);
		
		System.out.println("RemoteWebDriver created: " + remoteUrl + " | browser: " + driverType);
		return driver;
	}

	private MutableCapabilities buildCapabilitiesForRemote() {
		switch (driverType) {
			case FIREFOX:  return new FirefoxOptions();
			case EDGE:     return new EdgeOptions();
			case CHROME:
			default:       return new ChromeOptions();
		}
	}
 
	private WebDriver createLocalDriver() {
        WebDriver driver;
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
        case EDGE :
			EdgeOptions edgeOptions = new EdgeOptions();
			edgeOptions.addArguments("--disable-notifications", "--disable-infobars");
			driver = new EdgeDriver(edgeOptions);
			break;
        default:
			throw new IllegalStateException("Unsupported browser type: " + driverType);
        }
 
        if(FileReaderManager.getInstance().getConfigReader().getBrowserWindowSize()) driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.of(FileReaderManager.getInstance().getConfigReader().getImplicitlyWait(),SECONDS));
		return driver;
	}
	public void closeDriver() {
		WebDriver driver = DRIVER_HOLDER.get();
		if (driver != null) {
			try {
				driver.quit();
			} finally {
				DRIVER_HOLDER.remove();
			}
		}
	}	
 
}