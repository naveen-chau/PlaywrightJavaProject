package test;

import org.testng.annotations.Test;

import base.BaseTest;

public class FirstTest extends BaseTest {

	@Test
	public void verifyTitle() {

		page.navigate("https://google.com");

		System.out.println("The page title is :" + page.title());

	}

}
