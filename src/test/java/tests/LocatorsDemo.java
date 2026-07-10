package tests;

import org.testng.annotations.Test;

import base.BaseTest;

public class LocatorsDemo extends BaseTest {

	@Test
	public void testAllLocators() {

		page.navigate("https://trytestingthis.netlify.app/");
		page.locator("#fname").fill("ABC");
		page.locator("input[name='lname']").fill("xyz");
		page.locator("input[value='male']").check();
		page.locator("input[type='radio']").nth(1).check();
		page.pause();
	}
}
