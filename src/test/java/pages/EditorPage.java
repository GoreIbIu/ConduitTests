package pages;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import java.util.List;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class EditorPage {

    public SelenideElement titleInput = $("input[name='title']");
    public SelenideElement descriptionInput = $("input[name='description']");
    public SelenideElement bodyInput = $("textarea[name='body']");
    public SelenideElement tagsInput = $("input[placeholder='Enter tags']");
    public SelenideElement publishButton = $("button.btn-primary");
    public SelenideElement errorMessages = $(".error-messages");

    @Step("Создание статьи с указанными параметрами")
    public void  createArticle(String title, String description, String body, List<String> tagList) {

        titleInput.setValue(title);
        descriptionInput.setValue(description);
        bodyInput.setValue(body);

        for (String tag : tagList) {
            tagsInput.setValue(tag).pressEnter();
        }

    }

    @Step("Перейти на страницу статьи")
    public void openArticlePage() {
        publishButton.click();
    }

    @Step("Проверить наличие ошибки {errorMessage}")
    public void  verifyError(String errorMessage) {
        errorMessages.shouldBe(visible)
                .shouldHave(text(errorMessage));
    }

    @Step("Проверить есть ли еще строка для ввода названия статьи")
    public void  checkInput() {
        titleInput.shouldBe(visible);
    }

}
