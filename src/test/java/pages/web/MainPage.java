package pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MainPage extends BasePage {
    private final By logo = By.cssSelector("img.python-logo");
    private final By searchField = By.id("id-search-field");
    private final By searchButton = By.id("submit");
    private final By footer = By.id("site-map");

    public MainPage(WebDriver driver) {
        super(driver);
    }

    public void open(String url) {
        driver.get(url);
    }

    public void openMenu(String id) {
        click(By.cssSelector("#" + id + " > a"));
    }

    public SearchPage search(String text) {
        visible(searchField).sendKeys(text);
        click(searchButton);
        return new SearchPage(driver);
    }

    public boolean isLogoVisible() {
        return visible(logo).isDisplayed();
    }

    public boolean isSearchVisible() {
        return visible(searchField).isDisplayed();
    }

    public boolean isFooterVisible() {
        return visible(footer).isDisplayed();
    }

    public void waitTitle(String part) {
        wait.until(d -> d.getTitle().contains(part));
    }
}
