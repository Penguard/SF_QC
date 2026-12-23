package pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class SettingsScreen extends Screen {
    // У всех переключателей один ID, поэтому ищем его в строке нужной настройки.
    private static final By LINK_PREVIEWS = By.xpath(
            "//*[@text='Show link previews']/../..//*[@resource-id='org.wikipedia:id/switchWidget']");

    SettingsScreen(AndroidDriver driver) {
        super(driver);
    }

    public boolean linkPreviewsEnabled() {
        return Boolean.parseBoolean(visible(LINK_PREVIEWS).getDomAttribute("checked"));
    }

    public void disableLinkPreviews() {
        click(LINK_PREVIEWS);
        wait.until(d -> "false".equals(d.findElement(LINK_PREVIEWS).getDomAttribute("checked")));
    }

    public void goBack() {
        driver.navigate().back();
    }
}
