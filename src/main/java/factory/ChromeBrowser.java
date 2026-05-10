package factory;

import com.microsoft.playwright.Browser;

public class ChromeBrowser extends BrowserLaunchOptions implements iBrowser{
    @Override
    public  Browser getBrowser() {
        return PlaywrightManager.getPlaywright().chromium().launch(launchOptions());
    }
}
