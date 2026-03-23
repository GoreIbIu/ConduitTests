package api;

import io.qameta.allure.Allure;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static utils.AuthHelper.bypass;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class AuthArticlesApiTests extends BaseApiTest {

    private String token;
    private String username;

    @BeforeClass
    public void getUserData() {
        Allure.step("Авторизация и получение токена", () -> {
            String email = "testuser@gmail.com";
            String password = "Test123";

            Map<String, String> userData = bypass(email, password);
            token = "Token " + userData.get("token");
            username = userData.get("username");
        });
    }

    @Test(description = "Создание статьи")
    public void createArticle() {
        String articleName = "ApiCreatedTestArticle_" + System.currentTimeMillis();

        Map<String, Object> articleData = new HashMap<>();
        articleData.put("title", articleName);
        articleData.put("description", "Another api tests done");
        articleData.put("body", "Body article 33");
        articleData.put("tagList", List.of("beginners"));

        Map<String, Object> request = Map.of("article", articleData);

        Response response = Allure.step("Запрос на создание статьи с выбранными параметрами", () ->
                given()
                        .filter(new io.qameta.allure.restassured.AllureRestAssured())
                        .contentType(ContentType.JSON)
                        .log().ifValidationFails()
                        .header("Authorization", token)
                        .body(request)
                        .when()
                        .post("/articles")
                        .then()
                        .statusCode(201)
                        .extract().response()
        );

        Allure.step("Проверка существования статьи", () -> {
            response.then()
                    .contentType(ContentType.JSON)
                    .log().ifValidationFails()
                    .body("article.title", equalTo(articleName))
                    .body("article.author.username", equalTo(username))
                    .body("article.slug", notNullValue());
        });
    }

}
