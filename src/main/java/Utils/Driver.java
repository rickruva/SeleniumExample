package Utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import lombok.Getter;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxDriverLogLevel;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Driver {
    private static WebDriver driver;
    @Getter
    private static WebDriverWait wait;
    private static int waitDuration=20;
    private static String defaultBrowser = "chrome";

    private WebDriver setDriver(String browser){
        if (driver !=null){
            closeDriver();
        }
        switch (browser.toLowerCase()){
            case "chrome": driver = SetUpChrome();
            break;
            case "firefox": driver = SetUpFireFox();
            break;
            default: throw new RuntimeException("Web browser not supported: " + browser);
        }
        wait = new WebDriverWait(driver, Duration.ofSeconds(waitDuration));
        return driver;
    }

    private WebDriver SetUpChrome() {
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.setHeadless(false);
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("window-size=1920,1200");
        System.setProperty("webdriver.chrome.whitelistedIps", "");

        return new ChromeDriver(options);
    }

    private WebDriver SetUpFireFox() {
        WebDriverManager.firefoxdriver().setup();

        FirefoxOptions options = new FirefoxOptions();
        options.setHeadless(false);
        options.setLogLevel(FirefoxDriverLogLevel.ERROR);
        options.addArguments("--width 1920");
        options.addArguments("--height 1200");
        System.setProperty(FirefoxDriver.SystemProperty.BROWSER_LOGFILE,"/dev/null");


        return new FirefoxDriver(options);
    }

    public static WebDriver getDriver(){
        if(driver == null){
            Driver.waitDuration = 20;
            return new Driver().setDriver(defaultBrowser);
        }
        return driver;
    }

    public static WebDriver getNewDriver(String browser, int waitDuration){
        Driver.waitDuration = waitDuration;
        return new Driver().setDriver(browser);
    }
    public static void closeDriver(){
        if(driver != null){
            driver.quit();
            driver = null;
        }
    }
}
