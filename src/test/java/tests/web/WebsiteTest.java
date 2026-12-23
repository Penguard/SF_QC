package tests.web;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.web.AlertsPage;
import pages.web.DropdownPage;
import pages.web.DynamicControlsPage;
import pages.web.ElementsPage;
import pages.web.HomePage;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

@Test(groups = "web")
public class WebsiteTest {
    private WebDriver driver;
    private HomePage home;

    @BeforeMethod
    public void openSite() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--window-size=1440,1000");
        if (Boolean.getBoolean("headless")) {
            options.addArguments("--headless=new");
        }
        if (System.getProperty("chrome.binary") != null) {
            options.setBinary(System.getProperty("chrome.binary"));
        }
        driver = new ChromeDriver(options);
        home = new HomePage(driver);
        home.open();
    }

    @AfterMethod(alwaysRun = true)
    public void closeBrowser() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }

    @Test
    public void addAndRemoveElements() {
        ElementsPage page = home.openElements();
        assertEquals(page.heading(), "Add/Remove Elements", "Открылся другой раздел");
        assertEquals(page.elementCount(), 0);
        page.addElement();
        page.addElement();
        assertEquals(page.elementCount(), 2, "Добавлены не все элементы");
        page.deleteElement();
        assertEquals(page.elementCount(), 1, "Должен остаться один элемент");
        page.deleteElement();
        assertEquals(page.elementCount(), 0, "Список должен быть пустым");
    }

    @DataProvider
    public Object[][] options() {
        return new Object[][] {{"1", "Option 1"}, {"2", "Option 2"}};
    }

    @Test(dataProvider = "options")
    public void selectDropdownOption(String value, String expectedText) {
        DropdownPage page = home.openDropdown();
        page.select(value);
        assertEquals(page.selectedText(), expectedText, "Выбран неверный пункт");
    }

    @Test
    public void disableInputPreservesText() {
        DynamicControlsPage page = home.openControls();
        assertFalse(page.isInputEnabled(), "Поле изначально доступно");
        page.enableAndType("Selenium");
        assertTrue(page.isInputEnabled(), "Поле не стало доступным");
        page.disableInput();
        assertFalse(page.isInputEnabled(), "Поле осталось доступным");
        assertEquals(page.value(), "Selenium", "Введённый текст потерян");
    }

    @Test
    public void submitPrompt() {
        AlertsPage page = home.openAlerts();
        page.submitPrompt("TestNG");
        assertEquals(page.result(), "You entered: TestNG");
    }

    @Test
    public void cancelConfirmation() {
        AlertsPage page = home.openAlerts();
        page.cancelConfirmation();
        assertEquals(page.result(), "You clicked: Cancel");
    }
}
