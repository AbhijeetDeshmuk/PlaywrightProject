package pages;

import com.microsoft.playwright.Page;

public class HomePage {

	private final Page page;

	// Locator
	private final String dashboardText = "h6.oxd-text--h6";

	// Constructor
	public HomePage(Page page) {
		this.page = page;
	}

	// Get Dashboard Heading Text
	public String getHeadingText() {
		return page.textContent(dashboardText);
	}

}
