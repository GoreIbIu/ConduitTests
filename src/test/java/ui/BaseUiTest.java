package ui;

import com.codeborne.selenide.Configuration;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import static com.codeborne.selenide.Selenide.closeWebDriver;

public class BaseUiTest {

    @BeforeClass
    public void setup() {
        Configuration.baseUrl = "https://demo.realworld.show/";
        Configuration.browser = "chrome";
        Configuration.browserSize = "1024x768";
        Configuration.timeout = 10000;
        //Configuration.holdBrowserOpen = true;
        Configuration.headless = true;
    }

    @AfterMethod
    public void tearDown() {
        closeWebDriver();
    }
}
