package pages;

import com.microsoft.playwright.Page;

public class LoginPage {

	private Page page;

	// Locators
	private final String usernameInput = "input[name='username']";
	private final String passwordInput = "input[name='password']";
	private final String loginButton = "button[type='submit']";

	// Constructor
	public LoginPage(Page page) {
		this.page = page;
	}

	// Navigate to Login Page
	public void navigate() {
		page.navigate("https://opensource-demo.orangehrmlive.com/");
	}

	// Login Action
	public void login(String username, String password) {
		page.fill(usernameInput, username);
		page.fill(passwordInput, password);
		page.click(loginButton);
	}

}
