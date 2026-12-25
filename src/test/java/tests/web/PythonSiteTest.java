package tests.web;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.web.MainPage;
import pages.web.SearchPage;
import utils.Config;

import java.util.List;

public class PythonSiteTest {
    private WebDriver driver;
    private MainPage mainPage;

    @BeforeClass
    public void setupDriver() {
        WebDriverManager.chromedriver().setup();
    }

    @BeforeMethod
    public void openSite() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--window-size=1400,900");
        if (Boolean.parseBoolean(Config.get("headless"))) {
            options.addArguments("--headless=new");
        }
        driver = new ChromeDriver(options);
        mainPage = new MainPage(driver);
        mainPage.open(Config.get("web.url"));
    }

    @AfterMethod(alwaysRun = true)
    public void close() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void mainPageElementsTest() {
        Assert.assertTrue(mainPage.isLogoVisible());
        Assert.assertTrue(mainPage.isSearchVisible());
        Assert.assertTrue(mainPage.isFooterVisible());
    }

    @DataProvider
    public Object[][] menu() {
        return new Object[][]{
                {"about", "/about/", "About Python"},
                {"downloads", "/downloads/", "Download Python"},
                {"documentation", "/doc/", "Documentation"}
        };
    }

    @Test(dataProvider = "menu")
    public void menuTest(String id, String path, String title) {
        mainPage.openMenu(id);
        mainPage.waitTitle(title);
        Assert.assertTrue(driver.getCurrentUrl().contains(path));
    }

    @DataProvider
    public Object[][] queries() {
        return new Object[][]{{"decorator"}, {"asyncio"}};
    }

    @Test(dataProvider = "queries")
    public void searchTest(String query) {
        List<String> results = mainPage.search(query).getResults();
        Assert.assertFalse(results.isEmpty(), "Нет результатов");
    }

    @Test
    public void emptySearchTest() {
        SearchPage page = mainPage.search("qwzxqwzx123");
        Assert.assertTrue(page.getResultsText().contains("No results found"));
    }
}
