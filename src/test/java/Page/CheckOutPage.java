package Page;

import pageobjects.base.Actions;
import pageobjects.base.CheckOutPageObjects;

public class CheckOutPage extends CheckOutPageObjects {
    Actions actions;

    public CheckOutPage(Actions actions){
        this.actions = actions;
    }

    public void clickSoppingCart(){
        actions.click(CheckOutPageObjects.shoppingCart);
    }

    public void clicksOnProceedCheckPOut(){
        actions.click(CheckOutPageObjects.proceedCheckPOut);
    }

}
