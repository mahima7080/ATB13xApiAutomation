package com.mahima.sample.RestAsuured_http_method.Post;

import io.restassured.RestAssured;
import org.testng.annotations.Test;

public class bbdstyle_post_auth {


    String payload;
@Test
    void tc1()
    {
        payload="{\n" +
                "    \"username\":\"admin\",\n" +
                "    \"password\":\"password123\"\n" +
                "}";


        RestAssured.given()
                .baseUri("https://restful-booker.herokuapp.com")
                .basePath("/auth")
                .body(payload).log().all()
                .header("Content-Type","application/json")


                .when().log().all().post()

                .then().log().all().statusCode(200);






    }
}
