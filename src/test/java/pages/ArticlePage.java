package pages;
import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Selenide.$;

public class ArticlePage {

    public SelenideElement title = $("h1");
    public SelenideElement content = $(".article-content");
    public SelenideElement authorName = $(".author");
    public SelenideElement tagList = $(".tag-list");
    public SelenideElement editButton = $("a[href*='/editor/']");
    public SelenideElement deleteButton = $("button.btn-outline-danger");

}
