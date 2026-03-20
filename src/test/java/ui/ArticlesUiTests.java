package ui;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.ArticlePage;
import pages.EditorPage;

import java.util.List;
import java.util.Map;

import static utils.AuthHelper.bypass;
import static com.codeborne.selenide.Selenide.*;

public class ArticlesUiTests extends BaseUiTest {

    private final EditorPage editorPage = new EditorPage();
    private final ArticlePage articlePage = new ArticlePage();

    private String username;

    @BeforeMethod
    public void loginViaApi() {
        String email = "testuser@gmail.com";
        String password = "Test123";
        Map<String, String> userData = bypass(email, password);


        String token = userData.get("token");
        username = userData.get("username");

        open("/login");
        executeJavaScript(String.format("localStorage.setItem('jwtToken', '%s');", token));
        open("/editor");

    }

    @Test(description = "Создание статьи с верными данными")
    public void successfullyPostedArticle() {

        String articleName = "UiCreatedTestArticle_" + System.currentTimeMillis();
        String description = "UI test";
        String body = "Some random text";
        List<String> tagList = List.of("beginners", "java", "test");

        editorPage.createArticle(articleName, description, body, tagList);

        editorPage.openArticlePage();

        articlePage.checkIfArticleOk(articleName, body, tagList, username);

        articlePage.checkIfArticleEditable();
    }

    @Test(description = "Попытка создания статьи без названия")
    public void unsuccessfullyPostedArticle() {

        String description = "UI test";
        String body = "Some random text";
        List<String> tagList = List.of("beginners", "java", "test");

        editorPage.createArticle("", description, body, tagList);

        editorPage.verifyError("title can't be blank");

        editorPage.checkInput();
    }

}
