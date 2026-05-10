package utils;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.ScreenshotType;

import java.nio.file.Paths;

public class Utility {

    public static Page.ScreenshotOptions screenshotOption(){
        Page.ScreenshotOptions screenshotOptions= new Page.ScreenshotOptions();
        screenshotOptions.setFullPage(true);
        screenshotOptions.setType(ScreenshotType.JPEG);
        screenshotOptions.setPath(Paths.get("src/test/resources/screenshots/scr.jpeg"));
        return screenshotOptions;
    }
}
