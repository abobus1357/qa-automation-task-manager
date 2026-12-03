package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ImportResultPage extends BasePage {

    private static final By HEADER = By.cssSelector("main h1");
    private static final By CREATED = By.cssSelector(".card b");
    private static final By ERRORS = By.cssSelector(".errors li");

    public ImportResultPage(WebDriver driver) {
        super(driver);
    }

    public ImportResultPage waitUntilLoaded() {
        wait.until(ExpectedConditions.textToBe(HEADER, "Результат импорта"));
        return this;
    }

    public int createdCount() {
        return Integer.parseInt(text(CREATED));
    }

    public String errorsText() {
        return String.join("\n", driver.findElements(ERRORS).stream()
                .map(element -> element.getText())
                .toList());
    }

    public TasksPage openTasks() {
        click(By.linkText("К задачам"));
        return new TasksPage(driver).waitUntilLoaded();
    }
}
