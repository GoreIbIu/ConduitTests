package pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$;

public class LoginPage {

    public SelenideElement emailInput = $("input[name='email']");
    public SelenideElement passwordInput = $("input[name='password']");
    public SelenideElement submitButton = $("button[type='submit']");
    public SelenideElement errorMessages = $(".error-messages");

    @Step("Пользователь совершает попытку входа")
    public void login(String email, String password) {
        emailInput.setValue(email);
        passwordInput.setValue(password);
        submitButton.click();
    }

    @Step("Проверить наличии ошибки {errorMessage}")
    public void verifyError(String errorMessage) {
        errorMessages
                .shouldBe(visible)
                .shouldHave(text(errorMessage));
    }

}
