package pages;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.MouseButton;
import factory.PageManager;
import factory.PlaywrightManager;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.ConfigParser;

import java.nio.file.Paths;

public class TheInternet extends BaseTest{

    @Test(priority=0)
    public void dropdown(){
Page page=getPage();
page.navigate("/dropdown");
page.waitForLoadState();
var locator=page.locator("#dropdown");
        locator.selectOption("Option 1");
    }

    @Test(priority = 1)
    public void brokenImage() {

        Page page = getPage();

        page.navigate("/broken_images");

        Locator images = page.locator("img");



            String src = images.nth(0).getAttribute("src");

            APIResponse response = page.request().get(src);

            Assert.assertEquals(response.status(), 200, "Broken image: " + src);
        response.dispose(); // important
        }




   @Test(priority = 2)
    public void contextMenu(){
        Page page=getPage();
        page.navigate("context_menu");
        page.waitForLoadState();

        page.locator("#hot-spot").click(new Locator.ClickOptions().setButton(MouseButton.RIGHT));
        page.onDialog(dialog->{
            System.out.println(dialog.message());
            dialog.accept();
        });

    }

    @Test(priority = 3)
    public void drag_and_drop(){
        Page page=getPage();
        page.navigate("drag_and_drop");
        page.locator("#column-a").dragTo(page.locator("#column-b"));
    }

    @Test(priority = 4)
    public void upload(){
        Page page= getPage();
        page.navigate("upload");
        page.locator("#file-upload").setInputFiles(Paths.get("src/main/resources/config.properties"));
    }


}
