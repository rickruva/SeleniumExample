package steps_definitions;

import Actions.GoogleActions;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class GoogleSteps {

    GoogleActions ga = new GoogleActions();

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
