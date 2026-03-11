package test;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.HomePage;
import pages.LoginPage;

public class LoginTest2 extends BaseTest {
	@Test
	public void LoginTest1() {

		page.navigate("https://rahulshettyacademy.com/client");
		LoginPage loginpage = new LoginPage(page);
		loginpage.addUsername("MarcusRivera7829@gmail.com");
		loginpage.addPassword("Secure@7829");
		loginpage.clickLoginbutton();

		HomePage homepage = new HomePage(page);
		homepage.signoutbuttonvisible();
	}
}