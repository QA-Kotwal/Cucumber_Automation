package org_StepDefination;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org_Pages.AddToCart;
import org_Pages.LoginPage;


public class AddToCarts {
	
	WebDriver driver;
	LoginPage login;
	AddToCart adc;

	
	
	@Given("User is logged in")
	public void user_is_logged_in()
	{
		driver = Hooks.getDriver();

	    login = new LoginPage(driver);
	    adc = new AddToCart(driver);

	    driver.get("https://www.saucedemo.com/");

	    login.enterUsername("standard_user");
	    login.enterPassword("secret_sauce");
	    login.clickLogin();
	}

	@When("User clicks on Add to Cart button for Sauce Labs Backpack")
	public void add_backpack()
	{
	    adc.addBackpack();
	}

	@Then("Cart count should become 1")
	public void verify_cart_count()
	{
	    Assert.assertEquals(adc.getCartCount(),"1");
	}
	
	

}
