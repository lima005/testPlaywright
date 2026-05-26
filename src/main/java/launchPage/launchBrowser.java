package launchPage;

import com.microsoft.playwright.Page;
import genericMethods.generic;

public class launchBrowser {

    public static void main(String[] args) {
        generic gm = new generic();
        try {
            gm.launch("https://play.grafana.com/", false);
            Page page = gm.getPage();

//            gm.click(page, locators.HOME_BUTTON);
//            gm.isVisible(page, locators.HOME_BUTTON);
            gm.click(page, locators.DASHBOARDS_MENU);
            gm.click(page, locators.DASHBOARDS_MENU);
            gm.fill(page, locators.SEARCH_INPUT, "Harry Potter");
            gm.click(page, locators.DASHBOARD_LINK_HARRY_POTTER);

            String heading = gm.getText(page, locators.DASHBOARD_HEADING);
            System.out.println("Dashboard heading: " + heading);
            
            String characterCount = gm.getText(page, locators.TOTAL_STAFF);
            
            System.out.println("Total staff characters: " + characterCount);

            // small pause so the user can see final state when running locally
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

        } finally {
            gm.close();
        }
    }

}