package pages;

import ask.ai.SmartPage;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.MouseButton;


import org.testng.Assert;
import org.testng.annotations.Test;

import com.microsoft.playwright.Page;
import org.testng.annotations.Test;

import java.nio.file.Paths;

public class TheInternet extends BaseTest {

   // @Test(priority = 0)
    public void dropdown() {

        Page page = getPage();
        page.navigate("https://the-internet.herokuapp.com/");

        SmartPage smartPage = new SmartPage(page);

        // ✅ Use smart locator instead of hardcoded XPath
        smartPage.click(
                "dropdown_link"
        );
        System.out.println(page.url());
        page.waitForLoadState();

        page.locator("#dropdown").selectOption("Option 1");
    }


    //@Test(priority = 1)
    public void brokenImage() {

        Page page = getPage();

        page.navigate("/broken_images");

        Locator images = page.locator("img");


        String src = images.nth(0).getAttribute("src");

        APIResponse response = page.request().get(src);

        Assert.assertEquals(response.status(), 200, "Broken image: " + src);
        response.dispose(); // important
    }


   // @Test(priority = 2)
    public void contextMenu() {
        Page page = getPage();
        page.navigate("context_menu");
        page.waitForLoadState();

        page.locator("#hot-spot").click(new Locator.ClickOptions().setButton(MouseButton.RIGHT));
        page.onDialog(dialog -> {
            System.out.println(dialog.message());
            dialog.accept();
        });

    }

   // @Test(priority = 3)
    public void drag_and_drop() {
        Page page = getPage();
        page.navigate("drag_and_drop");
        SmartPage smartPage= new SmartPage(page);
        smartPage.click("drag_and_drop");

        page.locator("#column-a").dragTo(page.locator("#column-b"));
    }

    @Test(priority = 4)
    public void upload() {
        Page page = getPage();
        SmartPage smartPage= new SmartPage(page);

        page.navigate("https://the-internet.herokuapp.com/");
        smartPage.click("upload");
        page.pause();
        page.locator("#file-upload").setInputFiles(Paths.get("src/main/resources/config.properties"));
    }


}
