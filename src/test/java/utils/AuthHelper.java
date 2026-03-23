package utils;
import io.restassured.http.ContentType;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;

public class AuthHelper {

    public static Map<String, String> bypass(String email, String password) {

        Map<String, Object> credentials = new HashMap<>();
        credentials.put("email", email);
        credentials.put("password", password);

        Map<String, Object> userLoginData = Map.of("user", credentials);

        var response = given()
                .log().ifValidationFails()
                .contentType(ContentType.JSON)
                .body(userLoginData)
                .when()
                .post("https://api.realworld.show/api/users/login")
                .then()
                .log().ifValidationFails()
                .statusCode(200)
                .extract();

        return Map.of(
                "token", response.path("user.token"),
                "username",response.path("user.username")
                );
    }

    public static void registerNewUser(String username,String email, String password) {

        Map<String, Object> regCredentials = new HashMap<>();
        regCredentials.put("email", email);
        regCredentials.put("password", password);
        regCredentials.put("username", username);

        Map<String, Object> userRegisterData = Map.of("user", regCredentials);

        given()
                .log().ifValidationFails()
                .contentType(ContentType.JSON)
                .body(userRegisterData)
                .when()
                .post("https://api.realworld.show/api/users")
                .then()
                .log().ifValidationFails()
                .statusCode(201);
    }

}
