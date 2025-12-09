package steps_definitions;

import Actions.GoogleActions;
import Actions.GoogleFFActions;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class GoogleSteps {
    GoogleActions ga2;
    GoogleFFActions ga = new GoogleFFActions();

//
//    @Before
//    public void setup() {
//        ga = new GoogleActions();
//    }

    @Given("I'm on the google home page")
    public void ImOnGoogleHomePage() {
        ga.ImOnGoogleHomePage();
    }

    @When("I search for wwe")
    public void iSearchForWwe() {
        ga.iSearchForWwe("wwe");
    }

    @Then("I see results relating to wwe")
    public void iSeeResultsRelatingToWwe() {
        ga.iSeeResultsRelatingToWwe();
    }
}
