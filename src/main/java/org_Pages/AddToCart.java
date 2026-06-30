package org_Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AddToCart
{
    WebDriver driver;

    @FindBy(id="add-to-cart-sauce-labs-backpack")
    WebElement backpackBtn;

    @FindBy(className="shopping_cart_badge")
    WebElement cartBadge;

    public AddToCart(WebDriver driver)
    {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void addBackpack()
    {
        backpackBtn.click();
    }

    public String getCartCount()
    {
        return cartBadge.getText();
    }
}