package pages;

import config.Config;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.nio.file.Path;

public class ImportPage extends BasePage {

    private static final By FILE_INPUT = By.cssSelector("input[type='file']");
    private static final By SUBMIT = By.cssSelector("form button[type='submit']");

    public ImportPage(WebDriver driver) {
        super(driver);
    }

    public ImportPage open() {
        driver.get(Config.baseUrl() + "/import");
        return this;
    }

    public ImportResultPage upload(Path file) {
        visible(FILE_INPUT).sendKeys(file.toAbsolutePath().toString());
        click(SUBMIT);

        return new ImportResultPage(driver);
    }
}
