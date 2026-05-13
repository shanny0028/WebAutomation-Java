package stepdefinition;

import cucumber.TestContext;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import managers.FileReaderManager;

import java.io.IOException;

public class HomePageSteps extends Steps{

    public HomePageSteps(TestContext context) {
        super(context);
    }

    @Given("^user is on Home Page$")
    public void userIsOnHomePage() {
        homePage.navigateTo_HomePage();
    }

    @When("^he search for \"(.*)\"$")
    public void heSearchFor(String product) throws IOException {
//		mylist=reader.getexceldata("data",1);
//		System.out.println("My Name"+mylist.get(0).get("NAME"));
        mylist = FileReaderManager.getInstance().getExcelReader().getexceldata("data");
        for (int i = 0; i < mylist.size(); i++) {
            System.out.println("lets checl list ++" + mylist.get(i));
        }
//		reader.getexceldata("data",3);
        System.out.println("printiing webelement for Andriod "+ mobHomePage.selectMethod());
        homePage.enterProduct(product);
        homePage.clickOnSearchButton();
    }

    @When("^choose to buy the first item$")
    public void chooseToBuyTheFirstItem() {
        productsPage.clickOnHeadFirstJava();
    }

    @When("^Add product to shopping cart$")
    public void addsProductToShoppingCart() {
        addToCartPage.addToCart();
    }


    @When("^User clicks on shopping cart$")
    public void userClicksOnShoppingCart() {
        checkOutPage.clickSoppingCart();
    }

    @When("^Clicks on proceed to check out$")
    public void userClicksOnProceedCheckOut() {
        checkOutPage.clicksOnProceedCheckPOut();
    }

    @Then("^User should be asked to login before checkout$")
    public void enterPersonalDetailsOnLoginPage() throws InterruptedException {
        loginPage.loginToCheckOut();
        homePage.closeBrowser();
    }
}
