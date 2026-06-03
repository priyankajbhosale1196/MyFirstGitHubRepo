package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import listeners.TestListeners;
import org.testng.annotations.Listeners;

@Listeners(TestListeners.class)
@CucumberOptions(
        tags = "@test",
        features = "src/test/resources/features",
        glue = {"stepDefinition"},
        plugin = {
                "pretty",
                "html:target/cucumber-reports/cucumber.html",
                "json:target/cucumber-reports/cucumber.json"
        },
        monochrome = true
)
public class TestRunner extends AbstractTestNGCucumberTests {

}
