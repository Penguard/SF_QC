package pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class HomeScreen extends Screen {
    private static final By SKIP = id("fragment_onboarding_skip_button");
    private static final By EXPLORE = id("nav_tab_explore");
    private static final By SEARCH_BAR = id("search_container");
    private static final By SEARCH_TAB = id("nav_tab_search");
    private static final By HISTORY_TITLE = id("history_empty_title");
    private static final By MORE = id("nav_tab_more");
    private static final By SETTINGS = id("main_drawer_settings_container");

    public HomeScreen(AndroidDriver driver) {
        super(driver);
    }

    public void skipOnboarding() {
        click(SKIP);
        visible(EXPLORE);
    }

    public boolean isExploreSelected() {
        return visible(EXPLORE).isSelected();
    }

    public boolean isSearchAvailable() {
        return visible(SEARCH_BAR).isEnabled();
    }

    public String openHistory() {
        click(SEARCH_TAB);
        return visible(HISTORY_TITLE).getText();
    }

    public SearchScreen openSearch() {
        click(SEARCH_BAR);
        return new SearchScreen(driver);
    }

    public SettingsScreen openSettings() {
        click(MORE);
        click(SETTINGS);
        return new SettingsScreen(driver);
    }
}
