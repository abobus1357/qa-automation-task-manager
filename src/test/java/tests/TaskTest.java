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
import pages.TaskDetailPage;
import pages.TasksPage;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

@Epic("Task Manager")
@Feature("Задачи")
public class TaskTest extends BaseTest {

    @Test(description = "Работник создаёт задачу и берёт её в работу")
    @Story("Создание и смена статуса")
    @Severity(SeverityLevel.CRITICAL)
    public void workerCreatesTaskAndChangesStatus() {
        String title = "Автотест " + System.currentTimeMillis();

        TasksPage tasks = new LoginPage(driver)
                .login(Config.get("worker.username"), Config.get("worker.password"));

        tasks.openNewTask().create(title, "Задача из Selenium", "high", "31.12.2026");
        assertTrue(tasks.hasTask(title));

        TaskDetailPage detail = tasks.openFirstTask();
        assertEquals(detail.status(), "Новая");

        detail.setStatus("in_progress", "В работе");
        assertEquals(detail.status(), "В работе");
    }
}
