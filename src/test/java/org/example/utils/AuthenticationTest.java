package org.example.utils;

import io.restassured.RestAssured;
import org.junit.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

public class AuthenticationTest {
    @Test
    public void successfulLogin() {

        String requestBody = """
                {
                    "email": "eve.holt@reqres.in",
                    "password": "cityslicka"
                }
                """;

        given()
                .contentType("application/json")
                .body(requestBody)
                .when()
                .post("https://reqres.in/api/login")
                .then()
                .statusCode(200)
                .body("token", notNullValue()).log().all();
    }
    @Test
    public void loginWithoutPassword() {

        String requestBody = """
            {
                "email": "eve.holt@reqres.in"
            }
            """;

        RestAssured
                .given()
                .contentType("application/json")
                .body(requestBody)
                .when()
                .post("https://reqres.in/api/login")
                .then()
                .statusCode(400)
                .body("error", equalTo("Missing password")).log().all();
    }
}
