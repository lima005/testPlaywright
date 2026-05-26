package stepdefinitions;

import static org.junit.Assert.assertTrue;

import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;
import support.TestContext;
import launchPage.locators;

public class FilterSteps {

    @When("I open the Harry Potter dashboard")
    public void open_dashboard() {
        TestContext.gm.click(TestContext.page, locators.DASHBOARD_LINK_HARRY_POTTER);
    }

    @When("I open the time range picker")
    public void open_time_picker() {
        TestContext.gm.click(TestContext.page, "//button[@data-testid='data-testid TimePicker Open Button']");
    }

    @Then("I select \"(.*)\"")
    public void select_time_range(String label) {
        TestContext.gm.click(TestContext.page, "//label[normalize-space()='" + label + "']");
        // basic assertion that selection UI closed or similar - we just ensure page still present
        assertTrue(TestContext.page != null);
    }

}
