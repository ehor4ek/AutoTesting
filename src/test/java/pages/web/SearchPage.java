package pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;
import java.util.stream.Collectors;

public class SearchPage extends BasePage {
    private final By results = By.cssSelector("ul.list-recent-events li h3 a");
    private final By resultsBlock = By.cssSelector("ul.list-recent-events");

    public SearchPage(WebDriver driver) {
        super(driver);
    }

    public List<String> getResults() {
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(results))
                .stream().map(WebElement::getText).collect(Collectors.toList());
    }

    public String getResultsText() {
        return visible(resultsBlock).getText();
    }
}
