package pageobjects.base;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;
import org.openqa.selenium.By;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriver.Window;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

public class Actions {
    WebDriver driver;
    AppiumDriver driver2;
    private static final int DEFAULT_TIMEOUT = 10;

    public Actions (WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public WebElement waitForElementToBeClickable(By selector) {
        return new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_TIMEOUT))
                .until(ExpectedConditions.elementToBeClickable(selector));
    }

    public WebElement waitForElementToBeClickable(By selector, int timeoutSeconds) {
        return new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds))
                .until(ExpectedConditions.elementToBeClickable(selector));
    }

    public WebElement waitForVisibilityOfElement(By selector) {
        return new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_TIMEOUT))
                .until(ExpectedConditions.visibilityOfElementLocated(selector));
    }

    public WebElement waitForVisibilityOfElement(By selector, int timeoutSeconds) {
        return new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds))
                .until(ExpectedConditions.visibilityOfElementLocated(selector));
    }

    public boolean waitForInvisibilityOfElement(By selector) {
        return new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_TIMEOUT))
                .until(ExpectedConditions.invisibilityOfElementLocated(selector));
    }

    public WebElement waitForPresenceOfElement(By selector) {
        return new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_TIMEOUT))
                .until(ExpectedConditions.presenceOfElementLocated(selector));
    }

    public void clearInput(By selector){
        driver.findElement(selector).clear();
    }

    public void setValu(By selector, String value){
        // does work of driver.findElement(By.id("ainput")).sendKeys("10");
        driver.findElement(selector).sendKeys(value);
    }

    public String getInputFieldValue(By selector) {
        // does work of driver.findElement(By.id("coutput")).getAttribute("value")
        String inputFieldValue = driver.findElement(selector).getAttribute("value");
        return inputFieldValue;
    }

    public Boolean isVisible(By selector){
        if(driver.findElement(selector).isDisplayed()){
            return true;
        };
        return false;
    }

    public void click(By selector){
        driver.findElement(selector).click();
    }

    public void getUrl(String url){
        driver.get(url);
        driver.manage().addCookie(new Cookie("testcookie", "testvalue"));
    }

    public void setValue(By selector,String text){
        driver.findElement(selector).sendKeys(text);
        
    }

    public void quit(){
        driver.close();
        System.out.println("close method used");
        driver.quit();
    }
    public WebDriver getdriver(){
       return driver;
    }

    public void scroll(int startX, int startY, int endX, int endY) {
        if (driver instanceof AppiumDriver) {
            AppiumDriver appiumDriver = (AppiumDriver) driver; // Typecast WebDriver to AppiumDriver
            // TouchAction<?> touchAction = new TouchAction<>(appiumDriver);
            // touchAction
            //         .press(PointOption.point(startX, startY))
            //         .waitAction(WaitOptions.waitOptions(Duration.ofSeconds(1)))
            //         .moveTo(PointOption.point(endX, endY))
            //         .release()
            //         .perform();
            // System.out.println("Scroll action performed on mobile");
        } else {
            System.out.println("Scroll action is only available for mobile automation (AppiumDriver)");
        }
    }

    /**
     * Clicks the element identified by {@code selector} to trigger a file download,
     * then waits up to {@code timeoutSeconds} for a file whose name contains
     * {@code fileNameFragment} to appear in {@code downloadDir}.
     *
     * @param selector        locator of the download button/link
     * @param downloadDir     absolute path of the directory where the file is saved
     * @param fileNameFragment part of the expected file name (e.g. "report" or "invoice.pdf")
     * @param timeoutSeconds  maximum time to wait for the file
     * @return the downloaded {@link File} if found within the timeout
     * @throws RuntimeException if the file is not downloaded within the timeout
     */
    public File clickAndDownload(By selector, String downloadDir, String fileNameFragment, int timeoutSeconds) {
        driver.findElement(selector).click();
        return waitForDownload(downloadDir, fileNameFragment, timeoutSeconds);
    }

    /**
     * Waits up to {@code timeoutSeconds} for a file whose name contains
     * {@code fileNameFragment} to appear in {@code downloadDir} and to finish
     * downloading (i.e. no accompanying .crdownload / .part temp file).
     *
     * @param downloadDir     absolute path of the directory to watch
     * @param fileNameFragment part of the expected file name
     * @param timeoutSeconds  maximum time to wait
     * @return the matched {@link File}
     * @throws RuntimeException if the file is not found in time
     */
    public File waitForDownload(String downloadDir, String fileNameFragment, int timeoutSeconds) {
        File dir = new File(downloadDir);
        long deadline = System.currentTimeMillis() + TimeUnit.SECONDS.toMillis(timeoutSeconds);

        while (System.currentTimeMillis() < deadline) {
            File[] matches = dir.listFiles(f -> {
                String name = f.getName().toLowerCase();
                return f.isFile()
                        && name.contains(fileNameFragment.toLowerCase())
                        && !name.endsWith(".crdownload")  // Chrome incomplete download
                        && !name.endsWith(".part");        // Firefox incomplete download
            });

            if (matches != null && matches.length > 0) {
                System.out.println("File downloaded successfully: " + matches[0].getAbsolutePath());
                return matches[0];
            }

            try {
                TimeUnit.SECONDS.sleep(1);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new RuntimeException("Interrupted while waiting for file download", e);
            }
        }

        throw new RuntimeException(
                "File containing '" + fileNameFragment + "' was not downloaded to '"
                + downloadDir + "' within " + timeoutSeconds + " seconds.");
    }

    /**
     * Verifies that a file whose name contains {@code fileNameFragment} exists
     * in {@code downloadDir}.
     *
     * @param downloadDir     absolute path of the directory to check
     * @param fileNameFragment part of the expected file name
     * @return {@code true} if the file exists, {@code false} otherwise
     */
    public boolean isFileDownloaded(String downloadDir, String fileNameFragment) {
        File dir = new File(downloadDir);
        File[] matches = dir.listFiles(f -> f.isFile()
                && f.getName().toLowerCase().contains(fileNameFragment.toLowerCase())
                && !f.getName().endsWith(".crdownload")
                && !f.getName().endsWith(".part"));
        return matches != null && matches.length > 0;
    }

    /**
     * Deletes all files in {@code downloadDir} whose names contain {@code fileNameFragment}.
     * Call this in a {@code @Before} hook to prevent stale files from causing false positives.
     *
     * @param downloadDir     absolute path of the directory to clean
     * @param fileNameFragment part of the file name to match; pass {@code ""} to delete ALL files
     */
    public void clearDownloadDir(String downloadDir, String fileNameFragment) {
        File dir = new File(downloadDir);
        File[] toDelete = dir.listFiles(f -> f.isFile()
                && f.getName().toLowerCase().contains(fileNameFragment.toLowerCase()));
        if (toDelete == null) return;
        for (File f : toDelete) {
            if (f.delete()) {
                System.out.println("Deleted stale download: " + f.getName());
            } else {
                System.err.println("Could not delete: " + f.getAbsolutePath());
            }
        }
    }
}
