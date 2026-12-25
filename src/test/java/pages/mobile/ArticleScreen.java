package pages.mobile;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;

import java.util.Map;

public class ArticleScreen extends BaseScreen {

    public ArticleScreen(AndroidDriver driver) {
        super(driver);
    }

    // заголовок находится внутри WebView
    private By inArticle(String value) {
        return AppiumBy.xpath("//android.webkit.WebView//*[@text='" + value
                + "' or @content-desc='" + value + "']");
    }

    public boolean hasText(String value) {
        return visible(inArticle(value)).isDisplayed();
    }

    public boolean scrollTo(String value) {
        visible(AppiumBy.className("android.webkit.WebView"));
        Dimension size = driver.manage().window().getSize();
        for (int i = 0; i < 15; i++) {
            if (!driver.findElements(inArticle(value)).isEmpty()) {
                return driver.findElement(inArticle(value)).isDisplayed();
            }
            driver.executeScript("mobile: swipeGesture", Map.of(
                    "left", size.width / 4, "top", size.height / 3,
                    "width", size.width / 2, "height", size.height / 3,
                    "direction", "up", "percent", 0.8));
        }
        return false;
    }
}
