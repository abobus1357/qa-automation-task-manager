# QA Automation: Task Manager

Автотесты для учебного таск-менеджера на FastAPI. Проверяют UI через Selenium
и API через RestAssured. Отчёты собираются в Allure.

## Что проверяется

- вход с верными и неверными данными;
- разграничение доступа: работник, проверяющий, администратор;
- создание задачи и смена статуса;
- импорт задач из Excel;
- health-check и защита страниц API;
- экспорт задач в Excel.

## Стек

- Java 21
- Maven
- Selenium WebDriver 4
- TestNG
- RestAssured
- Allure
- Apache POI

## Подготовка приложения

Тесты ходят на `http://localhost:8000`, поэтому сначала нужно запустить
таск-менеджер:

```bash
cd ../task-manager
python -m venv .venv
.venv\Scripts\activate
pip install -r requirements.txt
python -m app.seed
uvicorn app.main:app --reload
```

## Запуск тестов

```bash
mvn test
```

Параметры лежат в `src/test/resources/config.properties`:

- `baseUrl` — адрес приложения;
- `headless` — запускать Chrome без окна (`true`/`false`);
- логины и пароли тестовых пользователей.

## Allure-отчёт

```bash
mvn allure:serve
```

Или собрать отчёт в папку:

```bash
mvn allure:report
```

## Структура

```
src/test/java/
  base/      — запуск и остановка браузера, скриншот при падении
  config/    — чтение config.properties
  pages/     — Page Object для страниц
  tests/     — UI-тесты
  api/       — API-тесты
testng.xml   — набор тестов
```
