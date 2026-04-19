package com.example;

import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;

@QuarkusTest
public class RestaurantResourceTest {

    @Test
    public void testMenuApi() {
        String restaurantId = "quan-ngon";

        // Bước 1: Gọi API POST để thêm món ăn vào DB
        given()
            .contentType(ContentType.JSON)
            .body("{\"dishName\": \"Phở Bò\", \"price\": 50000}")
        .when()
            .post("/restaurants/" + restaurantId + "/menu")
        .then()
            .statusCode(201); 

        // Bước 2: Gọi API GET để lấy menu ra kiểm tra xem có đúng món "Phở Bò" không
        given()
        .when()
            .get("/restaurants/" + restaurantId + "/menu")
        .then()
            .statusCode(200)
            .body("$.size()", is(1))
            .body("[0].dishName", is("Phở Bò"))
            .body("[0].price", is(50000.0f));
    }
}