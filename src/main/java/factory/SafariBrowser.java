package factory;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;

public class SafariBrowser extends BrowserLaunchOptions implements iBrowser {
    @Override
    public Browser getBrowser() {
        return PlaywrightManager.getPlaywright().webkit().launch(launchOptions());
    }
}
