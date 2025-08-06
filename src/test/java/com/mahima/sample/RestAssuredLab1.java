package com.mahima.sample;

import io.restassured.RestAssured;

public class RestAssuredLab1 {
    public static void main(String[] args) {

//gherkin syntax ,bbd stlye or building pattern.
        // Gherkins Syntax
        // Given() -> Pre Req. - URL, Headers, Auth, Body....
        // When() -> HTTP method? - GET/POST/PUT/PATCH, DELETE...
        // Then() -> Validation -> 200 oK, firstname == PRAMOD


        RestAssured.given().baseUri("https://restful-booker.herokuapp.com")
                .basePath("/ping")
                .when().log().all().get()
                .then().log().all().statusCode(201);

    }
}
