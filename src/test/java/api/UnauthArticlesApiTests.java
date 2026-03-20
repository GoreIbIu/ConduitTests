package api;

import io.restassured.http.ContentType;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class UnauthArticlesApiTests extends BaseApiTest {

    @DataProvider(name = "tagsDataProvider")
    public Object[][] tagsData() {
        return new Object[][]{
                {"ai"},
                {"api"},
                {"architecture"},
                {"backend"},
                {"beginners"},
                {"datascience"},
                {"frontend"},
                {"hooks"},
                {"javascript"},
                {"machinelearning"},
                {"nodejs"},
                {"programming"},
                {"python"},
                {"react"},
                {"webdev"},
                {"java"}
        };
    }

    @Test(description = "Фильтрация статей по тегам", dataProvider = "tagsDataProvider")
    public void filterByTag(String tag) {

        given()
                .log().ifValidationFails()
                .queryParam("tag", tag)
                .queryParam("limit", 10)
                .when()
                .get("/articles")
                .then()
                .log().ifValidationFails()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("articles.size()", greaterThan(0))
                .body("articles.tagList", everyItem(hasItem(tag)));
    }

}
