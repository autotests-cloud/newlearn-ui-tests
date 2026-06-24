package guru.qa.tests;

import guru.qa.pages.LoginPage;
import io.qameta.allure.Feature;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Configuration.baseUrl;
import static com.codeborne.selenide.Selenide.open;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Feature("Auth")
class LoginTest {

    private LoginPage loginPage;

    @BeforeEach
    void setUp() {
        baseUrl = System.getProperty("base.url", "https://autotests-cloud.github.io/newlearn-ui-tests");
        open("/");
        loginPage = new LoginPage();
    }

    @Test
    @DisplayName("Login page is visible")
    void loginPageLoads() {
        loginPage.openAt(baseUrl);
        assertTrue(loginPage.isLoaded());
    }
}
