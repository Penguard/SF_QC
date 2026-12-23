package tests.mobile;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.mobile.HomeScreen;
import pages.mobile.SearchScreen;
import pages.mobile.SettingsScreen;

import java.net.MalformedURLException;
import java.net.URI;
import java.time.Duration;
import java.util.Map;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

@Test(groups = "mobile")
public class WikipediaTest {
    private static final String APP = "org.wikipedia";
    private static final String ACTIVITY = ".main.MainActivity";
    private AndroidDriver driver;
    private HomeScreen home;

    @BeforeClass
    public void startWikipedia() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options()
                .setUdid(System.getProperty("udid", "emulator-5554"))
                .setAppPackage(APP)
                .setAppActivity(ACTIVITY)
                .setAppWaitActivity("org.wikipedia.*")
                .setNoReset(false)
                .setAdbExecTimeout(Duration.ofSeconds(90))
                .setAppWaitDuration(Duration.ofSeconds(90))
                .setUiautomator2ServerLaunchTimeout(Duration.ofSeconds(90));

        URI server = URI.create(System.getProperty("appium.url", "http://127.0.0.1:4723"));
        driver = new AndroidDriver(server.toURL(), options);
        home = new HomeScreen(driver);
        home.skipOnboarding();
    }

    @BeforeMethod
    public void openHome() {
        // NEW_TASK | CLEAR_TASK открывают главный экран без предыдущих окон.
        driver.executeScript("mobile: startActivity", Map.of(
                "component", APP + "/" + ACTIVITY,
                "flags", "0x10008000",
                "wait", true));
    }

    @AfterClass(alwaysRun = true)
    public void closeWikipedia() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void exploreShowsSearchBar() {
        assertTrue(home.isExploreSelected(), "Вкладка Explore не выбрана");
        assertTrue(home.isSearchAvailable(), "Строка поиска недоступна");
    }

    @Test
    public void historyIsEmptyOnFirstLaunch() {
        assertEquals(home.openHistory(), "No recently viewed articles");
    }

    @Test
    public void clearSearchRestoresRecentPanel() {
        SearchScreen search = home.openSearch();
        String initialText = search.query();
        search.enterQuery("Java");
        assertEquals(search.query(), "Java");
        search.clearQuery();
        assertTrue(search.isRecentSearchPanelVisible(), "Панель поиска не восстановилась");
        assertEquals(search.query(), initialText, "Запрос остался в строке поиска");
    }

    @Test
    public void linkPreviewsStayDisabledAfterReopeningSettings() {
        SettingsScreen settings = home.openSettings();
        assertTrue(settings.linkPreviewsEnabled(), "Предпросмотр должен быть включён");
        settings.disableLinkPreviews();
        settings.goBack();
        assertFalse(home.openSettings().linkPreviewsEnabled(), "Настройка не сохранилась");
    }
}
