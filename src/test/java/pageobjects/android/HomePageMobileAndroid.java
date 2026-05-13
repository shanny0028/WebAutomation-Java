package pageobjects.android;
import org.openqa.selenium.By;
import pageobjects.base.HomePageMobile;

public class HomePageMobileAndroid extends HomePageMobile {
    public HomePageMobileAndroid() {
        super();
        this.calculator =  By.id("twotabsearchtextbox");
    }
}