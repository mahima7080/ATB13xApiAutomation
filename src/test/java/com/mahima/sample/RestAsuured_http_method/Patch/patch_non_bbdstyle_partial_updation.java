package com.mahima.sample.RestAsuured_http_method.Patch;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;

public class patch_non_bbdstyle_partial_updation {

    RequestSpecification rs;

    Response response;

    ValidatableResponse vr;

    String bookingid="677";

    String payload;

    String token="af18ee70d89f627";


    @Test
    void tc1()
    {

        payload="{\n" +
                "    \"firstname\" : \"ram\",\n" +
                "    \"lastname\" : \"mahima\"\n" +
                "}";


        rs= RestAssured.given().log().all();
        rs.baseUri("https://restful-booker.herokuapp.com");
        rs.basePath("/booking/"+bookingid);
        rs.header("Cookie","token="+token);
        rs.header("Content-Type","application/json");
        rs.body(payload);

        response=rs.when().log().all()
                .patch();


        vr=response.then().log().all();
                vr.statusCode(200);


    }


}
