package ui;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.ArticlePage;
import pages.EditorPage;
import pages.MainPage;

import java.util.List;
import java.util.Map;

import static utils.AuthHelper.bypass;
import static utils.AuthHelper.registerNewUser;
import static com.codeborne.selenide.Selenide.*;

public class ArticlesUiTests extends BaseUiTest {

    private final EditorPage editorPage = new EditorPage();
    private final ArticlePage articlePage = new ArticlePage();
    private final MainPage mainPage = new MainPage();

    private String username;

    @BeforeClass
    public void createTestUser(){
        String email = "testuser@gmail.com";
        String password = "Test123";
        String username = "TestUser";

        registerNewUser(username, email, password);

    }

    @BeforeMethod
    public void loginViaApi() {
        String email = "testuser@gmail.com";
        String password = "Test123";
        Map<String, String> userData = bypass(email, password);


        String token = userData.get("token");
        username = userData.get("username");

        open("/");
        executeJavaScript(String.format("localStorage.setItem('jwtToken', '%s');", token));
        refresh();
        mainPage.checkUserLoggedIn(username);
        open("/editor");

    }

    @Test(description = "Создание статьи с верными данными")
    public void successfullyPostedArticle() {

        String articleName = "UiCreatedTestArticle_" + System.currentTimeMillis();
        String description = "UI test";
        String body = "Some random text";
        List<String> tagList = List.of("beginners", "java", "test");

        editorPage.fillArticleData(articleName, description, body, tagList);
        editorPage.submitArticle();

        articlePage.checkIfArticleOk(articleName, body, tagList, username);
        articlePage.checkIfArticleEditable();
    }

    @Test(description = "Попытка создания статьи без названия")
    public void unsuccessfullyPostedArticle() {

        String description = "UI test";
        String body = "Some random text";
        List<String> tagList = List.of("beginners", "java", "test");


        editorPage.fillArticleData("", description, body, tagList);
        editorPage.submitArticle();

        editorPage.verifyError("title can't be blank");
        editorPage.checkInput();
    }

}
