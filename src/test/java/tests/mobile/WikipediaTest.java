package tests.mobile;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.mobile.ArticleScreen;
import pages.mobile.MainScreen;
import pages.mobile.SearchScreen;
import utils.Config;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;

public class WikipediaTest {
    private AndroidDriver driver;
    private MainScreen mainScreen;

    @BeforeMethod
    public void start() throws MalformedURLException {
        // данные приложения сбрасываются перед каждым тестом
        UiAutomator2Options options = new UiAutomator2Options()
                .setDeviceName(Config.get("device.name"))
                .setApp(new File(Config.get("apk.path")).getAbsolutePath())
                .setAppWaitActivity("org.wikipedia.*")
                .setAutoGrantPermissions(true)
                .setNoReset(false);

        driver = new AndroidDriver(new URL(Config.get("appium.url")), options);
        mainScreen = new MainScreen(driver);
        mainScreen.passOnboarding();
    }

    @AfterMethod(alwaysRun = true)
    public void stop() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void mainScreenTest() {
        Assert.assertTrue(mainScreen.isSearchTabVisible());
    }

    @Test
    public void searchArticleTest() {
        SearchScreen search = mainScreen.openSearch();
        search.type("Appium");
        ArticleScreen article = search.openResult("Appium");
        Assert.assertTrue(article.hasText("Appium"));
    }

    @Test
    public void scrollArticleTest() {
        SearchScreen search = mainScreen.openSearch();
        search.type("Java (programming language)");
        ArticleScreen article = search.openResult("Java (programming language)");
        Assert.assertTrue(article.scrollTo("Syntax"));
    }

    @Test
    public void changeLanguageTest() {
        SearchScreen search = mainScreen.openSearch();
        search.addLanguage("Русский");
        search.selectLanguage("Русский");
        search.type("Москва");
        ArticleScreen article = search.openResult("Москва");
        Assert.assertTrue(article.hasText("Москва"));
    }
}
