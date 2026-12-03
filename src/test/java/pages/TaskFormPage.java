package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

public class TaskFormPage extends BasePage {

    private static final By HEADER = By.cssSelector("main h1");
    private static final By TITLE = By.name("title");
    private static final By DESCRIPTION = By.name("description");
    private static final By PRIORITY = By.name("priority");
    private static final By DUE_DATE = By.name("due_date");
    private static final By SUBMIT = By.cssSelector("form button[type='submit']");

    public TaskFormPage(WebDriver driver) {
        super(driver);
    }

    public TaskFormPage waitUntilLoaded() {
        wait.until(ExpectedConditions.textToBe(HEADER, "Новая задача"));
        return this;
    }

    public TasksPage create(String title, String description, String priority, String dueDate) {
        type(TITLE, title);
        type(DESCRIPTION, description);
        new Select(visible(PRIORITY)).selectByValue(priority);

        if (dueDate != null && !dueDate.isBlank()) {
            type(DUE_DATE, dueDate);
        }

        click(SUBMIT);

        try {
            wait.until(driver ->
                    !driver.getCurrentUrl().contains("/tasks/new")
                            || !driver.findElements(By.cssSelector(".flash.error")).isEmpty()
            );
        } catch (org.openqa.selenium.TimeoutException error) {
            // если клик не отправил форму, отправляем её напрямую
            ((org.openqa.selenium.JavascriptExecutor) driver)
                    .executeScript("document.querySelector('form').submit();");
        }

        if (driver.getCurrentUrl().contains("/tasks/new")) {
            String error = driver.findElements(By.cssSelector(".flash.error")).stream()
                    .findFirst()
                    .map(WebElement::getText)
                    .orElse("форма не отправилась");
            throw new IllegalStateException("Не удалось создать задачу: " + error);
        }

        return new TasksPage(driver).waitUntilLoaded();
    }
}
