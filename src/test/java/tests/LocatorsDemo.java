package tests;

import org.testng.annotations.Test;

import base.BaseTest;

public class LocatorsDemo extends BaseTest {

	@Test
	public void testAllLocators() {

		page.navigate("https://trytestingthis.netlify.app/");
		
		//id attribute
		page.locator("#fname").fill("ABC");
		
		//name attribute
		page.locator("input[name='lname']").fill("xyz");
		
		//radio button
		page.locator("input[value='male']").check();
		page.locator("input[type='radio']").nth(1).check();
		
		//dropdown
		page.locator("select#option").selectOption("Option 3");
		
		//checkbox
		page.locator("input[type='checkbox'][value='Option 2']").check();
		page.locator("input[type='checkbox'][value='Option 3']").check();
		page.getByLabel(" Option 1").check();
		
		
		//date using xpath
		page.locator("//input[@type='date']").fill("2025-05-11");
		
		page.pause();
	}
}
