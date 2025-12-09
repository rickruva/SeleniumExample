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
//        String browser = scenario.getSourceTagNames()
//                .stream()
//                .map(tag -> {
//                    if(tag.startsWith("@") && tag.length() > 1) return tag.substring(1);
//                    return tag.replace("@","");
//                })
//                .map(String::toLowerCase)
//                .filter(validBrowsers::contains)
//                .findFirst()
//                .orElse("chrome");
        String browser = "chrome";
        if(scenario.getSourceTagNames().contains("@firefox")){
            browser = "firefox";
        }
        //String browser

        System.out.println(browser);

        Driver.getNewDriver(browser, 20);
    }

    @After
    public void teardown() {
        Driver.closeDriver();
    }
}
