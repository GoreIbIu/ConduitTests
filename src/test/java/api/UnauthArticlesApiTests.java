package api;

import io.qameta.allure.Allure;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class UnauthArticlesApiTests extends BaseApiTest {

    @DataProvider(name = "tagsDataProvider")
    public Object[][] tagsData() {
        return new Object[][]{
                {"ai"}, {"api"}, {"architecture"}, {"backend"}, {"beginners"},
                {"datascience"}, {"frontend"}, {"hooks"}, {"javascript"},
                {"machinelearning"}, {"nodejs"}, {"programming"}, {"python"},
                {"react"}, {"webdev"}
        };
    }

    @Test(description = "Фильтрация статей по тегам", dataProvider = "tagsDataProvider")
    public void filterByTag(String tag) {

        Response response = Allure.step("Запрос статей с выбранным тегом: " + tag, () ->
                given()
                        .filter(new io.qameta.allure.restassured.AllureRestAssured())
                        .log().ifValidationFails()
                        .queryParam("tag", tag)
                        .queryParam("limit", 10)
                        .when()
                        .get("/articles")
                        .then()
                        .contentType(ContentType.JSON)
                        .log().ifValidationFails()
                        .statusCode(200)
                        .extract().response()
        );

        Allure.step("Проверка списка статей на содержания выбранного тега: " + tag, () -> {
            response.then()
                    .body("articles.size()", greaterThan(0))
                    .body("articles.tagList", everyItem(hasItem(tag)));
        });
    }

}
