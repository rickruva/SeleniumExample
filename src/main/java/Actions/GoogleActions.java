package Actions;

import Pages.GooglePage;
import Utils.Driver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;


public class GoogleActions extends ParentActions {
    GooglePage locators;

    public void ImOnGoogleHomePage() {
        Im_OnGoogleHomePage();
    }

    public void iSearchForWwe(String wwe) {
        i_SearchForWwe(wwe);
    }

    public void iSeeResultsRelatingToWwe() {
        i_SeeResultsRelatingToWwe();
    }

    private void Im_OnGoogleHomePage() {
        Driver.getDriver().get("https://www.google.com/");
        locators = new GooglePage();
        System.out.println("\n\n\n\n\nGoing to google");
    }

    private void i_SearchForWwe(String wwe) {
        locators.getSearchBar().sendKeys(wwe);
        Driver.getWait().until(ExpectedConditions.elementToBeClickable(locators.getSearchButton())).click();
        System.out.println("Searching for WWE");
    }

    private void i_SeeResultsRelatingToWwe() {
        Assert.assertFalse(locators.getExpectedResult().isEmpty());
        Driver.closeDriver();
    }
}
