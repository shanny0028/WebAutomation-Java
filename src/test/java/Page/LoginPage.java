package Page;

import managers.FileReaderManager;
import pageobjects.base.Actions;
import pageobjects.base.LoginPageObjects;

public class LoginPage extends LoginPageObjects {
    Actions actions;

    public LoginPage(Actions actions){
        this.actions = actions;
    }

    private void enterEmail(){
        actions.setValue(LoginPageObjects.enterEmail,FileReaderManager.getInstance().getConfigReader().getLoginEmail());
    }

    private void clickOnContinue(){
        actions.click(LoginPageObjects.clickOnContinue);
    }

    private void enterPassword(){
        actions.setValue(LoginPageObjects.enterPassword,FileReaderManager.getInstance().getConfigReader().getLoginPassword());
    }

    private void clickOnSignIn(){
        actions.click(LoginPageObjects.signIn);
    }

    public void loginToCheckOut(){
        enterEmail();
        clickOnContinue();
        enterPassword();
        clickOnSignIn();
    }
}
