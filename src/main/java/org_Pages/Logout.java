package org_Pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Logout
{
    WebDriver driver;

    public Logout(WebDriver driver)
    {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(id="react-burger-menu-btn")
    WebElement menuBtn;

    @FindBy(id="logout_sidebar_link")
    WebElement logoutBtn;

    public void clickMenu()
    {
        menuBtn.click();
    }

    public void clickLogout()
    {
    	WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.elementToBeClickable(logoutBtn));

        logoutBtn.click();
    }
}