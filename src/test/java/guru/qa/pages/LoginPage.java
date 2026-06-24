package guru.qa.pages;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class LoginPage extends BasePage {

    public LoginPage openAt(String baseUrl) {
        com.codeborne.selenide.Selenide.open(baseUrl + "/login");
        return this;
    }

    public LoginPage typeUsername(String username) {
        $("[data-testid='username']").setValue(username);
        return this;
    }

    public LoginPage typePassword(String password) {
        $("[data-testid='password']").setValue(password);
        return this;
    }

    public void submit() {
        $("[data-testid='login-submit']").click();
    }

    @Override
    public boolean isLoaded() {
        return $("[data-testid='login-form']").is(visible);
    }
}
