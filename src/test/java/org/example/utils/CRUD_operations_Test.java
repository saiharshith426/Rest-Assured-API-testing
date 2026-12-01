package org.example.utils;

import org.junit.jupiter.api.Test;
import org.example.utils.ApiUtils;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class CRUD_operations_Test  extends BaseTest {

    @Test
    public void getUser() {

                ApiUtils            //Api utils class contains reusable methods instead of given().when()
                .get("/users/1")                    // remaining url is in the BaseTest
                .then()
                .statusCode(200)
                .body("id",equalTo(1)).log().all();
    }

    @Test
    public void createUser() {
        String requestBody= """
                {
                    "name":"Harshith",
                    "username":"harshith",
                    "email":"harshith@example.com"
                }
                """;
//        given()
//                .contentType("application/json")
//                .body(requestBody)
//                .when()
        ApiUtils
                .post("/users",requestBody)                    // remaining url is in the BaseTest
                .then()
                .statusCode(201)
                .body("name", equalTo("Harshith"))
                .body("username", equalTo("harshith"));
                //.log().all();
    }

    @Test
    public void updateUser() {

        String requestBody = """
            {
                "name": "Harshith Updated",
                "username": "harshith_updated",
                "email": "updated@example.com"
            }
            """;

//        given()
//                .contentType("application/json")
//                .body(requestBody)
//                .when()
        ApiUtils
                .put("/users/1",requestBody)
                .then()
                .statusCode(200)
                .body("name", equalTo("Harshith Updated"))
                .body("username", equalTo("harshith_updated"));
                //.log().all();
    }

    @Test
    public void updateUserPartially() {

        String requestBody = """
            {
                "email": "newemail@example.com"
            }
            """;

//        given()
//                .contentType("application/json")
//                .body(requestBody)
//                .when()
        ApiUtils
                .patch("/users/1",requestBody)
                .then()
                .statusCode(200)
                .body("email", equalTo("newemail@example.com"));
        //.log().all();
    }
    @Test
    public void deleteUser() {

//        given()
//                .when()
        ApiUtils
                .delete("/users/1")
                .then()
                .statusCode(200);
                //.log().all();
    }

    //=======================   Negative Test cases  ===================================

    @Test
    public void getNonExistingUser() {

//        given()
//                .when()
        ApiUtils
                .get("/users/9999")
                .then()
                .statusCode(404);
    }

    @Test
    public void invalidEndpoint() {

//        given()
//                .when()
        ApiUtils
                .get("https://jsonplaceholder.typicode.com/invalid")
                .then()
                .statusCode(404);
    }

    // Validating API responses
    @Test
    public void validateUserResponse() {

//        given()
//                .when()
        ApiUtils
                .get("/users/1")
                .then()
                .statusCode(200)
                .body("id", equalTo(1))
                .body("name", equalTo("Leanne Graham"))
                .body("email", equalTo("Sincere@april.biz"));//.log().all();
    }
}
