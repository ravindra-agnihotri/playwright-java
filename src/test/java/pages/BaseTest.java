package pages;

import com.microsoft.playwright.Page;
import factory.BrowserFactory;
import factory.ContextFactory;
import factory.PageManager;
import factory.PlaywrightManager;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.asserts.SoftAssert;
import utils.ConfigParser;

public class BaseTest {

    private ThreadLocal<Page> page = new ThreadLocal<>();
    private ThreadLocal<SoftAssert> softAssert = new ThreadLocal<>();

    protected Page getPage() {
        return page.get();   // ✅ only return
    }

    protected SoftAssert getSoftAssert() {
        return softAssert.get();   // ✅ only return
    }

    @BeforeMethod
    @Parameters("baseURL")
    public void setUp(String baseURL) {

        // ✅ initialize once
        softAssert.set(new SoftAssert());

        String browser = ConfigParser.getConfig("BROWSER");
       // String baseUrl = ConfigParser.getConfig("URL");

        page.set(PageManager.getOrCreatePage(browser, baseURL));

        System.out.println("Setup done for thread: " + Thread.currentThread().getId());
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        try {
            softAssert.get().assertAll();
        } finally {
            PageManager.closePage();
            ContextFactory.closeContext();
            BrowserFactory.closeBrowser();

            page.remove();
            softAssert.remove();

            System.out.println("Teardown done for thread: " + Thread.currentThread().getId());
        }
    }

    @AfterSuite
    public void afterSuite() {
        PlaywrightManager.releasePlaywright();
    }
}