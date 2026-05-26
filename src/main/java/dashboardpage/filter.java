package dashboardpage;

import com.microsoft.playwright.Page;
import genericMethods.generic;
import launchPage.locators;
import dashboardpage.filterLocators;

public class filter {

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
            gm.click(page, filterLocators.TIME_RANGE_DROPDOWN);
            gm.click(page, filterLocators.TIME_RANGE_LABEL);
            gm.click(page, filterLocators.CHARACTER_DROPDOWN);
            gm.fill(page, filterLocators.CHARACTER_DROPDOWN, "Argus Flich");
//            gm.click(page, filterLocators.STAFF_NAME);
            gm.scrollDown(page, filterLocators.UPDATED_STAFF);
            // validate the selection succeeded
            validateCharacterSelection(gm, page);
            
            
            // small pause for visual confirmation
            try { Thread.sleep(1000); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }

        } finally {
            gm.close();
        }
    }


    private static void validateCharacterSelection(generic gm, Page page) {
        boolean visible = gm.isVisible(page, filterLocators.UPDATED_STAFF);
        if (visible) {
            System.out.println("Character selection successful: updated staff is visible.");
        } else {
            System.err.println("Character selection failed: updated staff not visible.");
            throw new AssertionError("Character selection failed: element not visible: " + filterLocators.UPDATED_STAFF);
        }
    }
}

