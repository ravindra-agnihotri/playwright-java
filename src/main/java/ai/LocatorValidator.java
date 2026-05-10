package ai;

import com.microsoft.playwright.Page;

public class LocatorValidator {

    public static boolean isValid(Page page, String locator) {
        try {
            return page.locator(locator).count() > 0;
        } catch (Exception e) {
            return false;
        }
    }
}