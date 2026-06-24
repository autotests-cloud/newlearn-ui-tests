package guru.qa.pages;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class LoginPage extends BasePage {

    public LoginPage open() {
        com.codeborne.selenide.Selenide.open("/login.html");
        return this;
    }

    public LoginPage typeUsername(String username) {
        $("[data-testid='login-input']").setValue(username);
        return this;
    }

    public LoginPage typePassword(String password) {
        $("[data-testid='password-input']").setValue(password);
        return this;
    }

    public LoginPage submit() {
        $("[data-testid='submit-button']").click();
        return this;
    }

    public LoginPage shouldHaveWelcomeMessage(String message) {
        $("[data-testid='welcome-message']").shouldHave(text(message));
        return this;
    }

    @Override
    public boolean isLoaded() {
        return $("[data-testid='login-input']").is(visible);
    }
}
