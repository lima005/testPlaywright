package launchPage;

/**
 * Centralized XPath locators for the Grafana demo pages used by tests.
 */
public class locators {
	
	public static final String HOME_BUTTON = "//h1[contains(text(),'Welcome to Grafana Play')]";
	public static final String DASHBOARDS_MENU = "//p[contains(text(),'Dashboards')]";
	public static final String SEARCH_INPUT = "//input[@placeholder='Search for dashboards and folders']";
	public static final String DASHBOARD_LINK_HARRY_POTTER = "//a[@title='Harry Potter Staff Characters']";
	public static final String DASHBOARD_HEADING = "//h2[contains(text(),'Hogwarts Staff Characters')]";
	public static final String PANEL_SECTION = "//section[contains(@data-testid,'Panel header') and contains(.,'Species Distribution')]";
	public static final String TOTAL_STAFF = "//div[@title='Total Staff']//span";

}
