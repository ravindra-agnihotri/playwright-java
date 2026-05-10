package ai;

import cache.CacheEntry;
import cache.LocatorCache;
import com.microsoft.playwright.Page;

public class SmartLocatorService {

    public static String getLocator(Page page, String key, String description) {

        CacheEntry entry = LocatorCache.get(key);

        // ✅ 1. Try cache
        if (entry != null && entry.isValid()) {

            String locator = entry.getLocator();

            if (LocatorValidator.isValid(page, locator)) {
                return locator;
            } else {
                LocatorCache.markFailure(key);
            }
        }

        // 🤖 2. Fallback to AI
        String newLocator = AILocatorService.generateLocator(description);

        LocatorCache.put(key, newLocator);

        return newLocator;
    }
}