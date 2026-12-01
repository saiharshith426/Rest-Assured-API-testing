package org.example.utils;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class ApiUtils {
    public static Response get(String url) {
        return RestAssured.given()
                .when()
                .get(url);
    }
    public static Response post(String endpoint, String requestBody) {

        return RestAssured
                .given()
                .contentType("application/json")
                .body(requestBody)
                .when()
                .post(endpoint);
    }

    public static Response put(String endpoint, String requestBody) {

        return RestAssured
                .given()
                .contentType("application/json")
                .body(requestBody)
                .when()
                .put(endpoint);
    }

    public static Response patch(String endpoint, String requestBody) {

        return RestAssured
                .given()
                .contentType("application/json")
                .body(requestBody)
                .when()
                .patch(endpoint);
    }

    public static Response delete(String endpoint) {

        return RestAssured
                .given()
                .when()
                .delete(endpoint);
    }

    
}
