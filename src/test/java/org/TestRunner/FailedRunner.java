package org.TestRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "@./target/failedScenarios.txt",
        glue = "org_StepDefination",
        plugin =
        {
            "pretty",
            "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
            "rerun:target/failedScenarios.txt"
        },
        monochrome = true
)
public class FailedRunner extends AbstractTestNGCucumberTests
{
}