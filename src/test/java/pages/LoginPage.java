package pages;
import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Selenide.$;

public class LoginPage {

    public SelenideElement emailInput = $("input[name='email']");
    public SelenideElement passwordInput = $("input[name='password']");
    public SelenideElement submitButton = $("button[type='submit']");
    public SelenideElement errorMessages = $(".error-messages");

}
