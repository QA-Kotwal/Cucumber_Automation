package org.TestRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

@CucumberOptions(
        features = "src/test/resources/Feature/AmazonSearch.feature",
        glue = "org_StepDefination",
        plugin =
        {
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
                "html:target/CucumberReport.html",
                "rerun:target/failedScenarios.txt"
        },
        monochrome = true
)

public class Runner extends AbstractTestNGCucumberTests
{

    
    @DataProvider(parallel = true)
    public Object[][] scenarios()
    {
        return super.scenarios();
    }

}