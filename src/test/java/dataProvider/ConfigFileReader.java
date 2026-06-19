package dataProvider;
 
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;
 
import enums.DriverType;
import enums.EnvironmentType;
 
public class ConfigFileReader {	
	private Properties properties;
	private final String propertyFilePath= "configs\\Configuation.properties";
 
	public ConfigFileReader(){
		BufferedReader reader;
		try {
			reader = new BufferedReader(new FileReader(propertyFilePath));
			properties = new Properties();
			try {
				properties.load(reader);
				reader.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		} catch (FileNotFoundException e) {
			e.printStackTrace();
			throw new RuntimeException("Configuration.properties not found at " + propertyFilePath);
		}		
	}
 
	public String getDriverPath(){
		String driverPath = properties.getProperty("driverPath");
		if(driverPath!= null) return driverPath;
		else throw new RuntimeException("Driver Path not specified in the Configuration.properties file for the Key:driverPath");		
	}
 
	public long getImplicitlyWait() {		
		String implicitlyWait = properties.getProperty("implicitlyWait");
		if(implicitlyWait != null) {
			try{
				return Long.parseLong(implicitlyWait);
			}catch(NumberFormatException e) {
				throw new RuntimeException("Not able to parse value : " + implicitlyWait + " in to Long");
			}
		}
		return 30;		
	}
 
	public String getApplicationUrl() {
		String url = properties.getProperty("url");
		if(url != null) return url;
		else throw new RuntimeException("Application Url not specified in the Configuration.properties file for the Key:url");
	}
 
	public DriverType getBrowser() {
		// CLI (-Dbrowser=chrome) takes priority over config file
		String browserName = System.getProperty("browser");
		if (browserName == null) browserName = properties.getProperty("browser");
		if (browserName == null || browserName.equalsIgnoreCase("chrome")) return DriverType.CHROME;
		else if (browserName.equalsIgnoreCase("firefox")) return DriverType.FIREFOX;
		else if (browserName.equalsIgnoreCase("iexplorer")) return DriverType.INTERNETEXPLORER;
		else if (browserName.equalsIgnoreCase("edge")) return DriverType.EDGE;
		else throw new RuntimeException("Unsupported browser: '" + browserName + "'. Use: chrome, firefox, edge, iexplorer");
	}

	public EnvironmentType getEnvironment() {
		// CLI (-Denvironment=remote) takes priority over config file
		String environmentName = System.getProperty("environment");
		if (environmentName == null) environmentName = properties.getProperty("environment");
		if (environmentName == null || environmentName.equalsIgnoreCase("local")) return EnvironmentType.LOCAL;
		else if (environmentName.equalsIgnoreCase("remote")) return EnvironmentType.REMOTE;
		else if (environmentName.equalsIgnoreCase("mobile")) return EnvironmentType.MOBILE;
		else throw new RuntimeException("Unsupported environment: '" + environmentName + "'. Use: local, remote, mobile");
	}

	/**
	 * Remote grid / BrowserStack hub URL.
	 * CLI: -DremoteUrl=https://user:key@hub-cloud.browserstack.com/wd/hub
	 */
	public String getRemoteUrl() {
		String remoteUrl = System.getProperty("remoteUrl");
		if (remoteUrl == null) remoteUrl = properties.getProperty("remoteUrl");
		if (remoteUrl != null) return remoteUrl;
		throw new RuntimeException("remoteUrl not set. Pass -DremoteUrl=<hub-url> or add remoteUrl to config.");
	}

	/** BrowserStack user name (optional, can be embedded in remoteUrl). CLI: -Dbs.user=xxx */
	public String getBrowserstackUser() {
		String val = System.getProperty("bs.user");
		return val != null ? val : properties.getProperty("bs.user", "");
	}

	/** BrowserStack automate key (optional, can be embedded in remoteUrl). CLI: -Dbs.key=xxx */
	public String getBrowserstackKey() {
		String val = System.getProperty("bs.key");
		return val != null ? val : properties.getProperty("bs.key", "");
	}
 
	public Boolean getBrowserWindowSize() {
		String windowSize = properties.getProperty("windowMaximize");
		if(windowSize != null) return Boolean.valueOf(windowSize);
		return true;
	}
	
	public String getLoginEmail() {
		String email = properties.getProperty("email");
		if(email != null) return email;
		else throw new RuntimeException("Login Email is not specified in the Configuration.properties file for the Key:email");
	}
	
	public String getLoginPassword() {
		String password = properties.getProperty("password");
		if(password != null) return password;
		else throw new RuntimeException("Login password is not specified in the Configuration.properties file for the Key:password");
	}

	public String getMobilePlatform() {
		String platform = properties.getProperty("platform");
		if(platform != null) return platform;
		else throw new RuntimeException("platform  is not specified in the Configuration.properties file for the Key:password");
	}

	public String getDownloadDir() {
		String downloadDir = properties.getProperty("downloadDir");
		if(downloadDir != null) return downloadDir;
		return System.getProperty("user.home") + "/Downloads";
	}
 
}