package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        plugin = {
                "pretty",
                "html:target/cucumber-reports.html",
                "json:target/cucumber-reports.json"
        },
        features = "src/main/resources/features",
        glue = "steps"
)
public class TestRunner extends AbstractTestNGCucumberTests {
}
