package test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

import org.testng.annotations.Test;
import org.xml.sax.Locator;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.*;

import base.BaseTest;

public class LoginTest extends BaseTest {
	@Test
	public void CheckLoginandAddtoCart() {

		page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("email@example.com"))
				.fill("MarcusRivera7829@gmail.com");
		page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("enter your passsword"))
				.fill("Secure@7829");
		page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Login")).click();
		assertThat(page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Sign Out"))).isVisible();
		page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(" Add To Cart")).first().click();
		page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(" Add To Cart")).nth(1).click();
		page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(" Add To Cart")).nth(2).click();
		page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("   Cart")).click();

		page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Checkout❯")).click();
	}
}
