package Actions;

import Pages.GooglePage;
import Pages.ResultPage;
import Utils.Driver;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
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
        Driver.getDriver().get("https://www.bing.com/");
        locators = new GooglePage();
        System.out.println("\n\n\n\n\n Going to bing");
    }

    private void i_SearchForWwe(String wwe) {
        Driver.getWait().until(ExpectedConditions.elementToBeClickable(locators.getCreatorLinks()));
        Driver.getWait().until(ExpectedConditions.elementToBeClickable(locators.getSearchBar())).sendKeys(wwe, Keys.ENTER);
        System.out.println("Searching for WWE");
    }

    private void i_SeeResultsRelatingToWwe() {
        Driver.getWait().until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//cite")));
        ResultPage resultLocators = new ResultPage();

        Assert.assertFalse(resultLocators.getExpectedResult().isEmpty());
        Driver.closeDriver();
    }
}
