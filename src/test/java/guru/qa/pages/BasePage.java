package guru.qa.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$;

public abstract class BasePage {

    protected SelenideElement body() {
        return $("body");
    }

    public abstract boolean isLoaded();
}
