package org_Pages;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AmazonPage {
	WebDriver driver;

	public AmazonPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "nav-link-accountList")
	WebElement signInLink;

	@FindBy(id = "ap_email_login")
	WebElement email;

	@FindBy(id = "continue")
	WebElement continueBtn;

	@FindBy(id = "ap_password")
	WebElement password;

	@FindBy(id = "signInSubmit")
	WebElement signInBtn;

	@FindBy(id = "twotabsearchtextbox")
	WebElement searchBox;

	public void clickSignInLink() {
		signInLink.click();
	}

	public void enterEmail(String mail) {
		email.clear();
		email.sendKeys(mail);
	}

	public void clickContinue() {
		continueBtn.click();
	}

	public void enterPassword(String pass) {
		password.sendKeys(pass);
	}

	public void clickSignInButton() {
		signInBtn.click();
	}

	public void searchProduct(String product) {
		searchBox.clear();
		searchBox.sendKeys(product);
	}

	public void clickSearch() {
		searchBox.sendKeys(Keys.ENTER);
	}
}