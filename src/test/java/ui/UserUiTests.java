package ui;

import pages.LoginPage;
import pages.MainPage;
import org.testng.annotations.Test;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;


public class UserUiTests extends BaseUiTest {

    private final MainPage mainPage = new MainPage();
    private final LoginPage loginPage = new LoginPage();

    @Test(description = "Успешная аутентификация и авторизация")
    public void successfulLogin() {

        String username = "TestUser";
        String password = "Test123";
        String email = "testuser@gmail.com";

        open("/");

        mainPage.signInLink.click();

        loginPage.emailInput.setValue(email);
        loginPage.passwordInput.setValue(password);

        loginPage.submitButton.click();

        mainPage.signInLink.should(disappear);
        mainPage.profileLink
                .shouldBe(visible)
                .shouldHave(text(username));
    }

    @Test(description = "Попытка аутентификации с неверными данными")
    public void failedLogin() {

        String password = "Test456";
        String email = "testuser@gmail.com";

        open("/");

        mainPage.signInLink.click();

        loginPage.emailInput.setValue(email);
        loginPage.passwordInput.setValue(password);

        loginPage.submitButton.click();

        loginPage.errorMessages
                .shouldBe(visible)
                .shouldHave(text("credentials invalid"));
        mainPage.signInLink.shouldBe(visible);
        mainPage.signUpLink.shouldBe(visible);
    }

}
