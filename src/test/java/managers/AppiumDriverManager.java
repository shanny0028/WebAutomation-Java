package managers;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;

public class AppiumDriverManager {
    private static final ThreadLocal<AppiumDriver> DRIVER_HOLDER = new ThreadLocal<>();

    public AppiumDriver getDriver() {
        AppiumDriver driver = DRIVER_HOLDER.get();
        if (driver == null) {
            try {
                driver = creteMobileDriver();
                DRIVER_HOLDER.set(driver);
                System.out.println("driver is inside try");
            } catch (MalformedURLException e) {
                e.printStackTrace();
            }
        }
        System.out.println("driver is given");
        return driver;
    }

    private AppiumDriver creteMobileDriver() throws MalformedURLException {
        AppiumDriver driver = null;
        String platform= FileReaderManager.getInstance().getConfigReader().getMobilePlatform();
        switch (platform) {
            case "android" :
                System.out.println("inside Andriod" );
                DesiredCapabilities dc= getAppiumDesiredCapabilities();
                driver = new AndroidDriver(dc);
                break;
            case "ios" :
                System.out.println("inside IOS" );
                DesiredCapabilities dc1 = getIOSDesiredCapabilities();
                driver = new IOSDriver(dc1);
                break;
        }
        return driver;
    }

    private boolean isAndroid() {
        // Check if the target platform is Android
        return true; // Modify as per your needs
    }

    private boolean isIOS() {
        // Check if the target platform is iOS
        return false; // Modify as per your needs
    }

    private static DesiredCapabilities getAppiumDesiredCapabilities() {
        DesiredCapabilities capabilities = new DesiredCapabilities();
        capabilities.setCapability("appPackage", "com.android.vending");
        capabilities.setCapability("appActivity", "com.lenovo.FileBrowser2");
        capabilities.setCapability("appium.deviceName", "Motorola");
        capabilities.setCapability("platformName", "Android");
        capabilities.setCapability("platformVersion", "7.0 ");
        capabilities.setCapability("appium.automationName", "Appium");
        capabilities.setCapability("appium.udid", "ZY223F35WS");
        return capabilities;
    }

    private static DesiredCapabilities getIOSDesiredCapabilities() {
        DesiredCapabilities capabilities = new DesiredCapabilities();
        capabilities.setCapability("appPackage", "com.oneplus.calculator");
        capabilities.setCapability("appium.deviceName", "iphone");
        capabilities.setCapability("platformName", "iOS");
        capabilities.setCapability("platformVersion", "16.5");
        capabilities.setCapability("appium.automationName", "Appium");
        capabilities.setCapability("appium.udid", "00008020-0009213C26D3002E");
        capabilities.setCapability("bundleId", "com.apple.calculator");
        return capabilities;
    }
    public void closeDriver() {
        AppiumDriver driver = DRIVER_HOLDER.get();
        if (driver != null) {
            try {
                driver.quit();
            } finally {
                DRIVER_HOLDER.remove();
            }
        }
    }
}
