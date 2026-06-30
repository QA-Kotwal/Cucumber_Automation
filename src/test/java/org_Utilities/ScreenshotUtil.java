package org_Utilities;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;

public class ScreenshotUtil
{
    public static String capture(WebDriver driver,String name)
    {
        String time =
                new SimpleDateFormat("yyyyMMddHHmmss")
                        .format(new Date());

        String path =
                "Screenshots/" + name + "_" + time + ".png";

        File src =
                ((TakesScreenshot)driver)
                        .getScreenshotAs(OutputType.FILE);

        try
        {
            FileUtils.copyFile(src,new File(path));
        }
        catch(IOException e)
        {
            e.printStackTrace();
        }

        return path;
    }
}