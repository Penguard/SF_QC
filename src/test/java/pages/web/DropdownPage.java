package pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class DropdownPage extends WebPage {
    private static final By DROPDOWN = By.id("dropdown");

    DropdownPage(WebDriver driver) {
        super(driver);
    }

    public void select(String value) {
        new Select(visible(DROPDOWN)).selectByValue(value);
    }

    public String selectedText() {
        return new Select(visible(DROPDOWN)).getFirstSelectedOption().getText();
    }
}
