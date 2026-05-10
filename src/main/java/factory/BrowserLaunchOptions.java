package factory;

import com.microsoft.playwright.BrowserType;
import utils.ConfigParser;

public class BrowserLaunchOptions {
    protected static BrowserType.LaunchOptions launchOptions() {
        return new BrowserType.LaunchOptions()
                .setSlowMo(Double.parseDouble(ConfigParser.getConfig("SLOW_MO")))
                .setHeadless(Boolean.parseBoolean(ConfigParser.getConfig("HEADLESS")));
    }
}
