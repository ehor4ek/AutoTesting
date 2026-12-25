package pages.mobile;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class SearchScreen extends BaseScreen {
    private final By input = id("search_src_text");

    public SearchScreen(AndroidDriver driver) {
        super(driver);
    }

    public void type(String query) {
        visible(input).clear();
        visible(input).sendKeys(query);
    }

    public ArticleScreen openResult(String title) {
        click(AppiumBy.xpath("//android.widget.TextView[@text='" + title + "']"));
        return new ArticleScreen(driver);
    }

    public void addLanguage(String name) {
        click(id("search_lang_button"));
        click(text("Add language"));
        visible(AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector().scrollable(true))"
                        + ".scrollIntoView(new UiSelector().text(\"" + name + "\"))")).click();
        visible(text("Add language"));
        driver.navigate().back();
    }

    public void selectLanguage(String name) {
        click(text(name));
    }
}
