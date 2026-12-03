package tests;

import base.BaseTest;
import config.Config;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;
import pages.ImportResultPage;
import pages.LoginPage;
import pages.TasksPage;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

@Epic("Task Manager")
@Feature("Импорт Excel")
public class ImportTest extends BaseTest {

    @Test(description = "Администратор загружает задачу из Excel")
    @Story("Успешный импорт")
    @Severity(SeverityLevel.CRITICAL)
    public void adminImportsTaskFromExcel() throws IOException {
        String title = "Импорт " + System.currentTimeMillis();
        Path file = createExcel(title, "worker", "31.12.2026");

        ImportResultPage result = new LoginPage(driver)
                .login(Config.get("admin.username"), Config.get("admin.password"))
                .openImport()
                .upload(file);

        result.waitUntilLoaded();
        assertEquals(result.createdCount(), 1);
        assertTrue(result.openTasks().hasTask(title));
    }

    @Test(description = "Импорт показывает ошибки в строках")
    @Story("Ошибки импорта")
    @Severity(SeverityLevel.NORMAL)
    public void importShowsErrors() throws IOException {
        Path file = createExcel("Плохая задача", "nobody", "31.12.2026");

        ImportResultPage result = new LoginPage(driver)
                .login(Config.get("admin.username"), Config.get("admin.password"))
                .openImport()
                .upload(file);

        result.waitUntilLoaded();
        assertEquals(result.createdCount(), 0);
        assertTrue(result.errorsText().contains("не найден"));
    }

    private Path createExcel(String title, String assignee, String dueDate) throws IOException {
        try (Workbook workbook = new XSSFWorkbook()) {
            Sheet sheet = workbook.createSheet("Задачи");

            Row header = sheet.createRow(0);
            header.createCell(0).setCellValue("title");
            header.createCell(1).setCellValue("description");
            header.createCell(2).setCellValue("assignee");
            header.createCell(3).setCellValue("priority");
            header.createCell(4).setCellValue("due_date");

            Row row = sheet.createRow(1);
            row.createCell(0).setCellValue(title);
            row.createCell(1).setCellValue("Задача из Excel");
            row.createCell(2).setCellValue(assignee);
            row.createCell(3).setCellValue("normal");
            row.createCell(4).setCellValue(dueDate);

            Path file = Files.createTempFile("tasks-", ".xlsx");
            try (OutputStream output = Files.newOutputStream(file)) {
                workbook.write(output);
            }
            return file;
        }
    }
}
