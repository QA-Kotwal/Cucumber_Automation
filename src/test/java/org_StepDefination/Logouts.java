package org_StepDefination;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org_Pages.LoginPage;
import org_Pages.Logout;

public class Logouts 
{
	WebDriver driver;
	Logout lgt;
	LoginPage login;

	@When("User clicks on menu button")
	public void click_menu()
	{
		driver = Hooks.getDriver();

	    lgt = new Logout(driver);

	    lgt.clickMenu();
	}

	@When("User clicks on Logout")
	public void click_logout() throws InterruptedException
	{
	    Thread.sleep(2000);
	    lgt.clickLogout();
	}

	@Then("User should navigate to Login page")
	public void verify_login_page()
	{
	    Assert.assertTrue(driver.getCurrentUrl()
	            .contains("saucedemo.com"));
	}
	
	
}
