package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class UsersPage extends BasePage {

    private static final By HEADER = By.cssSelector("main h1");

    public UsersPage(WebDriver driver) {
        super(driver);
    }

    public UsersPage waitUntilLoaded() {
        wait.until(ExpectedConditions.textToBe(HEADER, "Пользователи"));
        return this;
    }

    public boolean hasUser(String fullName) {
        return driver.getPageSource().contains(fullName);
    }
}
