package ui;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.ArticlePage;
import pages.EditorPage;

import java.util.List;
import java.util.Map;

import static utils.AuthHelper.bypass;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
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

        editorPage.titleInput.setValue(articleName);
        editorPage.descriptionInput.setValue(description);
        editorPage.bodyInput.setValue(body);

        for (String tag : tagList) {
            editorPage.tagsInput.setValue(tag).pressEnter();
        }

        editorPage.publishButton.click();

        articlePage.title.shouldBe(visible).shouldHave(text(articleName));
        articlePage.content.shouldHave(text(body));
        articlePage.authorName.shouldHave(text(username));

        for (String tag : tagList) {
            articlePage.tagList.shouldHave(text(tag));
        }

        articlePage.editButton
                .shouldBe(visible)
                .shouldHave(text("Edit Article"));
        articlePage.deleteButton
                .shouldBe(visible)
                .shouldHave(text("Delete Article"));
    }

    @Test(description = "Попытка создания статьи без названия")
    public void unsuccessfullyPostedArticle() {

        String description = "UI test";
        String body = "Some random text";
        List<String> tagList = List.of("beginners", "java", "test");

        editorPage.descriptionInput.setValue(description);
        editorPage.bodyInput.setValue(body);

        for (String tag : tagList) {
            editorPage.tagsInput.setValue(tag).pressEnter();
        }

        editorPage.publishButton.click();

        editorPage.errorMessages.shouldBe(visible)
                .shouldHave(text("title can't be blank"));
        editorPage.titleInput.shouldBe(visible);
    }

}
