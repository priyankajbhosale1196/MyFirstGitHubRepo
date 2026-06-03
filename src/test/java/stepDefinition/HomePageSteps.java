package stepDefinition;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import pages.HomePage;

public class HomePageSteps {
    HomePage hm;

    @Given("user launches the Herokuapp website")
    public void user_launches_the_website() throws InterruptedException {
        hm = new HomePage();
        hm.openHeroKuApp();
    }

    @And("user handles the dropdown")
    public void handleDropdown() throws InterruptedException {
        hm.selectDropdown();
    }
}
