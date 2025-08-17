package com.mahima.sample.RestAsuured_http_method.Post;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;

public class Apitesting_post_auth_token_non_bddStyle {

    RequestSpecification rs;

    Response response;

    ValidatableResponse vr;


    String payload;
    @Test
    void tc1()
    {

        payload="{\n" +
                "    \"username\":\"admin\",\n" +
                "    \"password\":\"password123\"\n" +
                "}";
        rs= RestAssured.given();
        rs.baseUri("https://restful-booker.herokuapp.com");
        rs.basePath("/auth");
        rs.body(payload).log().all();
        rs.header("Content-Type","application/json");


        response=rs.when().log().all()
                .post();


        vr=response.then().statusCode(200).log().all();


        // vr.statusCode(200).body("token", notNullValue()).body("token", equalTo(this) or equalTo("16 digit"));


    }




}
