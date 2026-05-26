package testsuite;

/**
 * Simple runner that executes both launch and filter flows sequentially in the same JVM.
 * It calls the existing main methods of the two classes so no code duplication is needed.
 */
public class RunBoth {

    public static void main(String[] args) {
        System.out.println("---- Starting launchBrowser test ----");
        try {
            launchPage.launchBrowser.main(new String[0]);
            System.out.println("---- launchBrowser finished ----\n");
        } catch (Throwable t) {
            System.err.println("launchBrowser failed: " + t.getMessage());
            t.printStackTrace();
        }

        System.out.println("---- Starting filter test ----");
        try {
            dashboardpage.filter.main(new String[0]);
            System.out.println("---- filter finished ----\n");
        } catch (Throwable t) {
            System.err.println("filter failed: " + t.getMessage());
            t.printStackTrace();
        }

        System.out.println("---- Test suite finished ----");
    }

}
