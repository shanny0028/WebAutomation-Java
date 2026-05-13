package stepdefinition;

import Page.*;
import cucumber.TestContext;
import managers.PageObjectManager;
import pageobjects.base.Actions;
import pageobjects.base.MobActions;

import java.util.List;
import java.util.Map;


public class Steps {
    TestContext testContext;
    HomePage homePage;
    ProductsPage productsPage;
    AddToCartPage addToCartPage;
    CheckOutPage checkOutPage;
    LoginPage loginPage;
    Actions actions;
    MobActions mobActions;
    List<Map<String, String>> mylist;

    MobHomePage mobHomePage;

    public Steps(TestContext context) {
        testContext = context;
        PageObjectManager pom = testContext.getPageObjectManager();
        homePage = pom.getPage(HomePage.class);
        productsPage = pom.getPage(ProductsPage.class);
        addToCartPage = pom.getPage(AddToCartPage.class);
        checkOutPage = pom.getPage(CheckOutPage.class);
        loginPage = pom.getPage(LoginPage.class);
        mobHomePage = pom.getPage(MobHomePage.class);
        actions = pom.getActions();
        mobActions = pom.getMobileActions();
    }
}
