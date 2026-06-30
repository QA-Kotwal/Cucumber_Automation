package org_StepDefination;


import org.testng.Assert;
import org.openqa.selenium.WebDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org_Pages.LoginPage;

public class LoginPages 
{
	WebDriver driver;
	LoginPage login;

	

	@Given("User is on login page")
	public void user_is_on_login_page()
	{
		driver = Hooks.getDriver();
	    login = new LoginPage(driver);

	    driver.get("https://www.saucedemo.com/");
	}

	@When("User enters username {string}")
	public void user_enters_username(String username)
	{
	    login.enterUsername(username);
	}

	@When("User enters password {string}")
	public void user_enters_password(String password)
	{
	    login.enterPassword(password);
	}

	@When("User clicks on login button")
	public void user_clicks_login_button()
	{
	    login.clickLogin();
	}

	@Then("User should navigate to Products page")
	public void user_should_navigate_products_page()
	{
	    Assert.assertEquals(login.getTitle(),"Products");
	}
	
	@Then("Error message should be displayed")
	public void error_message_should_be_displayed()
	{
	    String actual = login.getErrorMessage();

	    Assert.assertTrue(actual.contains("Epic sadface"));
	}
	   
	
}
