package pages;

import com.microsoft.playwright.Page;

public class LoginPage {

	protected final String UsernameTextbox = "input[id ='userEmail']";
	protected final String PasswordTextbox = "input[id = 'userPassword']";
	protected final String loginbutton = "input[type = 'submit']";
	protected Page page;

	public LoginPage(Page page) {
		this.page = page;
	}

	public void addUsername(String username) {
		page.fill(UsernameTextbox, username);
	}

	public void addPassword(String password) {
		page.fill(PasswordTextbox, password);
	}

	public void clickLoginbutton() {
		page.click(loginbutton);
	}

}
