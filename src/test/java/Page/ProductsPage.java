package Page;

import pageobjects.base.Actions;
import pageobjects.base.ProductsPageObjects;

public class ProductsPage extends ProductsPageObjects {
    Actions actions;

    public ProductsPage(Actions actions){
        this.actions = actions;
    }

    public void clickOnHeadFirstJava(){
        actions.click(ProductsPageObjects.headFirstJava);
    }

	public void clickOnHeadFirstPython(){
        actions.click(ProductsPageObjects.headFirstPython);
	}
}
