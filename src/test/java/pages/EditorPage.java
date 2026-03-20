package pages;
import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Selenide.$;

public class EditorPage {

    public SelenideElement titleInput = $("input[name='title']");
    public SelenideElement descriptionInput = $("input[name='description']");
    public SelenideElement bodyInput = $("textarea[name='body']");
    public SelenideElement tagsInput = $("input[placeholder='Enter tags']");
    public SelenideElement publishButton = $("button.btn-primary");
    public SelenideElement errorMessages = $(".error-messages");

}
