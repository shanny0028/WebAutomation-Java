package Page;

import managers.FileReaderManager;
import pageobjects.android.HomePageMobileAndroid;
import pageobjects.base.HomePageMobile;
import pageobjects.base.MobActions;
import pageobjects.ios.HomePageMobileIOS;

public class MobHomePage {
    MobActions mobActions;
    HomePageMobile homePageMobile;

    public MobHomePage(MobActions mobActions){
        this.mobActions = mobActions;
        this.homePageMobile = getHomePageMobile();
    }

    public HomePageMobile getHomePageMobile() {
        String platform= FileReaderManager.getInstance().getConfigReader().getMobilePlatform();
        System.out.println("what is platoform"+platform);
		if(homePageMobile == null){
			if (platform.equals("android")) {
                System.out.println("inside Android PO");
				homePageMobile= new HomePageMobileAndroid();
			}else{
                System.out.println("inside IOS PO");
				homePageMobile= new HomePageMobileIOS();
			}
			return homePageMobile;
		}
		return homePageMobile;
    }

    public String selectMethod() {
        // Use the class-level homepage instance
//        Actions.getUrl(FileReaderManager.getInstance().getConfigReader().getApplicationUrl());
        System.out.println("990099"+homePageMobile.calculator);
//        Actions.click(HomePageMobile.calculator);
        return  "success";
    }
}