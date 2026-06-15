package com.rest.test;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

public class HTTPRequests {

    @Test
    void getUser() {
        given()

        .when()
            .get("https://restful-booker.herokuapp.com/booking/6")

        .then()
            .statusCode(200)
            .log().all();
    }
}