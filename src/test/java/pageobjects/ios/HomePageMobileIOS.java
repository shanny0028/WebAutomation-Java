package pageobjects.ios;
import org.openqa.selenium.By;
import pageobjects.base.HomePageMobile;

public class HomePageMobileIOS extends HomePageMobile {
    public HomePageMobileIOS() {
        super();
        this.calculator = By.xpath("//IOS[@id='abc']");
    }
}