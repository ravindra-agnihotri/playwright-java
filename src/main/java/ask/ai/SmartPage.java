package ask.ai;

import ask.ai.LocatorManager;
import com.microsoft.playwright.Page;

public class SmartPage {

    private final Page page;

    public SmartPage(Page page) {
        this.page = page;
    }

    public void click(String key) {

        String locator = LocatorManager.resolve(page, key);

        page.locator(locator).first().click();
    }

    public void fill(String key, String value) {

        String locator = LocatorManager.resolve(page, key);

        page.locator(locator).first().fill(value);
    }
}