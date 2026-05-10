/*
package core;

import ai.SmartLocatorService;
import cache.LocatorCache;
import com.microsoft.playwright.Page;

public class SmartPage {

    private final Page page;

    public SmartPage(Page page) {
        this.page = page;
    }

    public void click(String key, String description) {

        String locator = SmartLocatorService.getLocator(page, key, description);

        try {
            page.locator(locator).click();
        } catch (Exception e) {

            // ❌ locator failed → auto-heal
            LocatorCache.markFailure(key);

            String newLocator = SmartLocatorService.getLocator(page, key, description);

            page.locator(newLocator).click();
        }
    }

    public void fill(String key, String description, String value) {

        String locator = SmartLocatorService.getLocator(page, key, description);

        page.locator(locator).fill(value);
    }
}*/
