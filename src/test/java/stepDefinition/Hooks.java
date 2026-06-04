package stepDefinition;

import base.BaseTest;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import util.ScreenshotUtil;

public class Hooks {

    @Before
    public void setUp() {
        BaseTest.initDriver();
    }

    @After
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed()) {
            ScreenshotUtil.captureScreenshot(BaseTest.driver, scenario.getName());
        }
        BaseTest.quitDriver();
    }
}
