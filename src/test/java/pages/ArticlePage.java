package pages;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import java.util.List;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class ArticlePage {

    public SelenideElement title = $("h1");
    public SelenideElement content = $(".article-content");
    public SelenideElement authorName = $(".author");
    public SelenideElement tagList = $(".tag-list");
    public SelenideElement editButton = $("a[href*='/editor/']");
    public SelenideElement deleteButton = $("button.btn-outline-danger");

    @Step("Проверить возможно ли редактировать статью")
    public void  checkIfArticleEditable() {
        editButton
                .shouldBe(visible)
                .shouldHave(text("Edit Article"));
        deleteButton
                .shouldBe(visible)
                .shouldHave(text("Delete Article"));
    }

    @Step("Проверить соответствует ли статья заданным пользователем параметрам")
    public void  checkIfArticleOk(String articleName, String body, List<String> tags, String username) {
        title.shouldBe(visible).shouldHave(text(articleName));
        content.shouldHave(text(body));
        authorName.shouldHave(text(username));
        for (String tag : tags) {
            tagList.shouldHave(text(tag));
        }
    }

}
