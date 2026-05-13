package stepdefinition;

import cucumber.TestContext;
import io.cucumber.java.en.Given;

public class MobHomePageSteps  extends Steps {

    public MobHomePageSteps(TestContext context) {
        super(context);
    }

    @Given("^user is on Mobile Home Page$")
    public void userIsOnHomePage() {
        mobHomePage.selectMethod();
    }

}