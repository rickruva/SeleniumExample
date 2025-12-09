package Actions;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;
import java.util.List;

public class GoogleActions {
    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(name = "q")
    private WebElement searchBar;

    @FindBy(name = "btnK")
    private WebElement searchButton;

    @FindBy(xpath = "//cite")
    private List<WebElement> expectedResult;


    public GoogleActions(){
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.setHeadless(false);
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("window-size=1920,1200");
        System.setProperty("webdriver.chrome.whitelistedIps", "");

        driver = new ChromeDriver(options);

        PageFactory.initElements(driver, this);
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
        System.out.println("\n\n\n\n\nGoing to google");
    }

    private void i_SearchForWwe(String wwe) {
        searchBar.sendKeys(wwe);
        wait.until(ExpectedConditions.elementToBeClickable(searchButton)).click();
        System.out.println("Searching for WWE");
    }
    private void i_SeeResultsRelatingToWwe() {
        Assert.assertFalse(expectedResult.isEmpty());
        driver.close();
    }
}
