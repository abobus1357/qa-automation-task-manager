package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

public class TaskDetailPage extends BasePage {

    private static final By STATUS_BADGE = By.cssSelector(".badge");
    private static final By STATUS_SELECT = By.name("status");
    private static final By SAVE = By.cssSelector(".inline-form button");

    public TaskDetailPage(WebDriver driver) {
        super(driver);
    }

    public TaskDetailPage waitUntilLoaded() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".inline-form")));
        return this;
    }

    public String status() {
        return text(STATUS_BADGE);
    }

    public TaskDetailPage setStatus(String status, String expectedLabel) {
        new Select(visible(STATUS_SELECT)).selectByValue(status);
        click(SAVE);

        wait.until(ExpectedConditions.textToBe(STATUS_BADGE, expectedLabel));
        return this;
    }
}
