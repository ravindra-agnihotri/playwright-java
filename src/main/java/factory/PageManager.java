package factory;

import com.microsoft.playwright.Page;

public class PageManager {

    private static ThreadLocal<Page> page = new ThreadLocal<>();

    /**
     * Returns existing page or creates a new one per thread
     */
    public static Page getOrCreatePage(String browserName,String baseURL) {

        if (page.get() != null) {
            return page.get();
        }

        // Get context from ContextFactory
        var context = ContextFactory.getOrCreateContext(browserName,baseURL);

        Page newPage = context.newPage();

        page.set(newPage);

        System.out.println("Page created for thread: " + Thread.currentThread().getId());

        return page.get();
    }

    /**
     * Closes page safely
     */
    public static void closePage() {
        if (page.get() != null) {
            page.get().close();
            page.remove();

            System.out.println("Page closed for thread: " + Thread.currentThread().getId());
        }
    }
}