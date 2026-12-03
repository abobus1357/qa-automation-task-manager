package tests;

import base.BaseTest;
import config.Config;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.TasksPage;

import static org.testng.Assert.assertTrue;

@Epic("Task Manager")
@Feature("Авторизация")
public class LoginTest extends BaseTest {

    @Test(description = "Работник входит с верными данными")
    @Story("Успешный вход")
    @Severity(SeverityLevel.CRITICAL)
    public void workerCanLogin() {
        TasksPage page = new LoginPage(driver)
                .login(Config.get("worker.username"), Config.get("worker.password"));

        assertTrue(page.hasTask("Проверить отчёт за квартал"));
    }

    @Test(description = "Неверный пароль показывает ошибку")
    @Story("Неуспешный вход")
    @Severity(SeverityLevel.NORMAL)
    public void wrongPasswordShowsError() {
        LoginPage page = new LoginPage(driver)
                .loginExpectingError(Config.get("worker.username"), "wrong-password");

        assertTrue(page.errorMessage().contains("Неверный логин или пароль"));
    }
}
