package pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MainScreen extends BaseScreen {

    public MainScreen(AndroidDriver driver) {
        super(driver);
    }

    // 3 экрана приветствия
    public void passOnboarding() {
        for (int i = 0; i < 3; i++) {
            click(text("Forward"));
        }
    }

    public boolean isSearchTabVisible() {
        return visible(text("Search")).isDisplayed();
    }

    public SearchScreen openSearch() {
        click(text("Search"));
        closeWidgetPrompt();
        click(id("search_container"));
        return new SearchScreen(driver);
    }

    // окно с предложением виджета появляется не всегда
    private void closeWidgetPrompt() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(4))
                    .until(ExpectedConditions.visibilityOfElementLocated(text("A Faster way to Search")));
            driver.navigate().back();
        } catch (TimeoutException ignored) {
        }
    }
}
