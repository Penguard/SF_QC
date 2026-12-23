package pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends WebPage {
    private static final By ELEMENTS = By.linkText("Add/Remove Elements");
    private static final By DROPDOWN = By.linkText("Dropdown");
    private static final By CONTROLS = By.linkText("Dynamic Controls");
    private static final By ALERTS = By.linkText("JavaScript Alerts");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get("https://the-internet.herokuapp.com/");
    }

    public ElementsPage openElements() {
        click(ELEMENTS);
        return new ElementsPage(driver);
    }

    public DropdownPage openDropdown() {
        click(DROPDOWN);
        return new DropdownPage(driver);
    }

    public DynamicControlsPage openControls() {
        click(CONTROLS);
        return new DynamicControlsPage(driver);
    }

    public AlertsPage openAlerts() {
        click(ALERTS);
        return new AlertsPage(driver);
    }
}
