package org_Utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager
{
    public static ExtentReports getReport()
    {
        ExtentSparkReporter spark =
                new ExtentSparkReporter("target/ExtentReport.html");

        spark.config().setReportName("Sauce Demo Automation Report");
        spark.config().setDocumentTitle("Test Execution Report");

        ExtentReports extent = new ExtentReports();
        extent.attachReporter(spark);

        return extent;
    }
}