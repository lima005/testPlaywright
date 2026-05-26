package stepdefinitions;

import static org.junit.Assert.assertTrue;

import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;
import support.TestContext;
import launchPage.locators;

public class LaunchSteps {

    @Given("I open the Grafana demo")
    public void i_open_the_grafana_demo() {
        // Hook already launched the browser and navigated to URL
        // we just assert page exists
        assertTrue(TestContext.page != null);
    }

    @When("I search for \"(.*)\"")
    public void i_search_for(String text) {
        TestContext.gm.fill(TestContext.page, locators.SEARCH_INPUT, text);
    }

    @When("I open the Harry Potter dashboard")
    public void i_open_harry_potter_dashboard() {
        TestContext.gm.click(TestContext.page, locators.DASHBOARD_LINK_HARRY_POTTER);
    }

    @Then("I should see the Hogwarts Staff Characters heading")
    public void i_should_see_heading() {
        String heading = TestContext.gm.getText(TestContext.page, locators.DASHBOARD_HEADING);
        assertTrue(heading != null && heading.contains("Hogwarts Staff Characters"));
    }

}
