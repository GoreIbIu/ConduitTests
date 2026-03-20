package ui;

import pages.LoginPage;
import pages.MainPage;
import org.testng.annotations.Test;

import static com.codeborne.selenide.Selenide.*;


public class UserUiTests extends BaseUiTest {

    private final MainPage mainPage = new MainPage();
    private final LoginPage loginPage = new LoginPage();

    @Test(description = "Успешная аутентификация и авторизация")
    public void successfulLogin() {

        String username = "TestUser";
        String password = "Test123";
        String email = "testuser@gmail.com";

        open("/");

        mainPage.openLoginPage();

        loginPage.login(email, password);

        mainPage.checkUserLoggedIn(username);
    }

    @Test(description = "Попытка аутентификации с неверными данными")
    public void failedLogin() {

        String password = "Test456";
        String email = "testuser@gmail.com";

        open("/");

        mainPage.openLoginPage();

        loginPage.login(email, password);

        loginPage.verifyError("credentials invalid");
        mainPage.verifyUserNotLoggedIn();
    }

}
