package pageobjects.base;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;

public class MobActions {
    AppiumDriver driver;

    public MobActions (AppiumDriver driver){
        this.driver = driver;
    }

    public AppiumDriver getDriver() {
        return driver;
    }

    public void clearInput(By selector){
        driver.findElement(selector).clear();
    }

    public void setValu(By selector, String value){
        driver.findElement(selector).sendKeys(value);
    }

    public String getInputFieldValue(By selector) {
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
    }

    public void setValue(By selector,String text){
        driver.findElement(selector).sendKeys(text);
    }

}
