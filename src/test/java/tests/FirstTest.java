package tests;

import org.testng.annotations.Test;

import base.BaseTest;

public class FirstTest extends BaseTest {

	@Test
	public void verifyTitle() {
		page.navigate("https://www.google.com/ncr");

		System.out.println("The Page Title is :" + page.title());
		System.out.println("The Page Title is :" + page.title());

	}
}
