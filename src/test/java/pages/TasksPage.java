package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class TasksPage extends BasePage {

    private static final By HEADER = By.cssSelector("main h1");
    private static final By NEW_TASK = By.linkText("Новая задача");

    public TasksPage(WebDriver driver) {
        super(driver);
    }

    public TasksPage waitUntilLoaded() {
        wait.until(ExpectedConditions.textToBe(HEADER, "Задачи"));
        return this;
    }

    public boolean hasTask(String title) {
        return driver.getPageSource().contains(title);
    }

    public boolean hasLink(String linkText) {
        return !driver.findElements(By.linkText(linkText)).isEmpty();
    }

    public TaskFormPage openNewTask() {
        click(NEW_TASK);
        return new TaskFormPage(driver).waitUntilLoaded();
    }

    public TaskDetailPage openTask(String title) {
        By openLink = By.xpath(
                "//tr[td[normalize-space()='" + title + "']]//a[normalize-space()='Открыть']"
        );
        click(openLink);

        return new TaskDetailPage(driver).waitUntilLoaded();
    }

    public TaskDetailPage openFirstTask() {
        click(By.cssSelector("table tbody tr:first-child a"));
        return new TaskDetailPage(driver).waitUntilLoaded();
    }

    public ImportPage openImport() {
        click(By.linkText("Импорт"));
        return new ImportPage(driver);
    }

    public UsersPage openUsers() {
        click(By.linkText("Пользователи"));
        return new UsersPage(driver).waitUntilLoaded();
    }
}
