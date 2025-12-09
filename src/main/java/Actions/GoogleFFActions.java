package Actions;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;
import java.util.List;

public class GoogleFFActions {
    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(name = "q")
    private WebElement searchBar;

    @FindBy(name = "btnK")
    private WebElement searchButton;

    @FindBy(xpath = "//cite")
    private List<WebElement> expectedResult;


    public GoogleFFActions(){
        WebDriverManager.firefoxdriver().setup();

        FirefoxOptions options = new FirefoxOptions();
        options.setHeadless(false);
        options.addArguments("--width=1920");
        options.addArguments("--height=1200");

        driver = new FirefoxDriver(options);

        // 👇 Add this line
        //options.setBinary("/Applications/Firefox.app/Contents/MacOS/firefox");

        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }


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
        driver.get("https://www.google.com/");
        PageFactory.initElements(driver, this);
        System.out.println("\n\n\n\n\nGoing to google");
    }

    private void i_SearchForWwe(String wwe) {
        searchBar.sendKeys(wwe);
        wait.until(ExpectedConditions.elementToBeClickable(searchButton)).click();
        System.out.println("Searching for WWE");
    }
    private void i_SeeResultsRelatingToWwe() {
        Assert.assertFalse(expectedResult.isEmpty());
    }
}
