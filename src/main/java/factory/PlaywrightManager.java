package factory;

import com.microsoft.playwright.Playwright;

public class PlaywrightManager {

    private static ThreadLocal<Playwright> playwright = new ThreadLocal<>();


    private static Playwright initPlaywright() {
        if (playwright.get() == null) {
            playwright.set(Playwright.create());
            return playwright.get();
        } else {
            return playwright.get();
        }
    }

    public static Playwright getPlaywright() {
        return initPlaywright();
    }

    public static void releasePlaywright() {
        if (playwright.get() != null) {
            playwright.get().close();
            playwright.remove();
        }
    }
}
