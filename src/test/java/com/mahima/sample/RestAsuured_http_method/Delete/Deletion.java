package com.mahima.sample.RestAsuured_http_method.Delete;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;

public class Deletion {

    RequestSpecification rs;

    Response response;

    ValidatableResponse vr;

    @Test
    void  testcase()
    {

        String booking_id="677";

        String token="af18ee70d89f627";


        rs= RestAssured.given().log().all();
        rs.baseUri("https://restful-booker.herokuapp.com");
        rs.basePath("/booking/"+booking_id);

        rs.header("Cookie","token="+token);
        rs.header("Content-Type","application/json");

        response=rs.when().log().all()
                .delete();


        vr=response.then().log().all();
        vr.statusCode(201);


    }
}
