package ui;

import com.codeborne.selenide.Configuration;
import org.testng.annotations.BeforeClass;

public class BaseUiTest {

    @BeforeClass
    public void setup() {
        Configuration.baseUrl = "https://demo.realworld.show/";
        Configuration.browser = "chrome";
        Configuration.browserSize = "1024x768";
        Configuration.timeout = 3000;
        //Configuration.holdBrowserOpen = true;
        //Configuration.headless = true;
    }

}
