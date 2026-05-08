package factory;

import com.microsoft.playwright.*;

public class ContextFactory {

    private static ThreadLocal<BrowserContext> context = new ThreadLocal<>();

    public static BrowserContext getOrCreateContext(String browserName, String baseUrl) {

        if (context.get() != null) {
            return context.get();
        }

        Browser browser = BrowserFactory.getBrowser(browserName);

        if (browser == null) {
            throw new IllegalStateException("Browser is not initialized");
        }

        BrowserContext ctx = browser.newContext(
                new Browser.NewContextOptions()
                        .setViewportSize(1920, 1080)
                        .setBaseURL(baseUrl)
        );

        ctx.setDefaultTimeout(10000);
        ctx.setDefaultNavigationTimeout(30000);

        context.set(ctx);

        System.out.println("Context created for thread: " + Thread.currentThread().getId());

        return ctx;
    }

    public static void closeContext() {
        if (context.get() != null) {
            context.get().close();
            context.remove();

            System.out.println("Context closed for thread: " + Thread.currentThread().getId());
        }
    }

}