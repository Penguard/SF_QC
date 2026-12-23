package pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import static org.openqa.selenium.support.ui.ExpectedConditions.elementToBeClickable;

public class DynamicControlsPage extends WebPage {
    private static final By INPUT = By.cssSelector("#input-example input");
    private static final By TOGGLE = By.cssSelector("#input-example button");

    DynamicControlsPage(WebDriver driver) {
        super(driver);
    }

    public boolean isInputEnabled() {
        return visible(INPUT).isEnabled();
    }

    public void enableAndType(String text) {
        click(TOGGLE);
        wait.until(elementToBeClickable(INPUT)).sendKeys(text);
    }

    public void disableInput() {
        click(TOGGLE);
        wait.until(d -> !d.findElement(INPUT).isEnabled());
    }

    public String value() {
        return visible(INPUT).getDomProperty("value");
    }
}
