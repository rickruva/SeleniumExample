package steps_definitions;

import Utils.Driver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

import java.util.List;

public class Hooks {
    private static final List<String> validBrowsers = List.of("chrome", "firefox");

    @Before
    public void setup(Scenario scenario) {
        String browser = scenario.getSourceTagNames()
                .stream()
                .map(x -> x.substring(1))
                .filter(validBrowsers::contains)
                .findFirst()
                .orElse("chrome");

        System.out.println(browser);

        Driver.getNewDriver(browser, 20);
    }

    @After
    public void teardown() {
        Driver.closeDriver();
    }
}
