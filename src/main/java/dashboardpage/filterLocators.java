package dashboardpage;

public class filterLocators {

		public static final String DASHBOARD_HEADING = "//h2[contains(text(),'Hogwarts Staff Characters')]";
		public static final String PANEL_SECTION = "//section[contains(@data-testid,'Panel header') and contains(.,'Species Distribution')]";
		public static final String TIME_RANGE_DROPDOWN = "//button[@data-testid='data-testid TimePicker Open Button']";
		public static final String TIME_RANGE_LABEL = "//label[normalize-space()='Last 1 hour']";
		public static final String CHARACTER_DROPDOWN = "//input[contains(@data-testid,'data-testid Dashboard template variables Variable Value DropDown value link text')]";
		public static final String STAFF_NAME = "//div[contains(text(),'Argus Flich')]";
		public static final String UPDATED_STAFF  = "//h2[@title='Argus Filch']";

}

