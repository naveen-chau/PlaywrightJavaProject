package pages;

import com.microsoft.playwright.Page;

public class HomePage {

	// getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Sign Out"))
	protected final String signout = "Sign Out";
	protected Page page;

	public HomePage(Page page) {
		this.page = page;
	}

	public void signoutbuttonvisible() {
		//page.locator(signout).isVisible();
		 boolean sign = page.getByText(signout).isVisible();
		 
		 System.out.println("Is the signout button visible true or false"+ sign);

	}
}
