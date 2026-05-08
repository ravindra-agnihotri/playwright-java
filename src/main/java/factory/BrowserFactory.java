package factory;

import com.microsoft.playwright.*;
import utils.ConfigParser;

public class BrowserFactory {

    private static ThreadLocal<Browser> browser = new ThreadLocal<>();

    public static Browser getBrowser(String browserName) {

        // ✅ Validate at boundary (correct place)
        if (browserName == null || browserName.isEmpty()) {
            throw new IllegalArgumentException("Browser name cannot be null or empty");
        }

        if (browser.get() != null) {
            return browser.get();
        }

        Playwright playwright = PlaywrightManager.getPlaywright();

        BrowserType browserType;

        switch (browserName.toUpperCase()) {
            case "CHROME":
                browserType = playwright.chromium();
                break;

            case "SAFARI":
                browserType = playwright.webkit();
                break;

            case "FIREFOX":
                browserType = playwright.firefox();
                break;

            default:
                throw new IllegalArgumentException("Invalid browser: " + browserName);
        }

        browser.set(browserType.launch(launchOptions()));

        return browser.get();
    }

    private static BrowserType.LaunchOptions launchOptions() {
        return new BrowserType.LaunchOptions()
                .setSlowMo(Double.parseDouble(ConfigParser.getConfig("SLOW_MO")))
                .setHeadless(Boolean.parseBoolean(ConfigParser.getConfig("HEADLESS")));
    }

    public static void closeBrowser() {
        if (browser.get() != null) {
            browser.get().close();
            browser.remove();
        }
    }
}