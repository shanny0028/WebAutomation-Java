package Page;

import managers.FileReaderManager;
import pageobjects.base.Actions;
import pageobjects.base.HomrPageObjects;


public class HomePage extends  HomrPageObjects{
	Actions actions;
	
	public HomePage(Actions actions){
		this.actions = actions;
	}
	
	public void navigateTo_HomePage() {
		actions.getUrl(FileReaderManager.getInstance().getConfigReader().getApplicationUrl());
	}
	public void enterProduct(String product){
		actions.setValue(HomrPageObjects.searchBox,product);
	}

	public void clickOnSearchButton(){
		actions.click(HomrPageObjects.searchButton);
	}

	public void closeBrowser() {
		actions.quit();
	}
}
	
