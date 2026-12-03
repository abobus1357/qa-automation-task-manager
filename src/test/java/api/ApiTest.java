package api;

import config.Config;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.equalTo;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotNull;

@Epic("Task Manager")
@Feature("API")
public class ApiTest {

    @BeforeClass
    public void setUp() {
        RestAssured.baseURI = Config.baseUrl();
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
    }

    @Test(description = "Проверка health-check")
    @Story("Сервис доступен")
    @Severity(SeverityLevel.BLOCKER)
    public void healthCheck() {
        given()
                .get("/health")
                .then()
                .statusCode(200)
                .body("status", equalTo("ok"));
    }

    @Test(description = "Без авторизации задачи перенаправляют на вход")
    @Story("Защита страниц")
    @Severity(SeverityLevel.CRITICAL)
    public void unauthorizedUserIsRedirected() {
        given()
                .redirects().follow(false)
                .get("/tasks")
                .then()
                .statusCode(303)
                .header("Location", containsString("/login"));
    }

    @Test(description = "После входа работник получает список своих задач")
    @Story("Авторизация через API")
    @Severity(SeverityLevel.CRITICAL)
    public void workerSeesTasksAfterLogin() {
        String session = login("worker", "worker123");

        given()
                .cookie("session", session)
                .get("/tasks")
                .then()
                .statusCode(200)
                .body(containsString("Проверить отчёт за квартал"));
    }

    @Test(description = "Проверяющий может выгрузить задачи в Excel")
    @Story("Экспорт Excel")
    @Severity(SeverityLevel.NORMAL)
    public void checkerExportsTasks() {
        String session = login("checker", "checker123");

        given()
                .cookie("session", session)
                .get("/export")
                .then()
                .statusCode(200)
                .contentType(containsString("spreadsheetml"));
    }

    private String login(String username, String password) {
        Response response = given()
                .redirects().follow(false)
                .formParam("username", username)
                .formParam("password", password)
                .post("/login");

        assertEquals(response.statusCode(), 303);
        String session = response.getCookie("session");
        assertNotNull(session, "session cookie is missing");
        return session;
    }
}
