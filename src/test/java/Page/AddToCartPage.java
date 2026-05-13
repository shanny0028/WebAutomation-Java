package Page;

import pageobjects.base.Actions;
import pageobjects.base.AddToCartPageObjects;

public class AddToCartPage {
    Actions actions;
    public AddToCartPage(Actions actions){
        this.actions = actions;
    }

    public void addToCart(){
        actions.click(AddToCartPageObjects.addToCart);
    }
}
