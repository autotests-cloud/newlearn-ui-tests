package guru.qa.tests;

import guru.qa.pages.LoginPage;
import io.qameta.allure.Feature;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Configuration.baseUrl;

@Feature("Auth")
class LoginTest {

    private LoginPage loginPage;

    @BeforeEach
    void setUp() {
        baseUrl = System.getProperty("base.url", "https://qa-guru.github.io/one-page-form");
        loginPage = new LoginPage();
    }

    @Test
    @DisplayName("Successful authorization")
    void successfulAuthorizationTest() {
        loginPage.open()
                .typeUsername("user1")
                .typePassword("password1")
                .submit()
                .shouldHaveWelcomeMessage("Welcome, user1!");
    }
}
