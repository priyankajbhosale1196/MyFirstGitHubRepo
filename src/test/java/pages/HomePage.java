package pages;

import base.BaseTest;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import util.ScreenshotUtil;

public class HomePage {
    private static final Logger logger =
            LogManager.getLogger(HomePage.class);

    public HomePage() {
        PageFactory.initElements(BaseTest.driver, this);
    }

    @FindBy(xpath = "//a[contains(text(),'Dropdown')]")
    WebElement herokuappDropdown_text;

    @FindBy(xpath = "//select[@id='dropdown']")
    WebElement herokuappDropdown_Element;

    public void openHeroKuApp() throws InterruptedException {
        BaseTest.driver.get("https://the-internet.herokuapp.com/");
        Thread.sleep(4000);
        String pageTitle = BaseTest.driver.getTitle();
        String currentURL = BaseTest.driver.getCurrentUrl();
        logger.info("current title: " + pageTitle + " current URL: " + currentURL);
        ScreenshotUtil.captureScreenshot(BaseTest.driver, "LoginPage");
    }

    public void selectDropdown() throws InterruptedException {
        herokuappDropdown_text.click();
        Select select = new Select(herokuappDropdown_Element);
        select.selectByIndex(2);
        Thread.sleep(3000);
        logger.info("Selected Option is: "+select.getFirstSelectedOption().getText());
    }
    }

