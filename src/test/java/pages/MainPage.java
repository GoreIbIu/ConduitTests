package pages;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$;

public class MainPage {

    public SelenideElement signInLink = $("a[href='/login']");
    public SelenideElement signUpLink = $("a[href='/register']");
    public SelenideElement profileLink = $(".nav-link[href*='profile']");

    @Step("Пользователь {username} авторизован")
    public void checkUserLoggedIn(String username) {
        signInLink.should(disappear);
        profileLink
                .shouldBe(visible)
                .shouldHave(text(username));
    }

    @Step("Проверить отсутствие авторизации пользователя")
    public void verifyUserNotLoggedIn() {
        signInLink.shouldBe(visible);
        signUpLink.shouldBe(visible);
    }

    @Step("Перейти на страницу авторизации")
    public void openLoginPage() {
        signInLink.click();
    }

}
