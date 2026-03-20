package api;

import io.restassured.http.ContentType;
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
        String email = "testuser@gmail.com";
        String password = "Test123";

        Map<String, String> userData = bypass(email,password);
        token = "Token " + userData.get("token");
        username = userData.get("username");
    }

    @Test(description = "Создание статьи")
    public void createArticle() {
        String articleName = "ApiCreatedTestArticle_" + System.currentTimeMillis();

        Map<String, Object> articleData = new HashMap<>();
        articleData.put("title", articleName);
        articleData.put("description", "Another api tests done");
        articleData.put("body", "Body article 33");
        articleData.put("tagList", List.of("beginners"));

        Map<String, Object> fullRequest = Map.of("article", articleData);

        given()
                .contentType(ContentType.JSON)
                .log().ifValidationFails()
                .header("Authorization", token)
                .body(fullRequest)
                .when()
                .post("/articles")
                .then()
                .statusCode(201)
                .contentType(ContentType.JSON)
                .log().ifValidationFails()
                .body("article.title", equalTo(articleName))
                .body("article.author.username", equalTo(username))
                .body("article.slug", notNullValue());
    }

}
