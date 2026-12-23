package pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

import static org.openqa.selenium.support.ui.ExpectedConditions.invisibilityOfElementLocated;

public class SearchScreen extends Screen {
    private static final By QUERY = id("search_src_text");
    private static final By CLEAR = id("search_close_btn");
    private static final By RECENT = id("recent_searches_container");

    SearchScreen(AndroidDriver driver) {
        super(driver);
    }

    public void enterQuery(String text) {
        visible(QUERY).sendKeys(text);
        wait.until(invisibilityOfElementLocated(RECENT));
    }

    public String query() {
        return visible(QUERY).getText();
    }

    public void clearQuery() {
        click(CLEAR);
        wait.until(invisibilityOfElementLocated(CLEAR));
    }

    public boolean isRecentSearchPanelVisible() {
        return visible(RECENT).isDisplayed();
    }
}
