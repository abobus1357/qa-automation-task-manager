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

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

@Epic("Task Manager")
@Feature("Права доступа")
public class RoleAccessTest extends BaseTest {

    @Test(description = "Работник видит только свои задачи")
    @Story("Роль работника")
    @Severity(SeverityLevel.CRITICAL)
    public void workerSeesOnlyOwnTasks() {
        TasksPage page = new LoginPage(driver)
                .login(Config.get("worker.username"), Config.get("worker.password"));

        assertTrue(page.hasTask("Проверить отчёт за квартал"));
        assertTrue(page.hasTask("Подготовить письмо клиенту"));
        assertFalse(page.hasTask("Обновить карточки товаров"));
        assertFalse(page.hasTask("Проверить склад"));
        assertFalse(page.hasLink("Пользователи"));
    }

    @Test(description = "Проверяющий видит задачи своих работников")
    @Story("Роль проверяющего")
    @Severity(SeverityLevel.CRITICAL)
    public void checkerSeesOwnWorkers() {
        TasksPage page = new LoginPage(driver)
                .login(Config.get("checker.username"), Config.get("checker.password"));

        assertTrue(page.hasTask("Проверить отчёт за квартал"));
        assertTrue(page.hasTask("Обновить карточки товаров"));
        assertFalse(page.hasTask("Проверить склад"));
    }

    @Test(description = "Администратор открывает страницу пользователей")
    @Story("Роль администратора")
    @Severity(SeverityLevel.NORMAL)
    public void adminOpensUsersPage() {
        TasksPage page = new LoginPage(driver)
                .login(Config.get("admin.username"), Config.get("admin.password"));

        assertTrue(page.openUsers().hasUser("Иван Петров"));
    }
}
