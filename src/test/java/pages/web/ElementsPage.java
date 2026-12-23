package pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ElementsPage extends WebPage {
    private static final By HEADING = By.cssSelector("#content h3");
    private static final By ADD = By.cssSelector("button[onclick='addElement()']");
    private static final By DELETE = By.cssSelector("#elements button");

    ElementsPage(WebDriver driver) {
        super(driver);
    }

    public String heading() {
        return visible(HEADING).getText();
    }

    public void addElement() {
        click(ADD);
    }

    public void deleteElement() {
        click(DELETE);
    }

    public int elementCount() {
        return driver.findElements(DELETE).size();
    }
}
