package org_StepDefination;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks
{
    private static ThreadLocal<WebDriver> driver =
            new ThreadLocal<>();


    @Before
    public void setup()
    {
        driver.set(new ChromeDriver());

        getDriver().manage().window().maximize();

        getDriver().manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(10));
    }


    public static WebDriver getDriver()
    {
        return driver.get();
    }


    @After
    public void tearDown()
    {
        getDriver().quit();

        driver.remove();
    }
}