package io.tana.bootcamp.api;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

public class LegacyToolshopApiTest {

    @Test
    void test1() {
        given()
                .when().get("https://api.practicesoftwaretesting.com/products")
                .then()
                .statusCode(200)
                .body("total", greaterThan(0));
    }

    @Test
    void test2() {
        String firstProductId = given()
                .when().get("https://api.practicesoftwaretesting.com/products")
                .then().statusCode(200)
                .extract().path("data[0].id");

        assertNotNull(firstProductId);
    }

    @Test
    void test3() {
        String firstProductId = given()
                .when().get("https://api.practicesoftwaretesting.com/products")
                .then().statusCode(200)
                .extract().path("data[0].id");

        given()
                .when().get("https://api.practicesoftwaretesting.com/products/" + firstProductId)
                .then().statusCode(200)
                .body("id", equalTo(firstProductId));
    }

    @Test
    void productCount() {
        given()
                .when().get("https://api.practicesoftwaretesting.com/products")
                .then().statusCode(200)
                .body("total", greaterThan(0));
    }

    @Test
    void brandsWork() {
        given()
                .when().get("https://api.practicesoftwaretesting.com/brands")
                .then().body(notNullValue());
    }

    @Test
    void categories() {
        List<String> names = new ArrayList<>();
        given()
                .when().get("https://api.practicesoftwaretesting.com/categories")
                .then().statusCode(200);
    }

    // @Test
    // void searchWorks() {
    // given().queryParam("q", "hammer")
    // .when().get("https://api.practicesoftwaretesting.com/products/search")
    // .then().statusCode(200);
    // }
}