package org.pojo;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.reuse.Base;

public class Login extends Base{
	public Login() {
		PageFactory.initElements(driver, this);
	}
	@FindBy(id="loginForm_login_id")
	private WebElement userName;
	
	@FindBy(id="loginForm_password")
	private WebElement userPass;
	
	@FindBy(xpath = "//span[text()='Log In']")
	private WebElement LogButton;

	public WebElement getUserName() {
		return userName;
	}

	public WebElement getUserPass() {
		return userPass;
	}

	public WebElement getLogButton() {
		return LogButton;
	}
	

}
