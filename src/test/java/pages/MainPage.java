package pages;
import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Selenide.$;

public class MainPage {

    public SelenideElement signInLink = $("a[href='/login']");
    public SelenideElement signUpLink = $("a[href='/register']");
    public SelenideElement profileLink = $(".nav-link[href*='profile']");
    public SelenideElement editorLink = $("a[href='/editor']");

}
