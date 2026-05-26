package stepdefinitions;

import cucumber.api.java.After;
import cucumber.api.java.Before;
import support.TestContext;

import genericMethods.generic;

public class Hooks {

    @Before
    public void beforeScenario() {
        TestContext.gm = new generic();
        TestContext.gm.launch("https://play.grafana.com/", true);
        TestContext.page = TestContext.gm.getPage();
    }

    @After
    public void afterScenario() {
        if (TestContext.gm != null) TestContext.gm.close();
    }
}
