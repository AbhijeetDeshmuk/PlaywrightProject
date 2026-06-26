package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.HomePage;
import pages.LoginPage;

public class LoginTest2 extends BaseTest {

	@Test
	public void loginSuccessTest() {

		test.info("Login Page");
		LoginPage loginPage = new LoginPage(page);
		HomePage homePage = new HomePage(page);

		test.info("Navigate to login Page");
		loginPage.navigate();
		loginPage.login("Admin", "admin123");

		String heading = homePage.getHeadingText();

		Assert.assertEquals(heading.trim(), "Dashboard", "Login failed or wrong page loaded");
	}

}
