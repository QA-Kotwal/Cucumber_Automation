package org_Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	WebDriver driver;

	@FindBy(id = "user-name")
	WebElement username;

	@FindBy(id = "password")
	WebElement password;

	@FindBy(id = "login-button")
	WebElement loginBtn;

	@FindBy(className = "title")
	WebElement productTitle;

	@FindBy(xpath = "//h3[@data-test='error']")
	WebElement errorMsg;

	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void enterUsername(String user) {
		username.sendKeys(user);
	}

	public void enterPassword(String pass) {
		password.sendKeys(pass);
	}

	public String getErrorMessage() {
		return errorMsg.getText();
	}

	public void clickLogin() {
		loginBtn.click();
	}

	public String getTitle() {
		return productTitle.getText();
	}
}
