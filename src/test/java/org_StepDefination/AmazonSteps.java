package org_StepDefination;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.cucumber.java.en.*;
import org_Pages.AmazonPage;

public class AmazonSteps {
	WebDriver driver;
	AmazonPage amazon;

	@Given("user is on login page")
	public void user_is_on_login_page()
	{
	    driver = Hooks.getDriver();

	    driver.get("https://www.amazon.in/");

	    amazon = new AmazonPage(driver);

	    amazon.clickSignInLink();
	}

	@When("user enters username as {string}")
	public void enter_username(String username) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("ap_email_login")));

		amazon.enterEmail(username);
	}

	@When("user click on continue button")
	public void click_continue() {
		amazon.clickContinue();
	}

	@When("user enters password as {string}")
	public void enter_password(String password) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("ap_password")));

		amazon.enterPassword(password);
	}

	@When("user clicks on signin button")
	public void click_signin() {
		amazon.clickSignInButton();
	}

	@When("user enters {string} on search box")
	public void search_product(String product) {
		amazon.searchProduct(product);
	}

	@When("user click submit button")
	public void click_submit_button() {
		amazon.clickSearch();
	}

	@Then("user should navigated to product page {string}")
	public void verify_product_page(String product) {
		Assert.assertTrue(driver.getTitle().toLowerCase().contains(product.toLowerCase()));
	}
}