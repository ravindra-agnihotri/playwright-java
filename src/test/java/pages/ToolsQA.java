package pages;

import com.microsoft.playwright.Page;
import org.testng.annotations.Test;
import utils.Utility;

public class ToolsQA extends BaseTest{


    @Test
    public void datePicker(){
Page page= getPage();
        page.navigate("date-picker");
        page.locator("#datePickerMonthYearInput").fill("01/01/1989");
        page.screenshot(Utility.screenshotOption());

    }

    @Test(priority = 1)
    public void select_menu(){
        Page page= getPage();
        page.navigate("select-menu");
        page.locator("#react-select-2-input").click();
        page.getByText("Another root option").click();
        page.pause();
    }
}
